package io.github.bertie_mc.bertieprogression.gametest;

import io.github.bertie_mc.bertieprogression.RemovedItems;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@GameTestHolder("bertieprogression")
@PrefixGameTestTemplate(false)
public final class FiltersBowlsGameTests {
    @GameTest(template = "empty")
    public static void filtersAndRestoredBowlsUseAvailableIngredients(GameTestHelper helper) {
        var level = helper.getLevel();
        var recipes = level.getRecipeManager();
        for (var name : List.of("air_filter", "air_filter_from_dust_sieve")) {
            var recipe = recipes.byKey(id("unbound:" + name)).orElseThrow().value();
            helper.assertTrue(
                    BuiltInRegistries.RECIPE_SERIALIZER
                            .getKey(recipe.getSerializer())
                            .equals(id("create:mechanical_crafting")),
                    "Filter must use the mechanical wall");
            helper.assertTrue(recipe.getIngredients().size() == 12, "Filter must be three rows by four columns");
            helper.assertTrue(
                    recipe.getResultItem(level.registryAccess()).getCount() == (name.equals("air_filter") ? 1 : 2),
                    "Wrong filter output");
        }
        var compressor = recipes.byKey(id("unbound:compressor")).orElseThrow().value();
        var sheet = new ItemStack(BuiltInRegistries.ITEM.get(id("bertieprogression:iron_sheet")));
        helper.assertTrue(
                compressor.getIngredients().size() == 9
                        && compressor.getIngredients().stream()
                                        .filter(i -> i.test(sheet))
                                        .count()
                                == 4,
                "Compressor corners need four Iron Sheets");
        for (var material : List.of("basalt_scute", "crawler_plate")) {
            var recipe = recipes.byKey(id("unbound:heat_tile_from_" + material))
                    .orElseThrow()
                    .value();
            var flint = new ItemStack(BuiltInRegistries.ITEM.get(id("berlordscarving:flint_big_slate")));
            var plate = new ItemStack(BuiltInRegistries.ITEM.get(id("unbound:" + material)));
            helper.assertTrue(
                    recipe.getIngredients().stream().filter(i -> i.test(flint)).count() == 3
                            && recipe.getIngredients().stream()
                                            .filter(i -> i.test(plate))
                                            .count()
                                    == 4,
                    "Heat Tile diagonal/material layout changed");
            helper.assertTrue(
                    recipes.byKey(id("bertieprogression:unbound/mechanical/heat_tile_from_" + material))
                            .isPresent(),
                    "Mechanical Heat Tile alternative missing");
        }
        for (var name : List.of("calcite", "basalt", "enlightenment")) {
            var bowl = id("pastel:item_bowl_" + name);
            helper.assertTrue(
                    BuiltInRegistries.ITEM.containsKey(bowl) && !RemovedItems.isRemoved(bowl),
                    "Restored bowl remains hidden");
            if (!name.equals("enlightenment")) {
                var recipe = recipes.byKey(id("pastel:pedestal/tier3/item_bowl_" + name))
                        .orElseThrow()
                        .value();
                helper.assertTrue(
                        BuiltInRegistries.RECIPE_SERIALIZER
                                .getKey(recipe.getSerializer())
                                .equals(id("minecraft:crafting_shaped")),
                        "Bowl needs ordinary crafting after pedestal retirement");
                helper.assertTrue(
                        recipe.getIngredients().stream()
                                .flatMap(i -> java.util.Arrays.stream(i.getItems()))
                                .noneMatch(RemovedItems::isRemoved),
                        "Bowl still requires withdrawn materials");
            }
        }
        helper.succeed();
    }

    private static ResourceLocation id(String value) {
        return ResourceLocation.parse(value);
    }
}
