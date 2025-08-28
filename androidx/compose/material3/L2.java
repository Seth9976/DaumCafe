package androidx.compose.material3;

import Z7.A;
import Z7.h;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.Arrays;
import kotlin.jvm.internal.s;

public final class l2 {
    public static final int $stable;
    public final D0 a;
    public final D0 b;

    public l2() {
        this(null, null, 3, null);
    }

    public l2(h h0, float[] arr_f) {
        super();
        this.a = S1.mutableStateOf$default(h0, null, 2, null);
        this.b = S1.mutableStateOf$default(arr_f, null, 2, null);
    }

    public l2(h h0, float[] arr_f, int v, s s0) {
        if((v & 1) != 0) {
            h0 = A.rangeTo(0.0f, 1.0f);
        }
        if((v & 2) != 0) {
            arr_f = new float[0];
        }
        this(h0, arr_f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l2)) {
            return false;
        }
        return kotlin.jvm.internal.A.areEqual(this.getActiveRange(), ((l2)object0).getActiveRange()) ? Arrays.equals(this.getTickFractions(), ((l2)object0).getTickFractions()) : false;
    }

    public final h getActiveRange() {
        return (h)this.a.getValue();
    }

    public final float[] getTickFractions() {
        return (float[])this.b.getValue();
    }

    @Override
    public int hashCode() {
        int v = this.getActiveRange().hashCode();
        return Arrays.hashCode(this.getTickFractions()) + v * 0x1F;
    }

    public final void setActiveRange$material3_release(h h0) {
        this.a.setValue(h0);
    }

    public final void setTickFractions$material3_release(float[] arr_f) {
        this.b.setValue(arr_f);
    }
}

