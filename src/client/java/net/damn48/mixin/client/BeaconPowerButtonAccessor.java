package net.damn48.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * 只读访问原版 {@code BeaconScreen$BeaconPowerButton} 的 {@code isPrimary} 字段，
 * 供 {@link BeaconScreenMixin} 区分主效果按钮与辅助效果按钮。
 * 子类 {@code BeaconUpgradePowerButton} 会继承这个访问方法。
 */
@Mixin(targets = "net.minecraft.client.gui.screens.inventory.BeaconScreen$BeaconPowerButton")
public interface BeaconPowerButtonAccessor {

    @Accessor("isPrimary")
    boolean wacko$isPrimary();
}
