package com.annihilation.client.ui.machines;

import com.annihilation.client.ui.UegMachineScreen;
import com.annihilation.client.ui.UegMotion;
import com.annihilation.client.ui.UegPrimitives;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;

import java.util.List;

/**
 * 自动生成自 tools/ui-workbench/blueprints/wind_generator.json。
 * 风力发电机 (WINDGEN-01) — 流浪地球风格 Screen 实现模板。
 *
 * 接入方式：让目标 ScreenHandler 实现 TelemetrySource，或构造时传入 lambda 适配器。
 */
public class WindGeneratorUegScreen<T extends ScreenHandler> extends UegMachineScreen<T> {

    public interface TelemetrySource {
        float progress();
        default float secondaryProgress() { return 0.0f; }
        default float energyRatio() { return 0.0f; }
        default float fluidRatio() { return 0.0f; }
        default float burnRatio() { return 0.0f; }
        default long energyNow() { return 0L; }
        default long energyMax() { return 0L; }
        default int fluidMb() { return 0; }
        default int powerRate() { return 0; }
        default int altitudeY() { return 64; }
        default UegMotion.MachineStatus status() {
            return (progress() > 0.0f || secondaryProgress() > 0.0f || burnRatio() > 0.0f || powerRate() > 0)
                    ? UegMotion.MachineStatus.ACTIVE
                    : UegMotion.MachineStatus.IDLE;
        }
        default String format(String template) {
            if (template == null) {
                return "";
            }
            return template
                    .replace("{progress_pct}", String.valueOf(Math.round(progress() * 100)))
                    .replace("{progress_2_pct}", String.valueOf(Math.round(secondaryProgress() * 100)))
                    .replace("{energy_pct}", String.valueOf(Math.round(energyRatio() * 100)))
                    .replace("{energy_now}", String.valueOf(energyNow()))
                    .replace("{energy_max}", String.valueOf(energyMax()))
                    .replace("{fluid_mb}", String.valueOf(fluidMb()))
                    .replace("{burn_pct}", String.valueOf(Math.round(burnRatio() * 100)))
                    .replace("{power_rate}", String.valueOf(powerRate()))
                    .replace("{altitude_y}", String.valueOf(altitudeY()));
        }
    }

    private final TelemetrySource data;

    public WindGeneratorUegScreen(T handler, PlayerInventory inventory, Text title, TelemetrySource data) {
        super(
                handler,
                inventory,
                title,
                WindGeneratorUiSpec.TEXTURE,
                WindGeneratorUiSpec.WIDTH,
                WindGeneratorUiSpec.HEIGHT,
                WindGeneratorUiSpec.THEME,
                WindGeneratorUiSpec.MOTION
        );
        this.data = data;
    }

    @Override
    protected void renderUegWidgets(DrawContext context, int left, int top, int mouseX, int mouseY, float delta) {
        UegPrimitives.drawWaveform(context, left + 20, top + 38, 84, 28, data.progress(), "wind", this.theme);
        UegPrimitives.drawProgressIndicator(context, left + 20, top + 70, 84, 12, data.progress(), "chevron_arrow", this.theme, this.motion);
        UegPrimitives.drawTelemetryText(context, this.textRenderer, data.format("ALTITUDE"), left + 110, top + 39, 46, "left", this.theme.textSecondary());
        UegPrimitives.drawTelemetryText(context, this.textRenderer, data.format("Y = {altitude_y}"), left + 110, top + 48, 46, "left", this.theme.accentPrimary());
        UegPrimitives.drawTelemetryText(context, this.textRenderer, data.format("OUTPUT"), left + 110, top + 60, 46, "left", this.theme.textSecondary());
        UegPrimitives.drawTelemetryText(context, this.textRenderer, data.format("+{power_rate} J/T"), left + 110, top + 69, 46, "left", this.theme.accentPrimary());
        UegPrimitives.drawSegmentedEnergyBar(context, left + 171, top + 38, 14, 38, data.energyRatio(), this.theme, this.motion);
        UegPrimitives.drawTelemetryText(context, this.textRenderer, data.format("{energy_pct}%"), left + 165, top + 79, 30, "center", this.theme.accentPrimary());
        UegPrimitives.drawStatusBeacon(context, left + 176, top + 7, 22, 9, data.status(), this.theme, this.motion);
    }

    @Override
    protected void renderUegTooltips(DrawContext context, int left, int top, int mouseX, int mouseY) {
        if (UegPrimitives.isInside(mouseX, mouseY, left + 20, top + 38, 84, 28)) {
            UegPrimitives.drawUegTooltip(context, this.textRenderer, mouseX, mouseY, this.width, this.height, this.theme, List.of(
                    Text.literal("AERO TURBINE // 风力气动波形"),
                    Text.literal(data.format("ALTITUDE Y={altitude_y} · +{power_rate} J/t"))
            ));
            return;
        }
        if (UegPrimitives.isInside(mouseX, mouseY, left + 20, top + 70, 84, 12)) {
            UegPrimitives.drawUegTooltip(context, this.textRenderer, mouseX, mouseY, this.width, this.height, this.theme, List.of(
                    Text.literal("PROCESS // 工艺进度"),
                    Text.literal(data.format("PROGRESS: {progress_pct}%"))
            ));
            return;
        }
        if (UegPrimitives.isInside(mouseX, mouseY, left + 171, top + 38, 14, 38)) {
            UegPrimitives.drawUegTooltip(context, this.textRenderer, mouseX, mouseY, this.width, this.height, this.theme, List.of(
                    Text.literal("POWER CORE // 储能监控"),
                    Text.literal(data.format("{energy_now} / {energy_max} E ({energy_pct}%)")),
                    Text.literal(data.format("RATE: {power_rate} J/t"))
            ));
            return;
        }
        if (UegPrimitives.isInside(mouseX, mouseY, left + 176, top + 7, 22, 9)) {
            UegPrimitives.drawUegTooltip(context, this.textRenderer, mouseX, mouseY, this.width, this.height, this.theme, List.of(
                    Text.literal("UEG STATUS // 终端状态"),
                    Text.literal("STATE: " + data.status().name())
            ));
            return;
        }
    }
}
