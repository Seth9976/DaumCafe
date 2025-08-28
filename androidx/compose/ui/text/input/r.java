package androidx.compose.ui.text.input;

import kotlin.jvm.internal.A;

public abstract class r {
    public static final void toCharArray(String s, char[] arr_c, int v, int v1, int v2) {
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        s.getChars(v1, v2, arr_c, v);
    }
}

