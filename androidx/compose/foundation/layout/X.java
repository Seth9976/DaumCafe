package androidx.compose.foundation.layout;

import U7.p;
import androidx.compose.animation.j0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import g0.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class x implements t {
    public static final int $stable;
    public final float a;
    public final boolean b;
    public final p c;
    public final float d;

    public x(float f, boolean z, p p0, s s0) {
        super();
        this.a = f;
        this.b = z;
        this.c = p0;
        this.d = f;
    }

    @Override  // androidx.compose.foundation.layout.t
    public void arrange(e e0, int v, int[] arr_v, LayoutDirection layoutDirection0, int[] arr_v1) {
        int v5;
        int v4;
        if(arr_v.length == 0) {
            return;
        }
        int v1 = e0.roundToPx-0680j_4(this.a);
        if(!this.b || layoutDirection0 != LayoutDirection.Rtl) {
            int v3 = 0;
            v4 = 0;
            v5 = 0;
            int v6 = 0;
            while(v3 < arr_v.length) {
                int v7 = arr_v[v3];
                int v8 = Math.min(v4, v - v7);
                arr_v1[v6] = v8;
                int v9 = Math.min(v1, v - v8 - v7);
                int v10 = arr_v1[v6] + v7 + v9;
                ++v3;
                ++v6;
                v5 = v9;
                v4 = v10;
            }
        }
        else {
            int v11 = arr_v.length - 1;
            v4 = 0;
            v5 = 0;
            while(-1 < v11) {
                int v12 = arr_v[v11];
                int v13 = Math.min(v4, v - v12);
                arr_v1[v11] = v13;
                int v14 = Math.min(v1, v - v13 - v12);
                int v15 = arr_v1[v11] + v12 + v14;
                --v11;
                v5 = v14;
                v4 = v15;
            }
        }
        int v16 = v4 - v5;
        p p0 = this.c;
        if(p0 != null && v16 < v) {
            int v17 = ((Number)p0.invoke(((int)(v - v16)), layoutDirection0)).intValue();
            for(int v2 = 0; v2 < arr_v1.length; ++v2) {
                arr_v1[v2] += v17;
            }
        }
    }

    @Override  // androidx.compose.foundation.layout.t
    public void arrange(e e0, int v, int[] arr_v, int[] arr_v1) {
        this.arrange(e0, v, arr_v, LayoutDirection.Ltr, arr_v1);
    }

    public final float component1-D9Ej5fM() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final p component3() {
        return this.c;
    }

    public final x copy-8Feqmps(float f, boolean z, p p0) {
        return new x(f, z, p0, null);
    }

    public static x copy-8Feqmps$default(x x0, float f, boolean z, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            f = x0.a;
        }
        if((v & 2) != 0) {
            z = x0.b;
        }
        if((v & 4) != 0) {
            p0 = x0.c;
        }
        return x0.copy-8Feqmps(f, z, p0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(!j.equals-impl0(this.a, ((x)object0).a)) {
            return false;
        }
        return this.b == ((x)object0).b ? A.areEqual(this.c, ((x)object0).c) : false;
    }

    public final p getAlignment() {
        return this.c;
    }

    public final boolean getRtlMirror() {
        return this.b;
    }

    public final float getSpace-D9Ej5fM() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.layout.t
    public float getSpacing-D9Ej5fM() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j.hashCode-impl(this.a) * 0x1F, 0x1F, this.b);
        return this.c == null ? v : v + this.c.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append((this.b ? "" : "Absolute"));
        stringBuilder0.append("Arrangement#spacedAligned(");
        j0.w(this.a, ", ", stringBuilder0);
        stringBuilder0.append(this.c);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

