package de.spacers.world;

import de.spacers.SpaceRS;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.AABB;

/**
 * An acid geyser vent on Venus (docs/planeten/venus.md, Säuregeysire): every 20..60 s it hisses for 1.5 s, then throws
 * a column of sulphuric acid 8 blocks high for 2 s. Whoever stands in it takes 4 damage twice and its armour wears.
 * Stage 0 = quiet (next tick hisses), 1 = hissing (next tick erupts), 2..9 = erupting, a step every 5 ticks.
 */
public final class AcidVentBlock extends Block {
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 9);
    public static final ResourceKey<DamageType> ACID = ResourceKey.create(Registries.DAMAGE_TYPE, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "acid"));
    static final int HEIGHT = 8;
    static final float DAMAGE = 4;
    private static final DustParticleOptions ACID_DROPS = new DustParticleOptions(0xD9D23A, 1.6f);

    public AcidVentBlock(Properties props) {
        super(props);
        registerDefaultState(stateDefinition.any().setValue(STAGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    /** Starts a vent that has no tick pending yet (freshly generated or placed). */
    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!level.getBlockTicks().hasScheduledTick(pos, this)) level.scheduleTick(pos, this, 1 + random.nextInt(200));
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int stage = state.getValue(STAGE);
        double x = pos.getX() + 0.5, y = pos.getY() + 1, z = pos.getZ() + 0.5;
        if (stage == 0) {
            level.playSound(null, pos, SoundEvents.LAVA_EXTINGUISH, SoundSource.BLOCKS, 1.2f, 0.6f);
            level.sendParticles(ParticleTypes.WHITE_SMOKE, x, y, z, 12, 0.15, 0.1, 0.15, 0.03);
            next(level, pos, state, 1, 30);
            return;
        }
        if (stage == 1) level.playSound(null, pos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.BLOCKS, 2, 0.5f);
        level.sendParticles(ACID_DROPS, x, y + HEIGHT / 2.0, z, 60, 0.25, HEIGHT / 3.0, 0.25, 0);
        level.sendParticles(ParticleTypes.CLOUD, x, y + HEIGHT, z, 6, 0.6, 0.3, 0.6, 0.02);
        if (stage == 2 || stage == 6) {
            DamageSource acid = new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(ACID));
            for (LivingEntity living : level.getEntitiesOfClass(LivingEntity.class, new AABB(pos.above()).expandTowards(0, HEIGHT - 1, 0).inflate(0.3, 0, 0.3))) {
                living.hurtServer(level, acid, DAMAGE);
                for (EquipmentSlot slot : EquipmentSlot.VALUES) {
                    ItemStack armour = living.getItemBySlot(slot);
                    if (slot.isArmor() && armour.isDamageableItem()) armour.hurtAndBreak(2, living, slot);
                }
            }
        }
        if (stage < 9) next(level, pos, state, stage + 1, 5);
        else next(level, pos, state, 0, 400 + random.nextInt(800));
    }

    private void next(ServerLevel level, BlockPos pos, BlockState state, int stage, int delay) {
        level.setBlock(pos, state.setValue(STAGE, stage), Block.UPDATE_CLIENTS);
        level.scheduleTick(pos, this, delay);
    }
}
