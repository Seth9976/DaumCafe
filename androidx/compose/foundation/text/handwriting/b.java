package androidx.compose.foundation.text.handwriting;

import android.os.Build.VERSION;

public abstract class b {
    public static final boolean a;

    static {
        b.a = Build.VERSION.SDK_INT >= 34;
    }

    public static final boolean isStylusHandwritingSupported() {
        return b.a;
    }
}

