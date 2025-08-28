package androidx.compose.foundation.text;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/HandleState;", "", "(Ljava/lang/String;I)V", "None", "Selection", "Cursor", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class HandleState extends Enum {
    private static final HandleState[] $VALUES;
    public static final enum HandleState Cursor;
    public static final enum HandleState None;
    public static final enum HandleState Selection;

    private static final HandleState[] $values() [...] // Inlined contents

    static {
        HandleState.None = new HandleState("None", 0);
        HandleState.Selection = new HandleState("Selection", 1);
        HandleState.Cursor = new HandleState("Cursor", 2);
        HandleState.$VALUES = new HandleState[]{HandleState.None, HandleState.Selection, HandleState.Cursor};
    }

    private HandleState(String s, int v) {
        super(s, v);
    }

    public static HandleState valueOf(String s) {
        return (HandleState)Enum.valueOf(HandleState.class, s);
    }

    public static HandleState[] values() {
        return (HandleState[])HandleState.$VALUES.clone();
    }
}

