package net.damn48.mixin.client;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 效果按钮修复：6 种信标效果任意等级均可点击。
 *
 * <p>26.3 中信标效果按钮是 {@code BeaconScreen$BeaconPowerButton}（内部类）。
 * 原版 {@code updateStatus(int level)} 用 {@code active = tier < level} 限制按钮：
 * 例如 1 级信标只能点击第 0 排（速度、急迫），更高排的按钮处于禁用状态。
 * 本 Mixin 在 {@code updateStatus} 返回前强制把 {@code active} 设为 {@code true}，
 * 使所有效果按钮在任何信标等级下都能点击；选中高亮、图标、悬浮提示与点击回调
 * 仍全部沿用原版实现。</p>
 *
 * <p>{@code BeaconPowerButton} 是包私有内部类，无法直接按类型引用，
 * 因此用 {@code @Mixin(targets = ...)} 按二进制名指定目标，并继承
 * {@link AbstractWidget} 以便操作 {@code active} 字段。</p>
 */
@Mixin(targets = "net.minecraft.client.gui.screens.inventory.BeaconScreen$BeaconPowerButton")
abstract class BeaconScreenButtonMixin extends AbstractWidget {
    public BeaconScreenButtonMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Inject(at = @At("TAIL"), method = "updateStatus")
    private void wacko$forceActive(int level, CallbackInfo ci) {
        this.active = true;
    }
}
