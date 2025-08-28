package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventPass;", "", "(Ljava/lang/String;I)V", "Initial", "Main", "Final", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PointerEventPass extends Enum {
    private static final PointerEventPass[] $VALUES;
    public static final enum PointerEventPass Final;
    public static final enum PointerEventPass Initial;
    public static final enum PointerEventPass Main;

    private static final PointerEventPass[] $values() [...] // Inlined contents

    static {
        PointerEventPass.Initial = new PointerEventPass("Initial", 0);
        PointerEventPass.Main = new PointerEventPass("Main", 1);
        PointerEventPass.Final = new PointerEventPass("Final", 2);
        PointerEventPass.$VALUES = new PointerEventPass[]{PointerEventPass.Initial, PointerEventPass.Main, PointerEventPass.Final};
    }

    private PointerEventPass(String s, int v) {
        super(s, v);
    }

    public static PointerEventPass valueOf(String s) {
        return (PointerEventPass)Enum.valueOf(PointerEventPass.class, s);
    }

    public static PointerEventPass[] values() {
        return (PointerEventPass[])PointerEventPass.$VALUES.clone();
    }
}

