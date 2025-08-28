package androidx.compose.animation.core;

import androidx.collection.P;
import androidx.collection.Q;
import androidx.collection.t;
import androidx.collection.v;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class U0 implements N0 {
    public static final int $stable = 8;
    public final t a;
    public final v b;
    public final int c;
    public final int d;
    public final D e;
    public final int f;
    public int[] g;
    public float[] h;
    public m i;
    public m j;
    public m k;
    public m l;
    public float[] m;
    public float[] n;
    public u o;

    public U0(t t0, v v0, int v1, int v2, D d0, int v3, s s0) {
        super();
        this.a = t0;
        this.b = v0;
        this.c = v1;
        this.d = v2;
        this.e = d0;
        this.f = v3;
    }

    public U0(Map map0, int v, int v1) {
        P p0 = new P(map0.size() + 2);
        for(Object object0: map0.entrySet()) {
            p0.add(((Number)((Map.Entry)object0).getKey()).intValue());
        }
        if(!map0.containsKey(0)) {
            p0.add(0, 0);
        }
        if(!map0.containsKey(v)) {
            p0.add(v);
        }
        p0.sort();
        Q q0 = new Q(0, 1, null);
        for(Object object1: map0.entrySet()) {
            int v2 = ((Number)((Map.Entry)object1).getKey()).intValue();
            Pair pair0 = (Pair)((Map.Entry)object1).getValue();
            q0.set(v2, new T0(((m)pair0.getFirst()), ((D)pair0.getSecond()), q.Companion.getArcLinear--9T-Mq4(), null));
        }
        this(p0, q0, v, v1, G.getLinearEasing(), q.Companion.getArcLinear--9T-Mq4(), null);
    }

    public U0(Map map0, int v, int v1, int v2, s s0) {
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        this(map0, v, v1);
    }

    public final float a(int v, int v1, boolean z) {
        D d0;
        t t0 = this.a;
        if(v >= t0._size - 1) {
            return ((float)v1) / 1000.0f;
        }
        int v2 = t0.get(v);
        int v3 = t0.get(v + 1);
        if(v1 == v2) {
            return ((float)v2) / 1000.0f;
        }
        T0 t00 = (T0)this.b.get(v2);
        if(t00 == null) {
            d0 = this.e;
        }
        else {
            d0 = t00.getEasing();
            if(d0 == null) {
                d0 = this.e;
            }
        }
        float f = (float)(v3 - v2);
        float f1 = d0.transform(((float)(v1 - v2)) / f);
        return z ? f1 : (f * f1 + ((float)v2)) / 1000.0f;
    }

    public final void b(m m0, m m1, m m2) {
        float[] arr_f2;
        float[] arr_f3;
        boolean z = this.o != null;
        v v0 = this.b;
        t t0 = this.a;
        if(this.i == null) {
            this.i = n.newInstance(m0);
            this.j = n.newInstance(m2);
            int v1 = t0.getSize();
            float[] arr_f = new float[v1];
            for(int v2 = 0; v2 < v1; ++v2) {
                arr_f[v2] = ((float)t0.get(v2)) / 1000.0f;
            }
            this.h = arr_f;
            int v3 = t0.getSize();
            int[] arr_v = new int[v3];
            for(int v4 = 0; v4 < v3; ++v4) {
                T0 t00 = (T0)v0.get(t0.get(v4));
                int v5 = t00 == null ? this.f : t00.getArcMode--9T-Mq4();
                if(!q.equals-impl0(v5, q.Companion.getArcLinear--9T-Mq4())) {
                    z = true;
                }
                arr_v[v4] = v5;
            }
            this.g = arr_v;
        }
        float[] arr_f1 = null;
        if(!z) {
            return;
        }
        if(this.o == null) {
        label_40:
            this.k = m0;
            this.l = m1;
            int v6 = m0.getSize$animation_core_release();
            int v7 = m0.getSize$animation_core_release() + v6 % 2;
            this.m = new float[v7];
            this.n = new float[v7];
            int v8 = t0.getSize();
            float[][] arr2_f = new float[v8][];
            int v9 = 0;
            while(v9 < v8) {
                int v10 = t0.get(v9);
                if(v10 == 0) {
                    if(v0.contains(0)) {
                        arr_f3 = new float[v7];
                        Object object0 = v0.get(0);
                        A.checkNotNull(object0);
                        m m5 = ((T0)object0).getVectorValue();
                        for(int v12 = 0; v12 < v7; ++v12) {
                            arr_f3[v12] = m5.get$animation_core_release(v12);
                        }
                        goto label_98;
                    }
                    else {
                        arr_f2 = new float[v7];
                        for(int v11 = 0; v11 < v7; ++v11) {
                            arr_f2[v11] = m0.get$animation_core_release(v11);
                        }
                        goto label_99;
                    }
                    goto label_70;
                }
                else {
                label_70:
                    if(v10 == this.getDurationMillis()) {
                        if(v0.contains(v10)) {
                            arr_f3 = new float[v7];
                            Object object1 = v0.get(v10);
                            A.checkNotNull(object1);
                            m m6 = ((T0)object1).getVectorValue();
                            for(int v14 = 0; v14 < v7; ++v14) {
                                arr_f3[v14] = m6.get$animation_core_release(v14);
                            }
                            goto label_98;
                        }
                        else {
                            arr_f2 = new float[v7];
                            for(int v13 = 0; v13 < v7; ++v13) {
                                arr_f2[v13] = m1.get$animation_core_release(v13);
                            }
                            goto label_99;
                        }
                        goto label_89;
                    }
                    else {
                    label_89:
                        arr_f3 = new float[v7];
                        Object object2 = v0.get(v10);
                        A.checkNotNull(object2);
                        m m7 = ((T0)object2).getVectorValue();
                        for(int v15 = 0; v15 < v7; ++v15) {
                            arr_f3[v15] = m7.get$animation_core_release(v15);
                        }
                    }
                }
            label_98:
                arr_f2 = arr_f3;
            label_99:
                arr2_f[v9] = arr_f2;
                ++v9;
            }
            int[] arr_v1 = this.g;
            if(arr_v1 == null) {
                A.throwUninitializedPropertyAccessException("modes");
                arr_v1 = null;
            }
            float[] arr_f4 = this.h;
            if(arr_f4 == null) {
                A.throwUninitializedPropertyAccessException("times");
            }
            else {
                arr_f1 = arr_f4;
            }
            this.o = new u(arr_v1, arr_f1, arr2_f);
        }
        else {
            m m3 = this.k;
            if(m3 == null) {
                A.throwUninitializedPropertyAccessException("lastInitialValue");
                m3 = null;
            }
            if(A.areEqual(m3, m0)) {
                m m4 = this.l;
                if(m4 == null) {
                    A.throwUninitializedPropertyAccessException("lastTargetValue");
                    m4 = null;
                }
                if(!A.areEqual(m4, m1)) {
                    goto label_40;
                }
            }
            else {
                goto label_40;
            }
        }
    }

    @Override  // androidx.compose.animation.core.N0
    public int getDelayMillis() {
        return this.d;
    }

    @Override  // androidx.compose.animation.core.N0
    public int getDurationMillis() {
        return this.c;
    }

    @Override  // androidx.compose.animation.core.N0
    public long getDurationNanos(m m0, m m1, m m2) {
        return N0.super.getDurationNanos(m0, m1, m2);
    }

    @Override  // androidx.compose.animation.core.N0
    public m getEndVelocity(m m0, m m1, m m2) {
        return super.getEndVelocity(m0, m1, m2);
    }

    @Override  // androidx.compose.animation.core.N0
    public m getValueFromNanos(long v, m m0, m m1, m m2) {
        int v1 = (int)L0.clampPlayTime(this, v / 1000000L);
        v v2 = this.b;
        if(v2.contains(v1)) {
            Object object0 = v2.get(v1);
            A.checkNotNull(object0);
            return ((T0)object0).getVectorValue();
        }
        if(v1 >= this.getDurationMillis()) {
            return m1;
        }
        if(v1 <= 0) {
            return m0;
        }
        this.b(m0, m1, m2);
        int v3 = 0;
        if(this.o != null) {
            int v4 = androidx.compose.animation.core.Q.binarySearch$default(this.a, v1, 0, 0, 6, null);
            if(v4 < -1) {
                v4 = -(v4 + 2);
            }
            float f = this.a(v4, v1, false);
            u u0 = this.o;
            if(u0 == null) {
                A.throwUninitializedPropertyAccessException("arcSpline");
                u0 = null;
            }
            float[] arr_f = this.m;
            if(arr_f == null) {
                A.throwUninitializedPropertyAccessException("posArray");
                arr_f = null;
            }
            u0.getPos(f, arr_f);
            float[] arr_f1 = this.m;
            if(arr_f1 == null) {
                A.throwUninitializedPropertyAccessException("posArray");
                arr_f1 = null;
            }
            while(v3 < arr_f1.length) {
                m m3 = this.i;
                if(m3 == null) {
                    A.throwUninitializedPropertyAccessException("valueVector");
                    m3 = null;
                }
                float[] arr_f2 = this.m;
                if(arr_f2 == null) {
                    A.throwUninitializedPropertyAccessException("posArray");
                    arr_f2 = null;
                }
                m3.set$animation_core_release(v3, arr_f2[v3]);
                ++v3;
            }
            m m4 = this.i;
            if(m4 == null) {
                A.throwUninitializedPropertyAccessException("valueVector");
                return null;
            }
            return m4;
        }
        int v5 = androidx.compose.animation.core.Q.binarySearch$default(this.a, v1, 0, 0, 6, null);
        if(v5 < -1) {
            v5 = -(v5 + 2);
        }
        float f1 = this.a(v5, v1, true);
        t t0 = this.a;
        int v6 = t0.get(v5);
        if(v2.contains(v6)) {
            Object object1 = v2.get(v6);
            A.checkNotNull(object1);
            m0 = ((T0)object1).getVectorValue();
        }
        int v7 = t0.get(v5 + 1);
        if(v2.contains(v7)) {
            Object object2 = v2.get(v7);
            A.checkNotNull(object2);
            m1 = ((T0)object2).getVectorValue();
        }
        m m5 = this.i;
        if(m5 == null) {
            A.throwUninitializedPropertyAccessException("valueVector");
            m5 = null;
        }
        int v8 = m5.getSize$animation_core_release();
        while(v3 < v8) {
            m m6 = this.i;
            if(m6 == null) {
                A.throwUninitializedPropertyAccessException("valueVector");
                m6 = null;
            }
            m6.set$animation_core_release(v3, H0.lerp(m0.get$animation_core_release(v3), m1.get$animation_core_release(v3), f1));
            ++v3;
        }
        m m7 = this.i;
        if(m7 == null) {
            A.throwUninitializedPropertyAccessException("valueVector");
            return null;
        }
        return m7;
    }

    @Override  // androidx.compose.animation.core.N0
    public m getVelocityFromNanos(long v, m m0, m m1, m m2) {
        long v1 = L0.clampPlayTime(this, v / 1000000L);
        if(v1 < 0L) {
            return m2;
        }
        this.b(m0, m1, m2);
        int v2 = 0;
        if(this.o != null) {
            int v3 = androidx.compose.animation.core.Q.binarySearch$default(this.a, ((int)v1), 0, 0, 6, null);
            if(v3 < -1) {
                v3 = -(v3 + 2);
            }
            float f = this.a(v3, ((int)v1), false);
            u u0 = this.o;
            if(u0 == null) {
                A.throwUninitializedPropertyAccessException("arcSpline");
                u0 = null;
            }
            float[] arr_f = this.n;
            if(arr_f == null) {
                A.throwUninitializedPropertyAccessException("slopeArray");
                arr_f = null;
            }
            u0.getSlope(f, arr_f);
            float[] arr_f1 = this.n;
            if(arr_f1 == null) {
                A.throwUninitializedPropertyAccessException("slopeArray");
                arr_f1 = null;
            }
            while(v2 < arr_f1.length) {
                m m3 = this.j;
                if(m3 == null) {
                    A.throwUninitializedPropertyAccessException("velocityVector");
                    m3 = null;
                }
                float[] arr_f2 = this.n;
                if(arr_f2 == null) {
                    A.throwUninitializedPropertyAccessException("slopeArray");
                    arr_f2 = null;
                }
                m3.set$animation_core_release(v2, arr_f2[v2]);
                ++v2;
            }
            m m4 = this.j;
            if(m4 == null) {
                A.throwUninitializedPropertyAccessException("velocityVector");
                return null;
            }
            return m4;
        }
        m m5 = L0.getValueFromMillis(this, v1 - 1L, m0, m1, m2);
        m m6 = L0.getValueFromMillis(this, v1, m0, m1, m2);
        int v4 = m5.getSize$animation_core_release();
        while(v2 < v4) {
            m m7 = this.j;
            if(m7 == null) {
                A.throwUninitializedPropertyAccessException("velocityVector");
                m7 = null;
            }
            m7.set$animation_core_release(v2, (m5.get$animation_core_release(v2) - m6.get$animation_core_release(v2)) * 1000.0f);
            ++v2;
        }
        m m8 = this.j;
        if(m8 == null) {
            A.throwUninitializedPropertyAccessException("velocityVector");
            return null;
        }
        return m8;
    }

    @Override  // androidx.compose.animation.core.N0
    public boolean isInfinite() {
        return super.isInfinite();
    }
}

