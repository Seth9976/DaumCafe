package androidx.compose.foundation.text;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/Handle;", "", "(Ljava/lang/String;I)V", "Cursor", "SelectionStart", "SelectionEnd", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Handle extends Enum {
    private static final Handle[] $VALUES;
    public static final enum Handle Cursor;
    public static final enum Handle SelectionEnd;
    public static final enum Handle SelectionStart;

    private static final Handle[] $values() [...] // Inlined contents

    static {
        Handle.Cursor = new Handle("Cursor", 0);
        Handle.SelectionStart = new Handle("SelectionStart", 1);
        Handle.SelectionEnd = new Handle("SelectionEnd", 2);
        Handle.$VALUES = new Handle[]{Handle.Cursor, Handle.SelectionStart, Handle.SelectionEnd};
    }

    private Handle(String s, int v) {
        super(s, v);
    }

    public static Handle valueOf(String s) {
        return (Handle)Enum.valueOf(Handle.class, s);
    }

    public static Handle[] values() {
        return (Handle[])Handle.$VALUES.clone();
    }
}

