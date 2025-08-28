package androidx.compose.foundation.text.modifiers;

import kotlin.text.N;

public abstract class f {
    public static final String a;
    public static final String b;

    static {
        String s = N.repeat("H", 10);
        f.a = s;
        f.b = s + '\n' + s;
    }

    public static final String access$getEmptyTextReplacement$p() {
        return f.a;
    }

    public static final String access$getTwoLineTextReplacement$p() {
        return f.b;
    }
}

