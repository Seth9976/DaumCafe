package androidx.compose.ui.graphics;

import O.r;
import android.graphics.Shader;
import kotlin.jvm.internal.A;

public abstract class r1 extends P {
    public Shader b;
    public long c;

    public r1() {
        super(null);
        this.c = r.Companion.getUnspecified-NH-jbRc();
    }

    @Override  // androidx.compose.ui.graphics.P
    public final void applyTo-Pq9zytI(long v, Q0 q00, float f) {
        Shader shader0 = this.b;
        if(shader0 == null || !r.equals-impl0(this.c, v)) {
            if(r.isEmpty-impl(v)) {
                shader0 = null;
                this.b = null;
                this.c = r.Companion.getUnspecified-NH-jbRc();
            }
            else {
                shader0 = this.createShader-uvyYCjk(v);
                this.b = shader0;
                this.c = v;
            }
        }
        long v1 = ((o)q00).getColor-0d7_KjU();
        a0 a00 = b0.Companion;
        if(!b0.equals-impl0(v1, a00.getBlack-0d7_KjU())) {
            ((o)q00).setColor-8_81llA(a00.getBlack-0d7_KjU());
        }
        if(!A.areEqual(((o)q00).getShader(), shader0)) {
            ((o)q00).setShader(shader0);
        }
        if(((o)q00).getAlpha() != f) {
            ((o)q00).setAlpha(f);
        }
    }

    public abstract Shader createShader-uvyYCjk(long arg1);
}

