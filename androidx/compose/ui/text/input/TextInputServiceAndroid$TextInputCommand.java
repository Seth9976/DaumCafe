package androidx.compose.ui.text.input;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"androidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand", "", "Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "<init>", "(Ljava/lang/String;I)V", "StartInput", "StopInput", "ShowKeyboard", "HideKeyboard", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class TextInputServiceAndroid.TextInputCommand extends Enum {
    private static final TextInputServiceAndroid.TextInputCommand[] $VALUES;
    public static final enum TextInputServiceAndroid.TextInputCommand HideKeyboard;
    public static final enum TextInputServiceAndroid.TextInputCommand ShowKeyboard;
    public static final enum TextInputServiceAndroid.TextInputCommand StartInput;
    public static final enum TextInputServiceAndroid.TextInputCommand StopInput;

    private static final TextInputServiceAndroid.TextInputCommand[] $values() [...] // Inlined contents

    static {
        TextInputServiceAndroid.TextInputCommand.StartInput = new TextInputServiceAndroid.TextInputCommand("StartInput", 0);
        TextInputServiceAndroid.TextInputCommand.StopInput = new TextInputServiceAndroid.TextInputCommand("StopInput", 1);
        TextInputServiceAndroid.TextInputCommand.ShowKeyboard = new TextInputServiceAndroid.TextInputCommand("ShowKeyboard", 2);
        TextInputServiceAndroid.TextInputCommand.HideKeyboard = new TextInputServiceAndroid.TextInputCommand("HideKeyboard", 3);
        TextInputServiceAndroid.TextInputCommand.$VALUES = new TextInputServiceAndroid.TextInputCommand[]{TextInputServiceAndroid.TextInputCommand.StartInput, TextInputServiceAndroid.TextInputCommand.StopInput, TextInputServiceAndroid.TextInputCommand.ShowKeyboard, TextInputServiceAndroid.TextInputCommand.HideKeyboard};
    }

    private TextInputServiceAndroid.TextInputCommand(String s, int v) {
        super(s, v);
    }

    public static TextInputServiceAndroid.TextInputCommand valueOf(String s) {
        return (TextInputServiceAndroid.TextInputCommand)Enum.valueOf(TextInputServiceAndroid.TextInputCommand.class, s);
    }

    public static TextInputServiceAndroid.TextInputCommand[] values() {
        return (TextInputServiceAndroid.TextInputCommand[])TextInputServiceAndroid.TextInputCommand.$VALUES.clone();
    }
}

