package io.github.bertie_mc.bertieprogression.gametest;

import com.stal111.forbidden_arcanus.common.block.entity.forge.HephaestusForgeLevel;
import com.stal111.forbidden_arcanus.common.block.entity.forge.ritual.result.CreateItemResult;
import com.stal111.forbidden_arcanus.core.registry.FARegistries;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("bertieprogression")
@PrefixGameTestTemplate(false)
public final class RocketRecipesGameTests {
    @GameTest(template = "empty")
    public static void capturedRecipesAndLunarRitualDecodeWithoutOldBypasses(GameTestHelper helper) {
        var level = helper.getLevel();
        var recipes = level.getRecipeManager();
        for (var entry : Map.ofEntries(
                        Map.entry("unbound:heat_tile", 1),
                        Map.entry("unbound:nose_cone", 1),
                        Map.entry("unbound:rocket_fin", 1),
                        Map.entry("unbound:fuel_tank", 2),
                        Map.entry("unbound:rocket_hull", 1),
                        Map.entry("unbound:rocket_engine", 1),
                        Map.entry("unbound:nozzle", 1),
                        Map.entry("bertieprogression:unbound/mechanical/heat_tile", 1),
                        Map.entry("bertieprogression:unbound/mechanical/nose_cone", 1),
                        Map.entry("unbound:heat_tile_from_basalt_scute", 2),
                        Map.entry("unbound:heat_tile_from_crawler_plate", 2))
                .entrySet()) {
            var holder = recipes.byKey(id(entry.getKey())).orElseThrow();
            helper.assertTrue(
                    holder.value().getResultItem(level.registryAccess()).getCount() == entry.getValue(),
                    "Wrong output count: " + entry.getKey());
            if (entry.getKey().startsWith("unbound:") && !entry.getKey().contains("_from_"))
                helper.assertTrue(
                        BuiltInRegistries.RECIPE_SERIALIZER
                                .getKey(holder.value().getSerializer())
                                .equals(id("avaritia:shaped_table")),
                        "Rocket part still uses ordinary crafting: " + entry.getKey());
        }
        for (var variant : java.util.List.of("rocket_fin", "fuel_tank"))
            helper.assertTrue(
                    recipes.byKey(id("unbound:" + variant + "_from_ferrotitanium"))
                            .isEmpty(),
                    "Withdrawn Ferrotitanium route remains: " + variant);
        helper.assertTrue(recipes.byKey(id("unbound:lunar_rocket")).isEmpty(), "Old cabin crafting bypass remains");
        helper.assertTrue(
                recipes.byKey(id("mekanism:digital_miner")).isEmpty(), "Old Digital Miner crafting bypass remains");
        var miner = recipes.byKey(id("bertieprogression:crafting/mekanism/digital_miner"))
                .orElseThrow()
                .value();
        helper.assertTrue(miner.getIngredients().size() == 49, "Digital Miner lost its complete 7x7 layout");
        var ritual =
                level.registryAccess().registryOrThrow(FARegistries.RITUAL).get(id("bertieprogression:lunar_rocket"));
        helper.assertTrue(ritual != null && ritual.inputs().size() == 4, "Lunar ritual failed to decode");
        var essence = ritual.requirements().essences();
        helper.assertTrue(
                essence.aureal() == HephaestusForgeLevel.TWO.getMaxAureal()
                        && essence.blood() == 6000
                        && essence.souls() == 35
                        && essence.experience() == 1000,
                "Lunar essence costs changed");
        helper.assertTrue(
                !ritual.requirements().tier().test(1)
                        && ritual.requirements().tier().test(2),
                "Lunar cabin does not require Forge II");
        var inputs = ritual.inputs().stream()
                .flatMap(input -> java.util.stream.IntStream.range(0, input.amount())
                        .mapToObj(i -> input.ingredient().getItems()[0].copy()))
                .toList();
        helper.assertTrue(
                inputs.size() == 8
                        && ritual.checkIngredients(
                                inputs,
                                new ItemStack(BuiltInRegistries.ITEM.get(id("mythsandlegends:bound_soul_ingot")))),
                "Lunar ritual inputs do not match eight pedestal items");
        helper.assertTrue(
                ((CreateItemResult) ritual.result())
                        .result()
                        .is(BuiltInRegistries.ITEM.get(id("unbound:lunar_rocket"))),
                "Lunar ritual yields wrong item");
        helper.succeed();
    }

    private static ResourceLocation id(String value) {
        return ResourceLocation.parse(value);
    }
}
