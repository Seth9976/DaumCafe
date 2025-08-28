package androidx.compose.material3;

import androidx.compose.animation.core.f;
import androidx.compose.animation.e0;
import androidx.compose.animation.j0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.state.ToggleableState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;

public final class z {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;

    public z(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
        this.h = v7;
        this.i = v8;
        this.j = v9;
        this.k = v10;
        this.l = v11;
    }

    public final a2 borderColor$material3_release(boolean z, ToggleableState toggleableState0, o o0, int v) {
        a2 a20;
        long v1;
        if(z) {
            switch(y.$EnumSwitchMapping$0[toggleableState0.ordinal()]) {
                case 1: 
                case 2: {
                    v1 = this.h;
                    break;
                }
                case 3: {
                    v1 = this.i;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        else {
            switch(y.$EnumSwitchMapping$0[toggleableState0.ordinal()]) {
                case 1: {
                    v1 = this.j;
                    break;
                }
                case 2: {
                    v1 = this.l;
                    break;
                }
                case 3: {
                    v1 = this.k;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(z) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0x9922214F);
            a20 = e0.animateColorAsState-euL9pac(v1, f.tween$default((toggleableState0 == ToggleableState.Off ? 100 : 50), 0, null, 6, null), null, null, ((androidx.compose.runtime.s)o0), 0, 12);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return a20;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x9924E28F);
        a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final a2 boxColor$material3_release(boolean z, ToggleableState toggleableState0, o o0, int v) {
        a2 a20;
        long v1;
        if(z) {
            switch(y.$EnumSwitchMapping$0[toggleableState0.ordinal()]) {
                case 1: 
                case 2: {
                    v1 = this.c;
                    break;
                }
                case 3: {
                    v1 = this.d;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        else {
            switch(y.$EnumSwitchMapping$0[toggleableState0.ordinal()]) {
                case 1: {
                    v1 = this.e;
                    break;
                }
                case 2: {
                    v1 = this.g;
                    break;
                }
                case 3: {
                    v1 = this.f;
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(z) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0xE89F523E);
            a20 = e0.animateColorAsState-euL9pac(v1, f.tween$default((toggleableState0 == ToggleableState.Off ? 100 : 50), 0, null, 6, null), null, null, ((androidx.compose.runtime.s)o0), 0, 12);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return a20;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(-392031362);
        a20 = N1.rememberUpdatedState(b0.box-impl(v1), ((androidx.compose.runtime.s)o0), 0);
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return a20;
    }

    public final a2 checkmarkColor$material3_release(ToggleableState toggleableState0, o o0, int v) {
        long v1 = toggleableState0 == ToggleableState.Off ? this.b : this.a;
        return toggleableState0 == ToggleableState.Off ? e0.animateColorAsState-euL9pac(v1, f.tween$default(100, 0, null, 6, null), null, null, o0, 0, 12) : e0.animateColorAsState-euL9pac(v1, f.tween$default(50, 0, null, 6, null), null, null, o0, 0, 12);
    }

    public final z copy-2qZNXz8(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11) {
        long v12 = v == 16L ? this.a : v;
        long v13 = v1 == 16L ? this.b : v1;
        long v14 = v2 == 16L ? this.c : v2;
        long v15 = v3 == 16L ? this.d : v3;
        long v16 = v4 == 16L ? this.e : v4;
        long v17 = v5 == 16L ? this.f : v5;
        long v18 = v6 == 16L ? this.g : v6;
        long v19 = v7 == 16L ? this.h : v7;
        long v20 = v8 == 16L ? this.i : v8;
        long v21 = v9 == 16L ? this.j : v9;
        long v22 = v10 == 16L ? this.k : v10;
        return v11 == 16L ? new z(v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, this.l, null) : new z(v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v11, null);
    }

    public static z copy-2qZNXz8$default(z z0, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, int v12, Object object0) {
        long v13 = (v12 & 1) == 0 ? v : z0.a;
        long v14 = (v12 & 2) == 0 ? v1 : z0.b;
        long v15 = (v12 & 4) == 0 ? v2 : z0.c;
        long v16 = (v12 & 8) == 0 ? v3 : z0.d;
        long v17 = (v12 & 16) == 0 ? v4 : z0.e;
        long v18 = (v12 & 0x20) == 0 ? v5 : z0.f;
        long v19 = (v12 & 0x40) == 0 ? v6 : z0.g;
        long v20 = (v12 & 0x80) == 0 ? v7 : z0.h;
        long v21 = (v12 & 0x100) == 0 ? v8 : z0.i;
        long v22 = (v12 & 0x200) == 0 ? v9 : z0.j;
        long v23 = (v12 & 0x400) == 0 ? v10 : z0.k;
        return (v12 & 0x800) == 0 ? z0.copy-2qZNXz8(v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v11) : z0.copy-2qZNXz8(v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, z0.l);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof z) || !b0.equals-impl0(this.a, ((z)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((z)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((z)object0).c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((z)object0).d)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, ((z)object0).e)) {
            return false;
        }
        if(!b0.equals-impl0(this.f, ((z)object0).f)) {
            return false;
        }
        if(!b0.equals-impl0(this.g, ((z)object0).g)) {
            return false;
        }
        if(!b0.equals-impl0(this.h, ((z)object0).h)) {
            return false;
        }
        if(!b0.equals-impl0(this.i, ((z)object0).i)) {
            return false;
        }
        if(!b0.equals-impl0(this.j, ((z)object0).j)) {
            return false;
        }
        return b0.equals-impl0(this.k, ((z)object0).k) ? b0.equals-impl0(this.l, ((z)object0).l) : false;
    }

    public final long getCheckedBorderColor-0d7_KjU() {
        return this.h;
    }

    public final long getCheckedBoxColor-0d7_KjU() {
        return this.c;
    }

    public final long getCheckedCheckmarkColor-0d7_KjU() {
        return this.a;
    }

    public final long getDisabledBorderColor-0d7_KjU() {
        return this.j;
    }

    public final long getDisabledCheckedBoxColor-0d7_KjU() {
        return this.e;
    }

    public final long getDisabledIndeterminateBorderColor-0d7_KjU() {
        return this.l;
    }

    public final long getDisabledIndeterminateBoxColor-0d7_KjU() {
        return this.g;
    }

    public final long getDisabledUncheckedBorderColor-0d7_KjU() {
        return this.k;
    }

    public final long getDisabledUncheckedBoxColor-0d7_KjU() {
        return this.f;
    }

    public final long getUncheckedBorderColor-0d7_KjU() {
        return this.i;
    }

    public final long getUncheckedBoxColor-0d7_KjU() {
        return this.d;
    }

    public final long getUncheckedCheckmarkColor-0d7_KjU() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.l) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k);
    }
}

