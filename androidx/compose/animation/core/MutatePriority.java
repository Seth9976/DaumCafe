package androidx.compose.animation.core;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/core/MutatePriority;", "", "(Ljava/lang/String;I)V", "Default", "UserInput", "PreventUserInput", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class MutatePriority extends Enum {
    private static final MutatePriority[] $VALUES;
    public static final enum MutatePriority Default;
    public static final enum MutatePriority PreventUserInput;
    public static final enum MutatePriority UserInput;

    private static final MutatePriority[] $values() [...] // Inlined contents

    static {
        MutatePriority.Default = new MutatePriority("Default", 0);
        MutatePriority.UserInput = new MutatePriority("UserInput", 1);
        MutatePriority.PreventUserInput = new MutatePriority("PreventUserInput", 2);
        MutatePriority.$VALUES = new MutatePriority[]{MutatePriority.Default, MutatePriority.UserInput, MutatePriority.PreventUserInput};
    }

    private MutatePriority(String s, int v) {
        super(s, v);
    }

    public static MutatePriority valueOf(String s) {
        return (MutatePriority)Enum.valueOf(MutatePriority.class, s);
    }

    public static MutatePriority[] values() {
        return (MutatePriority[])MutatePriority.$VALUES.clone();
    }
}

