package androidx.compose.ui.text.input;

public abstract class c0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[TextInputServiceAndroid.TextInputCommand.values().length];
        try {
            arr_v[TextInputServiceAndroid.TextInputCommand.StartInput.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TextInputServiceAndroid.TextInputCommand.StopInput.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TextInputServiceAndroid.TextInputCommand.ShowKeyboard.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[TextInputServiceAndroid.TextInputCommand.HideKeyboard.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c0.$EnumSwitchMapping$0 = arr_v;
    }
}

