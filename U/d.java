package U;

import Z7.B;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.G;
import kotlin.jvm.internal.s;

public final class d {
    public static final int $stable = 8;
    public final boolean a;
    public final VelocityTracker1D.Strategy b;
    public final int c;
    public final a[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public d() {
        this(false, null, 3, null);
    }

    public d(boolean z) {
        this(z, VelocityTracker1D.Strategy.Impulse);
    }

    public d(boolean z, VelocityTracker1D.Strategy velocityTracker1D$Strategy0) {
        super();
        this.a = z;
        this.b = velocityTracker1D$Strategy0;
        if(z && velocityTracker1D$Strategy0.equals(VelocityTracker1D.Strategy.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int v = c.$EnumSwitchMapping$0[velocityTracker1D$Strategy0.ordinal()];
        int v1 = 2;
        if(v != 1) {
            if(v != 2) {
                throw new NoWhenBranchMatchedException();
            }
            v1 = 3;
        }
        this.c = v1;
        this.d = new a[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public d(boolean z, VelocityTracker1D.Strategy velocityTracker1D$Strategy0, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            velocityTracker1D$Strategy0 = VelocityTracker1D.Strategy.Lsq2;
        }
        this(z, velocityTracker1D$Strategy0);
    }

    public final void addDataPoint(long v, float f) {
        int v1 = (this.e + 1) % 20;
        this.e = v1;
        f.access$set(this.d, v1, v, f);
    }

    public final float calculateVelocity() {
        float[] arr_f1;
        float[] arr_f;
        boolean z;
        int v = this.e;
        a[] arr_a = this.d;
        a a0 = arr_a[v];
        float f = 0.0f;
        if(a0 == null) {
            return 0.0f;
        }
        int v1 = 0;
        for(a a1 = a0; true; a1 = a3) {
            a a2 = arr_a[v];
            z = this.a;
            VelocityTracker1D.Strategy velocityTracker1D$Strategy0 = this.b;
            arr_f = this.f;
            arr_f1 = this.g;
            if(a2 == null) {
                break;
            }
            float f1 = (float)(a0.getTime() - a2.getTime());
            a a3 = velocityTracker1D$Strategy0 == VelocityTracker1D.Strategy.Lsq2 || z ? a2 : a0;
            if(f1 > 100.0f || ((float)Math.abs(a2.getTime() - a1.getTime())) > 40.0f) {
                break;
            }
            arr_f[v1] = a2.getDataPoint();
            arr_f1[v1] = -f1;
            if(v == 0) {
                v = 20;
            }
            --v;
            ++v1;
            if(v1 >= 20) {
                break;
            }
        }
        if(v1 >= this.c) {
            switch(c.$EnumSwitchMapping$0[velocityTracker1D$Strategy0.ordinal()]) {
                case 1: {
                    f = f.access$calculateImpulseVelocity(arr_f, arr_f1, v1, z);
                    return f * 1000.0f;
                }
                case 2: {
                    try {
                        return f.polyFitLeastSquares(arr_f1, arr_f, v1, 2, this.h)[1] * 1000.0f;
                    }
                    catch(IllegalArgumentException unused_ex) {
                        return f * 1000.0f;
                    }
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return 0.0f;
    }

    public final float calculateVelocity(float f) {
        if(f <= 0.0f) {
            W.a.throwIllegalStateException(("maximumVelocity should be a positive value. You specified=" + f));
        }
        float f1 = this.calculateVelocity();
        if(f1 != 0.0f && !Float.isNaN(f1)) {
            return f1 > 0.0f ? B.coerceAtMost(f1, f) : B.coerceAtLeast(f1, -f);
        }
        return 0.0f;
    }

    public final boolean isDataDifferential() {
        return this.a;
    }

    public final void resetTracking() {
        G.fill$default(this.d, null, 0, 0, 6, null);
        this.e = 0;
    }
}

