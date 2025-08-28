package androidx.compose.ui.draganddrop;

import android.content.ClipData;
import kotlin.jvm.internal.s;

public final class h {
    public static final int $stable = 8;
    public final ClipData a;
    public final Object b;
    public final int c;

    public h(ClipData clipData0, Object object0, int v) {
        super();
        this.a = clipData0;
        this.b = object0;
        this.c = v;
    }

    public h(ClipData clipData0, Object object0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            object0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(clipData0, object0, v);
    }

    public final ClipData getClipData() {
        return this.a;
    }

    public final int getFlags() {
        return this.c;
    }

    public final Object getLocalState() {
        return this.b;
    }
}

