package androidx.compose.animation;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/animation/EnterExitState;", "", "(Ljava/lang/String;I)V", "PreEnter", "Visible", "PostExit", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class EnterExitState extends Enum {
    private static final EnterExitState[] $VALUES;
    public static final enum EnterExitState PostExit;
    public static final enum EnterExitState PreEnter;
    public static final enum EnterExitState Visible;

    private static final EnterExitState[] $values() [...] // Inlined contents

    static {
        EnterExitState.PreEnter = new EnterExitState("PreEnter", 0);
        EnterExitState.Visible = new EnterExitState("Visible", 1);
        EnterExitState.PostExit = new EnterExitState("PostExit", 2);
        EnterExitState.$VALUES = new EnterExitState[]{EnterExitState.PreEnter, EnterExitState.Visible, EnterExitState.PostExit};
    }

    private EnterExitState(String s, int v) {
        super(s, v);
    }

    public static EnterExitState valueOf(String s) {
        return (EnterExitState)Enum.valueOf(EnterExitState.class, s);
    }

    public static EnterExitState[] values() {
        return (EnterExitState[])EnterExitState.$VALUES.clone();
    }
}

