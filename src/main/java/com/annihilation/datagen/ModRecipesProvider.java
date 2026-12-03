package com.annihilation.datagen;

import com.annihilation.Annihilation;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.RecipeProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipesProvider extends FabricRecipeProvider {

    private static final String[][] METALS = {
            {"copper_ingot", "copper_block", "copper_nugget"},
            {"tin_ingot", "tin_block", "tin_nugget"},
            {"silver_ingot", "silver_block", "silver_nugget"},
            {"aluminium_ingot", "aluminium_block", "aluminium_nugget"},
            {"lead_ingot", "lead_block", "lead_nugget"},
            {"nickel_ingot", "nickel_block", "nickel_nugget"},
            {"chromium_ingot", "chromium_block", "chromium_nugget"},
            {"tungsten_ingot", "tungsten_block", "tungsten_nugget"},
            {"lithium_ingot", "lithium_block", "lithium_nugget"},
            {"steel_ingot", "steel_block", "steel_nugget"},
            {"aluminium_copper_ingot", "aluminium_copper_block", "aluminium_copper_nugget"},
            {"nichrome_ingot", "nichrome_block", "nichrome_nugget"},
            {"tungsten_steel_ingot", "tungsten_steel_block", "tungsten_steel_nugget"},
            {"basic_alloy_ingot", "basic_alloy_block", "basic_alloy_nugget"},
            {"advanced_alloy_ingot", "advanced_alloy_block", "advanced_alloy_nugget"},
            {"annihilation_alloy_ingot", "annihilation_alloy_block", "annihilation_alloy_nugget"}
    };

    private static final String[][] PLATES = {
            {"annihilation:copper_ingot", "annihilation:copper_plate"},
            {"minecraft:iron_ingot", "annihilation:iron_plate"},
            {"minecraft:gold_ingot", "annihilation:gold_plate"},
            {"annihilation:tin_ingot", "annihilation:tin_plate"},
            {"annihilation:silver_ingot", "annihilation:silver_plate"},
            {"annihilation:aluminium_ingot", "annihilation:aluminium_plate"},
            {"annihilation:lead_ingot", "annihilation:lead_plate"},
            {"annihilation:lithium_ingot", "annihilation:lithium_plate"},
            {"annihilation:nickel_ingot", "annihilation:nickel_plate"},
            {"annihilation:chromium_ingot", "annihilation:chromium_plate"}
    };

    private static final String[][] SOFT_GEARS = {
            {"annihilation:copper_ingot", "annihilation:copper_gear"},
            {"annihilation:tin_ingot", "annihilation:tin_gear"},
            {"annihilation:silver_ingot", "annihilation:silver_gear"},
            {"annihilation:aluminium_ingot", "annihilation:aluminium_gear"},
            {"annihilation:lead_ingot", "annihilation:lead_gear"},
            {"annihilation:lithium_ingot", "annihilation:lithium_gear"},
            {"annihilation:nickel_ingot", "annihilation:nickel_gear"},
            {"annihilation:chromium_ingot", "annihilation:chromium_gear"},
            {"minecraft:gold_ingot", "annihilation:gold_gear"}
    };

    /** 可用钳子绕制的线圈：和锤板相同的 10 种软/中软金属。 */
    private static final String[][] SOFT_COILS = {
            {"annihilation:copper_ingot", "annihilation:copper_coil"},
            {"minecraft:iron_ingot", "annihilation:iron_coil"},
            {"minecraft:gold_ingot", "annihilation:gold_coil"},
            {"annihilation:tin_ingot", "annihilation:tin_coil"},
            {"annihilation:silver_ingot", "annihilation:silver_coil"},
            {"annihilation:aluminium_ingot", "annihilation:aluminium_coil"},
            {"annihilation:lead_ingot", "annihilation:lead_coil"},
            {"annihilation:lithium_ingot", "annihilation:lithium_coil"},
            {"annihilation:nickel_ingot", "annihilation:nickel_coil"},
            {"annihilation:chromium_ingot", "annihilation:chromium_coil"}
    };

    private static final String[][] ORE_SMELTING = {
            {"copper_ore", "copper_ingot"},
            {"tin_ore", "tin_ingot"},
            {"silver_ore", "silver_ingot"},
            {"aluminium_ore", "aluminium_ingot"},
            {"lead_ore", "lead_ingot"},
            {"nickel_ore", "nickel_ingot"},
            {"chromium_ore", "chromium_ingot"},
            {"tungsten_ore", "tungsten_ingot"},
            {"lithium_ore", "lithium_ingot"}
    };

    private static final String[][] DUST_SMELTING = {
            {"copper_dust", "copper_ingot"},
            {"tin_dust", "tin_ingot"},
            {"silver_dust", "silver_ingot"},
            {"aluminium_dust", "aluminium_ingot"},
            {"lead_dust", "lead_ingot"},
            {"nickel_dust", "nickel_ingot"},
            {"chromium_dust", "chromium_ingot"},
            {"tungsten_dust", "tungsten_ingot"},
            {"lithium_dust", "lithium_ingot"},
            {"steel_dust", "steel_ingot"},
            {"aluminium_copper_dust", "aluminium_copper_ingot"},
            {"nichrome_dust", "nichrome_ingot"},
            {"tungsten_steel_dust", "tungsten_steel_ingot"},
            {"basic_alloy_dust", "basic_alloy_ingot"},
            {"advanced_alloy_dust", "advanced_alloy_ingot"},
            {"annihilation_alloy_dust", "annihilation_alloy_ingot"},
            {"iron_dust", "minecraft:iron_ingot"},
            {"gold_dust", "minecraft:gold_ingot"}
    };

    public ModRecipesProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        for (String[] metal : METALS) {
            Item ingot = item(metal[0]);
            Item block = item(metal[1]);
            Item nugget = item(metal[2]);

            // 9 锭 → 1 块
            offer(exporter, block, 1, ingot, 9);
            // 1 块 → 9 锭
            offer(exporter, ingot, 9, block, 1);
            // 1 锭 → 9 粒
            offer(exporter, nugget, 9, ingot, 1);
            // 9 粒 → 1 锭
            offer(exporter, ingot, 1, nugget, 9);
        }

        // 湮灭物质链
        Item annihilationIngot = item("annihilation_ingot");
        Item annihilationNugget = item("annihilation_nugget");
        Item annihilationBlock = item("annihilation_block");
        offer(exporter, annihilationBlock, 1, annihilationIngot, 9);
        offer(exporter, annihilationIngot, 1, annihilationNugget, 9);

        // 锻造锤敲板
        Item hammer = item("forging_hammer");
        for (String[] plate : PLATES) {
            Item ingot = item(plate[0]);
            Item result = item(plate[1]);
            ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, result, 1)
                    .input(ingot)
                    .input(hammer)
                    .criterion(RecipeProvider.hasItem(ingot), RecipeProvider.conditionsFromItem(ingot))
                    .offerTo(exporter, Annihilation.id(
                            "crafting_shapeless/" + path(plate[1]) + "_from_" + path(plate[0])));
        }

        // 锻造锤：3 铁锭 + 2 木棍
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, hammer)
                .pattern("III")
                .pattern("ISI")
                .pattern(" S ")
                .input('I', Items.IRON_INGOT)
                .input('S', Items.STICK)
                .criterion(RecipeProvider.hasItem(Items.IRON_INGOT),
                        RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter, Annihilation.id("crafting_shaped/forging_hammer"));

        // 锉刀：2 铁锭 + 1 木棍
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, item("file"))
                .pattern("  I")
                .pattern(" I ")
                .pattern("S  ")
                .input('I', Items.IRON_INGOT)
                .input('S', Items.STICK)
                .criterion(RecipeProvider.hasItem(Items.IRON_INGOT),
                        RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter, Annihilation.id("crafting_shaped/file"));

        // 钳子：2 铁锭 + 3 木棍
        ShapedRecipeJsonBuilder.create(RecipeCategory.TOOLS, item("pliers"))
                .pattern(" I ")
                .pattern("MMI")
                .pattern(" M ")
                .input('I', Items.IRON_INGOT)
                .input('M', Items.STICK)
                .criterion(RecipeProvider.hasItem(Items.IRON_INGOT),
                        RecipeProvider.conditionsFromItem(Items.IRON_INGOT))
                .offerTo(exporter, Annihilation.id("crafting_shaped/pliers"));

        // 齿轮：十字 4 锭 + 锉刀 → 1 齿轮（只有软金属）
        Item file = item("file");
        for (String[] gear : SOFT_GEARS) {
            Item ingot = item(gear[0]);
            Item result = item(gear[1]);
            ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, result, 1)
                    .pattern(" I ")
                    .pattern("IFI")
                    .pattern(" I ")
                    .input('I', ingot)
                    .input('F', file)
                    .criterion(RecipeProvider.hasItem(ingot), RecipeProvider.conditionsFromItem(ingot))
                    .offerTo(exporter, Annihilation.id("crafting_shaped/" + path(gear[1])));
        }

        // 线圈：钳子 + 1 对应金属锭 → 2 线圈（只有软/中软金属）
        Item pliers = item("pliers");
        for (String[] coil : SOFT_COILS) {
            Item ingot = item(coil[0]);
            Item result = item(coil[1]);
            ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, result, 2)
                    .input(ingot)
                    .input(pliers)
                    .criterion(RecipeProvider.hasItem(ingot), RecipeProvider.conditionsFromItem(ingot))
                    .offerTo(exporter, Annihilation.id(
                            "crafting_shapeless/" + path(coil[1]) + "_from_" + path(coil[0])));
        }
        // 矿石 → 金属锭（熔炉，1 矿 → 1 锭，0.7 经验 / 200 tick）
        for (String[] smelting : ORE_SMELTING) {
            Item ore = item(smelting[0]);
            Item ingot = item(smelting[1]);
            RecipeProvider.offerSmelting(exporter, List.of(ore), RecipeCategory.MISC, ingot, 0.7F, 200, "");
        }

        // 金属粉 → 金属锭（熔炉，1:1）
        for (String[] smelting : DUST_SMELTING) {
            Item dust = item(smelting[0]);
            Item ingot = item(smelting[1]);
            RecipeProvider.offerSmelting(exporter, List.of(dust), RecipeCategory.MISC, ingot, 0.7F, 200, "");
        }
    }

    /** 单输入无序配方：id 统一为 crafting_shapeless/<产物>_from_<输入>。 */
    private static void offer(RecipeExporter exporter, Item result, int count, Item input, int inputCount) {
        ShapelessRecipeJsonBuilder.create(RecipeCategory.MISC, result, count)
                .input(input, inputCount)
                .criterion(RecipeProvider.hasItem(input), RecipeProvider.conditionsFromItem(input))
                .offerTo(exporter, Annihilation.id(
                        "crafting_shapeless/" + pathOf(result) + "_from_" + pathOf(input)));
    }

    private static String pathOf(Item item) {
        return Registries.ITEM.getId(item).getPath();
    }

    private static Item item(String id) {
        return Registries.ITEM.get(id.contains(":") ? Identifier.of(id) : Annihilation.id(id));
    }

    /** 去掉命名空间，只留配方文件名要用的路径。 */
    private static String path(String id) {
        return id.contains(":") ? id.substring(id.indexOf(':') + 1) : id;
    }
}
