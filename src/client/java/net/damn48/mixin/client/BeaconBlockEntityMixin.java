package net.damn48.mixin.client;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.List;

/**
 * 扩展信标可选效果：主效果与辅助效果都提供全部 6 种效果。
 *
 * <p>{@code BEACON_EFFECTS} 是「按行」的效果表：</p>
 * <ul>
 *   <li>第 0~2 层供主效果按钮使用，原版每一层生成一排（按钮 tier 即层号 0/1/2）；</li>
 *   <li>第 3 层供辅助效果槽位使用，原版只取它来生成「升级到 II 级」的按钮。</li>
 * </ul>
 *
 * <p>这里前 3 层保持原版内容（每层 2 个）；第 3 层改为同样的 6 种效果。
 * 于是原版 {@code BeaconScreen.init()} 会自动生成 6 个主效果按钮与
 * 6 个真正的辅助效果按钮（{@code isPrimary = false}，tier = 3），
 * 不需要反射或伪造内部类实例。等级需求仍由原版
 * {@code getRequiredLevelsFor} 从第 0~2 层读取，因此没有改变。</p>
 *
 * <p>注意：原版还会额外生成一个冗余的 {@code BeaconUpgradePowerButton}，
 * 它由 {@link BeaconScreenMixin} 隐藏并重新排布辅助按钮。</p>
 */
@Mixin(BeaconBlockEntity.class)
public class BeaconBlockEntityMixin {

    @Shadow
    public static final List<List<Holder<MobEffect>>> BEACON_EFFECTS = List.of(
        List.of(MobEffects.SPEED, MobEffects.HASTE),
        List.of(MobEffects.REGENERATION, MobEffects.RESISTANCE),
        List.of(MobEffects.JUMP_BOOST, MobEffects.STRENGTH),
        List.of(
            MobEffects.SPEED, MobEffects.HASTE,
            MobEffects.REGENERATION, MobEffects.RESISTANCE,
            MobEffects.JUMP_BOOST, MobEffects.STRENGTH
        )
    );
}
