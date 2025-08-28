package androidx.compose.ui.input.pointer.util;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy", "", "Landroidx/compose/ui/input/pointer/util/VelocityTracker1D$Strategy;", "<init>", "(Ljava/lang/String;I)V", "Lsq2", "Impulse", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class VelocityTracker1D.Strategy extends Enum {
    private static final VelocityTracker1D.Strategy[] $VALUES;
    public static final enum VelocityTracker1D.Strategy Impulse;
    public static final enum VelocityTracker1D.Strategy Lsq2;

    private static final VelocityTracker1D.Strategy[] $values() [...] // Inlined contents

    static {
        VelocityTracker1D.Strategy.Lsq2 = new VelocityTracker1D.Strategy("Lsq2", 0);
        VelocityTracker1D.Strategy.Impulse = new VelocityTracker1D.Strategy("Impulse", 1);
        VelocityTracker1D.Strategy.$VALUES = new VelocityTracker1D.Strategy[]{VelocityTracker1D.Strategy.Lsq2, VelocityTracker1D.Strategy.Impulse};
    }

    private VelocityTracker1D.Strategy(String s, int v) {
        super(s, v);
    }

    public static VelocityTracker1D.Strategy valueOf(String s) {
        return (VelocityTracker1D.Strategy)Enum.valueOf(VelocityTracker1D.Strategy.class, s);
    }

    public static VelocityTracker1D.Strategy[] values() {
        return (VelocityTracker1D.Strategy[])VelocityTracker1D.Strategy.$VALUES.clone();
    }
}

