package de.spacers.compat;

import de.spacers.Content;
import de.spacers.SpaceRS;
import de.spacers.oil.GeneratorBlockEntity;
import de.spacers.oil.PumpjackBlockEntity;
import de.spacers.oil.RefineryBlockEntity;
import de.spacers.power.ElectrolyzerBlockEntity;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.AbstractRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

import java.util.List;

/**
 * JEI pages for the machines that work without vanilla recipes. Amounts per second (20 ticks), taken from the
 * machines' own constants. JEI finds this class by its annotation; without JEI it is never loaded.
 */
@JeiPlugin
public class SpaceRSJei implements IModPlugin {
    /** One process: items and fluids in, fluids out, energy used (or made, if negative) per second; {@code made}: items out. */
    record Step(List<ItemStack> items, List<Flow> in, List<Flow> out, int fe, List<ItemStack> made) {
        Step(List<ItemStack> items, List<Flow> in, List<Flow> out, int fe) {
            this(items, in, out, fe, List.of());
        }
    }

    record Machine(IRecipeType<Step> type, ItemLike block, List<Step> steps) {
    }

    static final int S = 20;

    static IRecipeType<Step> type(String name) {
        return IRecipeType.create(SpaceRS.MODID, name, Step.class);
    }

    record Flow(Fluid fluid, int mb) {
    }

    static Flow fluid(Fluid f, int mb) {
        return new Flow(f, mb);
    }

    static List<Machine> machines() {
        return List.of(
                new Machine(type("electrolyzer"), Content.ELECTROLYZER.get(), List.of(new Step(List.of(),
                        List.of(fluid(Fluids.WATER, ElectrolyzerBlockEntity.RATE * S)),
                        List.of(fluid(Content.HYDROGEN.get(), ElectrolyzerBlockEntity.RATE * S),
                                fluid(Content.LIQUID_OXYGEN.get(), ElectrolyzerBlockEntity.RATE * S / 2)),
                        ElectrolyzerBlockEntity.COST * S),
                        new Step(List.of(new ItemStack(Content.HEAVY_ICE.get())), List.of(), List.of(), ElectrolyzerBlockEntity.COST * S, List.of(new ItemStack(Content.DEUTERIUM.get()))))),
                new Machine(type("refinery"), Content.REFINERY.get(), List.of(
                        new Step(List.of(), List.of(fluid(Content.CRUDE_OIL.get(), RefineryBlockEntity.OIL * S)),
                                List.of(fluid(Content.FUEL.get(), S)), RefineryBlockEntity.COST * S),
                        new Step(List.of(), List.of(fluid(Content.METHANE.get(), RefineryBlockEntity.METHANE * S)),
                                List.of(fluid(Content.HYDROGEN.get(), RefineryBlockEntity.HYDROGEN * S)), RefineryBlockEntity.COST * S, List.of(new ItemStack(Content.GRAPHITE.get()))),
                        new Step(List.of(new ItemStack(Content.OIL_SAND.get())), List.of(),
                                List.of(fluid(Content.CRUDE_OIL.get(), RefineryBlockEntity.SAND_OIL)), 0))),
                new Machine(type("pumpjack"), Content.PUMPJACK.get(), List.of(new Step(List.of(), List.of(),
                        List.of(fluid(Content.CRUDE_OIL.get(), PumpjackBlockEntity.RATE * S)), PumpjackBlockEntity.COST * S))),
                new Machine(type("generator"), Content.GENERATOR.get(), List.of(
                        new Step(List.of(), List.of(fluid(Content.CRUDE_OIL.get(), S)), List.of(), -GeneratorBlockEntity.RATE * S),
                        new Step(List.of(), List.of(fluid(Content.METHANE.get(), S)), List.of(), -GeneratorBlockEntity.RATE * S))));
    }

    @Override
    public Identifier getPluginUid() {
        return Identifier.fromNamespaceAndPath(SpaceRS.MODID, "jei");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration r) {
        var gui = r.getJeiHelpers().getGuiHelper();
        long unit = r.getJeiHelpers().getPlatformFluidHelper().bucketVolume() / 1_000; // JEI counts as the loader does: mB, or droplets on Fabric
        for (Machine m : machines())
            r.addRecipeCategories(new AbstractRecipeCategory<>(m.type, m.block.asItem().getDefaultInstance().getHoverName(),
                    gui.createDrawableItemLike(m.block), 120, 40) {
                @Override
                public void setRecipe(IRecipeLayoutBuilder b, Step s, IFocusGroup focuses) {
                    int x = 0;
                    for (ItemStack i : s.items) b.addInputSlot(x++ * 18, 0).setStandardSlotBackground().add(i);
                    for (Flow f : s.in) b.addInputSlot(x++ * 18, 0).setStandardSlotBackground().setFluidRenderer(f.mb * unit, false, 16, 16).add(f.fluid, f.mb * unit);
                    x = 0;
                    for (Flow f : s.out) b.addOutputSlot(66 + x++ * 26, 0).setOutputSlotBackground().setFluidRenderer(f.mb * unit, false, 16, 16).add(f.fluid, f.mb * unit);
                    for (ItemStack i : s.made) {
                        var out = b.addOutputSlot(66 + x++ * 26, 0).setOutputSlotBackground().add(i);
                        if (i.is(Content.GRAPHITE.get())) out.addRichTooltipCallback((slot, tip) -> tip.add(Component.translatable("jei.spacers.per_methane", RefineryBlockEntity.METHANE_PER_GRAPHITE)));
                    }
                }

                @Override
                public void createRecipeExtras(IRecipeExtrasBuilder b, Step s, IFocusGroup focuses) {
                    b.addRecipeArrow().setPosition(38, 0);
                    if (s.fe != 0) b.addText(Component.translatable(s.fe > 0 ? "jei.spacers.uses" : "jei.spacers.makes", Math.abs(s.fe)), 120, 12).setPosition(0, 26);
                }
            });
    }

    @Override
    public void registerRecipes(IRecipeRegistration r) {
        for (Machine m : machines()) r.addRecipes(m.type, m.steps);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration r) {
        for (Machine m : machines()) r.addCraftingStation(m.type, m.block);
    }
}
