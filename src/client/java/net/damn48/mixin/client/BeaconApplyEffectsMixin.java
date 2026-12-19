package net.damn48.mixin.client;

import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * 效果施加修复：取消辅助效果与 II 级效果必须达到 4 级（满级金字塔）的硬编码门槛。
 *
 * <p>原版 {@code applyEffects} 中共有两处对常量 4 的比较 {@code levels >= 4}：</p>
 * <ul>
 *   <li>第一处决定「主、副效果相同 → 以 amplifier = 1（II 级）施加主效果」；</li>
 *   <li>第二处决定「主、副效果不同 → 再以 amplifier = 0（I 级）施加副效果」。</li>
 * </ul>
 *
 * <p>本 Mixin 用 {@code @ModifyConstant} 把这两处的 4 改为 0，相当于取消等级门槛，
 * 其余逻辑完全交给原版：</p>
 * <ul>
 *   <li>只选主效果 → 原版以 amplifier = 0 正常施加主效果；</li>
 *   <li>主、副效果不同 → 两个效果分别生效；</li>
 *   <li>主、副效果相同 → 只施加该效果，amplifier = 1，即 II 级。</li>
 * </ul>
 *
 * <p>作用半径、持续时长仍按信标实际等级计算，未做任何修改；
 * 原版方法体没有被取消或重写。</p>
 *
 * <p>⚠ 为何不用 {@code @Inject + cancel}：carpet-org-addition 的
 * {@code BeaconBlockEntityMixin} 通过 mixinextras 的 {@code @WrapOperation}
 * 注入本方法内对 {@code getEntitiesOfClass} 的调用，用来改写信标作用范围
 * （{@code BEACON_RANGE_EXPAND} / {@code BEACON_WORLD_HEIGHT} 规则）。
 * 一旦取消原方法，它的注入点就永远不会执行，导致其范围规则静默失效。
 * {@code @ModifyConstant} 只改写两处比较用的常量，不拦截方法调用，双方可以共存。</p>
 */
@Mixin(BeaconBlockEntity.class)
public class BeaconApplyEffectsMixin {

    @ModifyConstant(method = "applyEffects", constant = @Constant(intValue = 4))
    private static int wacko$removeLevelGate(int original) {
        return 0;
    }
}
