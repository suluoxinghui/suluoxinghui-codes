package com.annihilation.mixin;

import com.annihilation.Annihilation;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 示例 Mixin：往 MinecraftServer.loadWorld() 开头插入代码。
 * 只在服务端（含单人存档）加载世界时触发，日志以 (annihilation) 前缀输出。
 */
@Mixin(MinecraftServer.class)
public class ExampleMixin {

    @Inject(at = @At("HEAD"), method = "loadWorld")
    private void init(CallbackInfo info) {
        Annihilation.LOGGER.info("Mixin works: server is loading the world");
    }
}
