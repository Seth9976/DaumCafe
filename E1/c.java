package e1;

import android.content.Context;
import f1.a;

public abstract class c {
    public static final a ColorProvider--OWjLjI(long v, long v1) {
        return new b(v, v1, null);
    }

    public static final boolean isNightMode(Context context0) {
        return (context0.getResources().getConfiguration().uiMode & 0x30) == 0x20;
    }
}

