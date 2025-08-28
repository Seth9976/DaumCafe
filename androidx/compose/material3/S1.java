package androidx.compose.material3;

import U7.a;
import U7.p;
import W7.d;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class s1 implements n0 {
    public final a a;
    public final p b;
    public final boolean c;

    public s1(a a0, p p0, boolean z) {
        super();
        this.a = a0;
        this.b = p0;
        this.c = z;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.maxIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.maxIntrinsicWidth(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public final o0 measure-3p2s80s(q0 q00, List list0, long v) {
        Object object2;
        Object object0;
        float f = ((Number)this.a.invoke()).floatValue();
        long v1 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        int v2 = list0.size();
        int v3 = 0;
        while(v3 < v2) {
            m0 m00 = (m0)list0.get(v3);
            if(A.areEqual(P.getLayoutId(m00), "icon")) {
                N0 n00 = m00.measure-BRTryo0(v1);
                int v4 = q00.roundToPx-0680j_4(NavigationBarKt.d * 2.0f) + n00.getWidth();
                int v5 = d.roundToInt(((float)v4) * f);
                int v6 = q00.roundToPx-0680j_4(NavigationBarKt.getIndicatorVerticalPadding() * 2.0f) + n00.getHeight();
                int v7 = list0.size();
                int v8 = 0;
                while(v8 < v7) {
                    m0 m01 = (m0)list0.get(v8);
                    if(A.areEqual(P.getLayoutId(m01), "indicatorRipple")) {
                        N0 n01 = m01.measure-BRTryo0(c.Companion.fixed-JhjzzOo(v4, v6));
                        int v9 = list0.size();
                        for(int v10 = 0; true; ++v10) {
                            object0 = null;
                            if(v10 >= v9) {
                                break;
                            }
                            Object object1 = list0.get(v10);
                            if(A.areEqual(P.getLayoutId(((m0)object1)), "indicator")) {
                                object0 = object1;
                                break;
                            }
                        }
                        N0 n02 = ((m0)object0) == null ? null : ((m0)object0).measure-BRTryo0(c.Companion.fixed-JhjzzOo(v5, v6));
                        p p0 = this.b;
                        if(p0 == null) {
                            object2 = null;
                        }
                        else {
                            int v11 = list0.size();
                            int v12 = 0;
                            while(v12 < v11) {
                                m0 m02 = (m0)list0.get(v12);
                                if(A.areEqual(P.getLayoutId(m02), "label")) {
                                    object2 = m02.measure-BRTryo0(v1);
                                    goto label_42;
                                }
                                ++v12;
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    label_42:
                        if(p0 == null) {
                            return NavigationBarKt.access$placeIcon-X9ElhV4(q00, n00, n01, n02, v);
                        }
                        A.checkNotNull(object2);
                        return NavigationBarKt.access$placeLabelAndIcon-zUg2_y0(q00, ((N0)object2), n00, n01, n02, v, this.c, f);
                    }
                    ++v8;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            ++v3;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        return n0.super.minIntrinsicHeight(k0, list0, v);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        return n0.super.minIntrinsicWidth(k0, list0, v);
    }
}

