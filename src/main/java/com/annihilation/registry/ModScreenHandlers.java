package com.annihilation.registry;

import com.annihilation.Annihilation;
import com.annihilation.Block.ScreenHandler.Crusher_mk1ScreenHandler;
import com.annihilation.Block.ScreenHandler.Furnace_generatorScreenHandler;
import com.annihilation.Block.data.Crusher_mk1_Data;
import com.annihilation.Block.data.Furnace_generator_Data;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public final class ModScreenHandlers {

    public static final ScreenHandlerType<Crusher_mk1ScreenHandler> CRUSHER_MK_1_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Annihilation.MOD_ID, "crusher_mk1"),
                    new ExtendedScreenHandlerType<>(Crusher_mk1ScreenHandler::new, Crusher_mk1_Data.CODEC));

    public static final ScreenHandlerType<Furnace_generatorScreenHandler> FURNACE_GENERATOR_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(Annihilation.MOD_ID, "furnace_generator"),
                    new ExtendedScreenHandlerType<>(Furnace_generatorScreenHandler::new, Furnace_generator_Data.CODEC));

    /** 显式入口：访问本类即触发静态字段初始化。 */
    public static void register() {
    }

    private ModScreenHandlers() {
    }
}
