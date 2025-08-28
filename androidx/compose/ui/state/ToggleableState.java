package androidx.compose.ui.state;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/state/ToggleableState;", "", "(Ljava/lang/String;I)V", "On", "Off", "Indeterminate", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ToggleableState extends Enum {
    private static final ToggleableState[] $VALUES;
    public static final enum ToggleableState Indeterminate;
    public static final enum ToggleableState Off;
    public static final enum ToggleableState On;

    private static final ToggleableState[] $values() [...] // Inlined contents

    static {
        ToggleableState.On = new ToggleableState("On", 0);
        ToggleableState.Off = new ToggleableState("Off", 1);
        ToggleableState.Indeterminate = new ToggleableState("Indeterminate", 2);
        ToggleableState.$VALUES = new ToggleableState[]{ToggleableState.On, ToggleableState.Off, ToggleableState.Indeterminate};
    }

    private ToggleableState(String s, int v) {
        super(s, v);
    }

    public static ToggleableState valueOf(String s) {
        return (ToggleableState)Enum.valueOf(ToggleableState.class, s);
    }

    public static ToggleableState[] values() {
        return (ToggleableState[])ToggleableState.$VALUES.clone();
    }
}

