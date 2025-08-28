package androidx.compose.material3;

import U7.a;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.P;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import g0.c;
import g0.d;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class v2 implements n0 {
    public final a a;
    public final float b;
    public final float c;
    public final float d;

    public v2(a a0, float f, float f1, float f2, s s0) {
        super();
        this.a = a0;
        this.b = f;
        this.c = f1;
        this.d = f2;
    }

    public final a getAnimationProgress() {
        return this.a;
    }

    public final float getIndicatorHorizontalPadding-D9Ej5fM() {
        return this.b;
    }

    public final float getIndicatorVerticalPadding-D9Ej5fM() {
        return this.c;
    }

    public final float getStartIconToLabelHorizontalPadding-D9Ej5fM() {
        return this.d;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            J j0 = (J)list0.get(v3);
            if(A.areEqual(TextFieldImplKt.getLayoutId(j0), "icon")) {
                int v4 = j0.maxIntrinsicHeight(v);
                int v5 = list0.size();
                for(int v2 = 0; v2 < v5; ++v2) {
                    J j1 = (J)list0.get(v2);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(j1), "label")) {
                        return Math.max(v4, j1.maxIntrinsicHeight(v)) + k0.roundToPx-0680j_4(this.c * 2.0f);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        int v1 = list0.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            J j0 = (J)list0.get(v3);
            if(A.areEqual(TextFieldImplKt.getLayoutId(j0), "icon")) {
                int v4 = j0.maxIntrinsicWidth(v);
                int v5 = list0.size();
                for(int v2 = 0; v2 < v5; ++v2) {
                    J j1 = (J)list0.get(v2);
                    if(A.areEqual(TextFieldImplKt.getLayoutId(j1), "label")) {
                        return v4 + j1.maxIntrinsicWidth(v) + k0.roundToPx-0680j_4(this.b * 2.0f + this.d);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        float f = ((Number)this.a.invoke()).floatValue();
        long v1 = c.copy-Zbe2FdA$default(v, 0, 0, 0, 0, 10, null);
        float f1 = this.b;
        int v2 = q00.roundToPx-0680j_4(f1 * 2.0f);
        float f2 = this.c;
        long v3 = d.offset-NN6Ew-U(v1, -v2, -q00.roundToPx-0680j_4(f2 * 2.0f));
        int v4 = list0.size();
        for(int v5 = 0; v5 < v4; ++v5) {
            m0 m00 = (m0)list0.get(v5);
            if(A.areEqual(P.getLayoutId(m00), "icon")) {
                N0 n00 = m00.measure-BRTryo0(v3);
                int v6 = list0.size();
                for(int v7 = 0; v7 < v6; ++v7) {
                    m0 m01 = (m0)list0.get(v7);
                    m0 m02 = m01;
                    if(A.areEqual(P.getLayoutId(m01), "label")) {
                        N0 n01 = m02.measure-BRTryo0(d.offset-NN6Ew-U$default(v3, -(q00.roundToPx-0680j_4(this.d) + n00.getWidth()), 0, 2, null));
                        int v8 = q00.roundToPx-0680j_4(f1 * 2.0f + this.d) + (n01.getWidth() + n00.getWidth());
                        int v9 = q00.roundToPx-0680j_4(f2 * 2.0f) + Math.max(n00.getHeight(), n01.getHeight());
                        int v10 = W7.d.roundToInt(((float)v8) * f);
                        int v11 = list0.size();
                        for(int v12 = 0; v12 < v11; ++v12) {
                            m0 m03 = (m0)list0.get(v12);
                            if(A.areEqual(P.getLayoutId(m03), "indicatorRipple")) {
                                N0 n02 = m03.measure-BRTryo0(d.constrain-N9IONVI(v1, c.Companion.fixed-JhjzzOo(v8, v9)));
                                int v13 = list0.size();
                                for(int v14 = 0; v14 < v13; ++v14) {
                                    m0 m04 = (m0)list0.get(v14);
                                    if(A.areEqual(P.getLayoutId(m04), "indicator")) {
                                        return NavigationItemKt.access$placeLabelAndStartIcon-nru01g4(q00, n01, n00, n02, m04.measure-BRTryo0(d.constrain-N9IONVI(v1, c.Companion.fixed-JhjzzOo(v10, v9))), v, this.d);
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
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

