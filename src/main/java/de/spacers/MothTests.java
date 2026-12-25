package de.spacers;

import java.util.function.Consumer;

import de.spacers.mob.PhobosMob;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/** GameTest of the glow moth's bottle: one dust per rest, the rest is saved, a full inventory loses nothing. */
public final class MothTests {
    private static final DeferredRegister<Consumer<GameTestHelper>> FUNCTIONS = DeferredRegister.create(Registries.TEST_FUNCTION, SpaceRS.MODID);
    private static final DeferredHolder<Consumer<GameTestHelper>, Consumer<GameTestHelper>> BOTTLE = FUNCTIONS.register("moth_bottle", () -> MothTests::bottle);

    private MothTests() {}

    public static void register(IEventBus modBus) {
        FUNCTIONS.register(modBus);
        modBus.addListener((RegisterGameTestsEvent e) -> {
            var env = e.registerEnvironment(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "default"), new TestEnvironmentDefinition.AllOf());
            e.registerTest(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "moth_bottle"), new FunctionGameTestInstance(
                    ResourceKey.create(Registries.TEST_FUNCTION, BOTTLE.getId()),
                    new TestData<>(env, Identifier.withDefaultNamespace("empty"), 20, 1, true)));
        });
    }

    private static int dust(Player p) {
        int n = 0;
        for (ItemStack s : p.getInventory().getNonEquipmentItems()) if (s.is(Items.GLOWSTONE_DUST)) n += s.getCount();
        return n;
    }

    private static void bottle(GameTestHelper helper) {
        var level = helper.getLevel();
        var hand = InteractionHand.MAIN_HAND;
        PhobosMob.Moth moth = helper.spawnWithNoFreeWill(Content.GLOW_MOTH.get(), 1, 1, 1);
        Player p = helper.makeMockPlayer(GameType.SURVIVAL);
        p.setPos(helper.absoluteVec(new Vec3(1, 1, 1))); // the mock player starts at 0/0/0, outside the loaded test area
        p.setItemInHand(hand, new ItemStack(Items.GLASS_BOTTLE));
        helper.assertTrue(moth.mobInteract(p, hand).consumesAction(), "the bottle works on a ready moth");
        helper.assertTrue(dust(p) == 1, "one glowstone dust");
        helper.assertTrue(p.getMainHandItem().is(Items.GLASS_BOTTLE), "the bottle stays");
        helper.assertTrue(!moth.mobInteract(p, hand).consumesAction(), "no second dust during the rest");
        helper.assertTrue(dust(p) == 1, "still one glowstone dust");

        // the rest survives saving and loading
        TagValueOutput out = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, level.registryAccess());
        moth.saveWithoutId(out);
        PhobosMob.Moth copy = helper.spawnWithNoFreeWill(Content.GLOW_MOTH.get(), 2, 1, 1);
        copy.load(TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), out.buildResult()));
        helper.assertTrue(copy.isSpent(), "the rest is saved");

        // a full inventory loses no dust: it lands on the ground
        PhobosMob.Moth fresh = helper.spawnWithNoFreeWill(Content.GLOW_MOTH.get(), 3, 1, 1);
        var items = p.getInventory().getNonEquipmentItems();
        for (int i = 0; i < items.size(); i++) items.set(i, new ItemStack(Items.DIRT, 64));
        p.setItemInHand(hand, new ItemStack(Items.GLASS_BOTTLE));
        helper.assertTrue(fresh.mobInteract(p, hand).consumesAction(), "the bottle works with a full inventory");
        int dropped = 0;
        for (ItemEntity i : level.getEntitiesOfClass(ItemEntity.class, p.getBoundingBox().inflate(16))) {
            if (i.getItem().is(Items.GLOWSTONE_DUST)) dropped += i.getItem().getCount();
        }
        helper.assertTrue(dropped == 1, "the dust is dropped, found " + dropped);
        helper.succeed();
    }
}
