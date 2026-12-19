package net.damn48.mixin.client;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * 读取容器界面当前的 {@code leftPos} / {@code topPos}。
 * 这两个字段声明在 {@link AbstractContainerScreen}，而不是 {@code BeaconScreen}，
 * 因此必须以此类为目标，不能到子类里查找。
 */
@Mixin(AbstractContainerScreen.class)
public interface ContainerScreenAccessor {

    @Accessor("leftPos")
    int wacko$getLeftPos();

    @Accessor("topPos")
    int wacko$getTopPos();
}
