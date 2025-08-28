package androidx.compose.material3.internal;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/internal/TextFieldType;", "", "(Ljava/lang/String;I)V", "Filled", "Outlined", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldType extends Enum {
    private static final TextFieldType[] $VALUES;
    public static final enum TextFieldType Filled;
    public static final enum TextFieldType Outlined;

    private static final TextFieldType[] $values() [...] // Inlined contents

    static {
        TextFieldType.Filled = new TextFieldType("Filled", 0);
        TextFieldType.Outlined = new TextFieldType("Outlined", 1);
        TextFieldType.$VALUES = new TextFieldType[]{TextFieldType.Filled, TextFieldType.Outlined};
    }

    private TextFieldType(String s, int v) {
        super(s, v);
    }

    public static TextFieldType valueOf(String s) {
        return (TextFieldType)Enum.valueOf(TextFieldType.class, s);
    }

    public static TextFieldType[] values() {
        return (TextFieldType[])TextFieldType.$VALUES.clone();
    }
}

