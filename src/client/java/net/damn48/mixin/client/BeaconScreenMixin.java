package net.damn48.mixin.client;

import net.damn48.WackoBeaconsClient;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.screens.inventory.BeaconScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * 信标界面的按钮排布与显隐。
 *
 * <p>经 {@link BeaconBlockEntityMixin} 扩展效果表后，原版 {@code BeaconScreen.init()}
 * 会自动创建并注册：</p>
 * <ul>
 *   <li>6 个主效果按钮（2 列 × 3 行，{@code isPrimary = true}）；</li>
 *   <li>6 个普通辅助效果按钮（{@code isPrimary = false}，tier = 3）；</li>
 *   <li>1 个原版「II 级升级」按钮（{@code BeaconUpgradePowerButton}）；</li>
 *   <li>原版确认、取消按钮。</li>
 * </ul>
 *
 * <p>原版按单个槽位的公式摆放这些按钮：6 个普通辅助按钮会挤在同一行并互相重叠，
 * 还会压到主效果按钮与升级按钮。这里在 {@code init} 末尾做两件事：</p>
 * <ul>
 *   <li>主效果按钮保持原版位置与顺序；</li>
 *   <li>6 个辅助按钮改排成右侧面板内的 2 列 × 3 行，与左侧主效果逐行对齐。</li>
 * </ul>
 *
 * <p>原版的 {@code BeaconUpgradePowerButton} 只能把当前主效果当作辅助效果来升到 II 级，
 * 在本版本已有 6 个独立辅助按钮后已属冗余，而且原版给它的位置会越出界面。
 * 因此 {@link BeaconScreenMixin} 在 {@code init} 以及每次 {@code updateButtons} 之后
 * 都把它设为不可见且不可点击；主、副相同 → II 级仍由原版合成逻辑处理。</p>
 */
@Mixin(BeaconScreen.class)
public class BeaconScreenMixin {

    /**
     * 右侧辅助效果网格的参考坐标（相对 GUI 左上角）。
     * 两个 22px 按钮加 2px 间距共宽 46px：从 x=146 开始，中心正好为 x=169，
     * 与界面标题 {@code SECONDARY_EFFECT_LABEL} 的中心对齐。
     */
    private static final int WACKO$SECONDARY_X = 146;
    private static final int WACKO$COLUMN_SPACING = 24;
    /** 沿用主效果原版的三排纵坐标 y = 22 / 47 / 72，全部位于上方深色面板内。 */
    private static final int WACKO$TOP_Y = 22;
    private static final int WACKO$ROW_SPACING = 25;

    /**
     * 原版字段 {@code private final List<BeaconScreen$BeaconButton> beaconButtons}。
     * 元素接口是包私有类型，这里用擦除后的通配 {@code List} 接收，运行时逐项判断。
     */
    @Shadow
    private List<?> beaconButtons;

    @Inject(method = "init", at = @At("TAIL"))
    private void wacko$layoutEffectButtons(CallbackInfo ci) {
        ContainerScreenAccessor screen = (ContainerScreenAccessor) this;
        int leftPos = screen.wacko$getLeftPos();
        int topPos = screen.wacko$getTopPos();
        int primaryCount = 0;
        int secondaryCount = 0;

        for (Object raw : this.beaconButtons) {
            if (wacko$isVanillaUpgradeButton(raw)) {
                wacko$hide((AbstractWidget) raw);
                continue;
            }
            if (!(raw instanceof AbstractWidget button)
                    || !(raw instanceof BeaconPowerButtonAccessor powerButton)) {
                continue; // 原版确认、取消等其它按钮保持原样
            }

            if (powerButton.wacko$isPrimary()) {
                // 主效果按钮保持原版生成的坐标、图标、顺序与回调。
                primaryCount++;
            } else {
                // 普通辅助效果按钮：按生成顺序排成 2 列 × 3 行。
                int column = secondaryCount % 2;
                int row = secondaryCount / 2;
                button.setX(leftPos + WACKO$SECONDARY_X + column * WACKO$COLUMN_SPACING);
                button.setY(topPos + WACKO$TOP_Y + row * WACKO$ROW_SPACING);
                secondaryCount++;
            }
            // 任意信标等级都可选：active 由 BeaconScreenButtonMixin 持续保持为 true。
            button.visible = true;
            button.active = true;
        }

        WackoBeaconsClient.LOGGER.info(
            "wacko: beacon UI laid out {} primary and {} secondary effect buttons",
            primaryCount, secondaryCount);
    }

    /**
     * 原版每次 {@code updateButtons()}（打开界面后的每个 tick、每次点击效果按钮）
     * 都会让 {@code BeaconUpgradePowerButton} 根据主效果重新把 visible 置为 true。
     * 这里在其后再次隐藏，其它按钮（包括普通辅助按钮）的状态不受影响。
     */
    @Inject(method = "updateButtons", at = @At("TAIL"))
    private void wacko$hideVanillaUpgradeButton(CallbackInfo ci) {
        for (Object raw : this.beaconButtons) {
            if (wacko$isVanillaUpgradeButton(raw)) {
                wacko$hide((AbstractWidget) raw);
            }
        }
    }

    private static void wacko$hide(AbstractWidget button) {
        button.visible = false;
        button.active = false;
    }

    /**
     * 仅用于识别原版那个冗余的「II 级升级」按钮，不是反射访问字段：
     * 它在 26.3 中的二进制类名以 {@code $BeaconUpgradePowerButton} 结尾。
     */
    private static boolean wacko$isVanillaUpgradeButton(Object button) {
        return button.getClass().getName().endsWith("$BeaconUpgradePowerButton");
    }
}
