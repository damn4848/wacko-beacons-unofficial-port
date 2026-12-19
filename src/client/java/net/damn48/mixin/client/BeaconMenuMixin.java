package net.damn48.mixin.client;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.inventory.BeaconMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * 服务端校验绕过：低级信标也能写入原本需要更高等级的效果。
 *
 * <p>在 26.3 中，服务端 {@code BeaconMenu.updateEffects} 会调用
 * {@code BeaconBlockEntity.validateEffects(primary, secondary, levels)} 校验：
 * 副效果要求信标达到 4 级，效果本身也有各自的最低需求等级；
 * 校验失败会返回 false，由菜单拒绝此次修改（不会写入方块实体）。</p>
 *
 * <p>本 Mixin 用 {@code @Redirect} 让这次校验恒返回 {@code true}，
 * 使界面任意等级下选中的主、副效果都能正常提交并保存。</p>
 *
 * <p>⚠ 本 Mixin 位于客户端源码集：单人游戏（集成服务端）中生效；
 * 独立服务端必须在服务端同样安装本模组，效果才会生效。</p>
 */
@Mixin(BeaconMenu.class)
public class BeaconMenuMixin {
    @Redirect(
        method = "updateEffects",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/level/block/entity/BeaconBlockEntity;validateEffects(Lnet/minecraft/core/Holder;Lnet/minecraft/core/Holder;I)Z"
        )
    )
    private boolean wacko$bypassValidation(Holder<MobEffect> primary, Holder<MobEffect> secondary, int levels) {
        return true;
    }
}
