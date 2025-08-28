package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType", "", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "<init>", "(Ljava/lang/String;I)V", "None", "Touch", "Mouse", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldSelectionState.InputType extends Enum {
    private static final TextFieldSelectionState.InputType[] $VALUES;
    public static final enum TextFieldSelectionState.InputType Mouse;
    public static final enum TextFieldSelectionState.InputType None;
    public static final enum TextFieldSelectionState.InputType Touch;

    private static final TextFieldSelectionState.InputType[] $values() [...] // Inlined contents

    static {
        TextFieldSelectionState.InputType.None = new TextFieldSelectionState.InputType("None", 0);
        TextFieldSelectionState.InputType.Touch = new TextFieldSelectionState.InputType("Touch", 1);
        TextFieldSelectionState.InputType.Mouse = new TextFieldSelectionState.InputType("Mouse", 2);
        TextFieldSelectionState.InputType.$VALUES = new TextFieldSelectionState.InputType[]{TextFieldSelectionState.InputType.None, TextFieldSelectionState.InputType.Touch, TextFieldSelectionState.InputType.Mouse};
    }

    private TextFieldSelectionState.InputType(String s, int v) {
        super(s, v);
    }

    public static TextFieldSelectionState.InputType valueOf(String s) {
        return (TextFieldSelectionState.InputType)Enum.valueOf(TextFieldSelectionState.InputType.class, s);
    }

    public static TextFieldSelectionState.InputType[] values() {
        return (TextFieldSelectionState.InputType[])TextFieldSelectionState.InputType.$VALUES.clone();
    }
}

