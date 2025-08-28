package androidx.compose.material3.internal;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/internal/InputPhase;", "", "(Ljava/lang/String;I)V", "Focused", "UnfocusedEmpty", "UnfocusedNotEmpty", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class InputPhase extends Enum {
    private static final InputPhase[] $VALUES;
    public static final enum InputPhase Focused;
    public static final enum InputPhase UnfocusedEmpty;
    public static final enum InputPhase UnfocusedNotEmpty;

    private static final InputPhase[] $values() [...] // Inlined contents

    static {
        InputPhase.Focused = new InputPhase("Focused", 0);
        InputPhase.UnfocusedEmpty = new InputPhase("UnfocusedEmpty", 1);
        InputPhase.UnfocusedNotEmpty = new InputPhase("UnfocusedNotEmpty", 2);
        InputPhase.$VALUES = new InputPhase[]{InputPhase.Focused, InputPhase.UnfocusedEmpty, InputPhase.UnfocusedNotEmpty};
    }

    private InputPhase(String s, int v) {
        super(s, v);
    }

    public static InputPhase valueOf(String s) {
        return (InputPhase)Enum.valueOf(InputPhase.class, s);
    }

    public static InputPhase[] values() {
        return (InputPhase[])InputPhase.$VALUES.clone();
    }
}

