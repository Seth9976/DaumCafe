package androidx.compose.material3;

import androidx.compose.ui.graphics.B;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.a1;
import androidx.compose.ui.graphics.z;
import kotlin.jvm.internal.s;

public final class x {
    public final U0 a;
    public final a1 b;
    public final U0 c;

    public x() {
        this(null, null, null, 7, null);
    }

    public x(U0 u00, a1 a10, U0 u01) {
        super();
        this.a = u00;
        this.b = a10;
        this.c = u01;
    }

    public x(U0 u00, a1 a10, U0 u01, int v, s s0) {
        if((v & 1) != 0) {
            u00 = B.Path();
        }
        if((v & 2) != 0) {
            a10 = z.PathMeasure();
        }
        if((v & 4) != 0) {
            u01 = B.Path();
        }
        this(u00, a10, u01);
    }

    public final U0 getCheckPath() {
        return this.a;
    }

    public final a1 getPathMeasure() {
        return this.b;
    }

    public final U0 getPathToDraw() {
        return this.c;
    }
}

