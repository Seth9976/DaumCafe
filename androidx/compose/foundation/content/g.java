package androidx.compose.foundation.content;

import androidx.compose.ui.platform.v0;
import androidx.compose.ui.platform.w0;
import kotlin.jvm.internal.s;

public final class g {
    public static final int $stable = 8;
    public final v0 a;
    public final w0 b;
    public final int c;
    public final c d;

    public g(v0 v00, w0 w00, int v, c c0, int v1, s s0) {
        if((v1 & 8) != 0) {
            c0 = null;
        }
        this(v00, w00, v, c0, null);
    }

    public g(v0 v00, w0 w00, int v, c c0, s s0) {
        super();
        this.a = v00;
        this.b = w00;
        this.c = v;
        this.d = c0;
    }

    public final v0 getClipEntry() {
        return this.a;
    }

    public final w0 getClipMetadata() {
        return this.b;
    }

    public final c getPlatformTransferableContent() {
        return this.d;
    }

    public final int getSource-kB6V9T0() {
        return this.c;
    }
}

