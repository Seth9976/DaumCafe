package androidx.compose.animation;

import U7.l;
import Z7.q;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.B;
import g0.u;
import java.util.List;
import kotlin.L;
import kotlin.collections.A0;
import kotlin.collections.b0;
import kotlin.collections.h0;

public final class AnimatedContentMeasurePolicy implements n0 {
    public final AnimatedContentTransitionScopeImpl a;

    public AnimatedContentMeasurePolicy(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0) {
        super();
        this.a = animatedContentTransitionScopeImpl0;
    }

    public final AnimatedContentTransitionScopeImpl getRootScope() {
        return this.a;
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicHeight(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).maxIntrinsicHeight(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).maxIntrinsicHeight(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int maxIntrinsicWidth(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).maxIntrinsicWidth(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).maxIntrinsicWidth(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public o0 measure-3p2s80s(q0 q00, List list0, long v) {
        N0 n01;
        int v8;
        h h0;
        int v1 = list0.size();
        N0[] arr_n0 = new N0[v1];
        long v2 = A.Companion.getZero-YbymL2g();
        int v3 = list0.size();
        int v4 = 0;
        for(int v5 = 0; true; ++v5) {
            h0 = null;
            if(v5 >= v3) {
                break;
            }
            m0 m00 = (m0)list0.get(v5);
            Object object0 = m00.getParentData();
            if(object0 instanceof h) {
                h0 = (h)object0;
            }
            if(h0 != null && h0.isTarget()) {
                N0 n00 = m00.measure-BRTryo0(v);
                arr_n0[v5] = n00;
                v2 = B.IntSize(n00.getWidth(), n00.getHeight());
            }
        }
        int v6 = list0.size();
        for(int v7 = 0; v7 < v6; ++v7) {
            m0 m01 = (m0)list0.get(v7);
            if(arr_n0[v7] == null) {
                arr_n0[v7] = m01.measure-BRTryo0(v);
            }
        }
        if(q00.isLookingAhead()) {
            v8 = A.getWidth-impl(v2);
        }
        else {
            if(v1 == 0) {
                n01 = null;
            }
            else {
                n01 = arr_n0[0];
                int v9 = b0.getLastIndex(arr_n0);
                if(v9 != 0) {
                    int v10 = n01 == null ? 0 : n01.getWidth();
                    A0 a00 = new q(1, v9).iterator();
                    while(a00.hasNext()) {
                        N0 n02 = arr_n0[a00.nextInt()];
                        int v11 = n02 == null ? 0 : n02.getWidth();
                        if(v10 < v11) {
                            n01 = n02;
                            v10 = v11;
                        }
                    }
                }
            }
            v8 = n01 == null ? 0 : n01.getWidth();
        }
        if(q00.isLookingAhead()) {
            v4 = A.getHeight-impl(v2);
        }
        else {
            if(v1 != 0) {
                h0 = arr_n0[0];
                int v12 = b0.getLastIndex(arr_n0);
                if(v12 != 0) {
                    int v13 = h0 == null ? 0 : ((N0)h0).getHeight();
                    A0 a01 = new q(1, v12).iterator();
                    while(a01.hasNext()) {
                        N0 n03 = arr_n0[a01.nextInt()];
                        int v14 = n03 == null ? 0 : n03.getHeight();
                        if(v13 < v14) {
                            h0 = n03;
                            v13 = v14;
                        }
                    }
                }
            }
            if(h0 != null) {
                v4 = ((N0)h0).getHeight();
            }
        }
        if(!q00.isLookingAhead()) {
            this.a.setMeasuredSize-ozmzZPI$animation_release(B.IntSize(v8, v4));
        }
        return q0.layout$default(q00, v8, v4, null, new l(this, v8, v4) {
            final int $maxHeight;
            final int $maxWidth;
            final N0[] $placeables;

            {
                this.$placeables = arr_n0;
                AnimatedContentMeasurePolicy.this = animatedContentMeasurePolicy0;
                this.$maxWidth = v;
                this.$maxHeight = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                N0[] arr_n0 = this.$placeables;
                AnimatedContentMeasurePolicy animatedContentMeasurePolicy0 = AnimatedContentMeasurePolicy.this;
                int v = this.$maxWidth;
                int v1 = this.$maxHeight;
                for(int v2 = 0; v2 < arr_n0.length; ++v2) {
                    N0 n00 = arr_n0[v2];
                    if(n00 != null) {
                        long v3 = animatedContentMeasurePolicy0.getRootScope().getContentAlignment().align-KFBX0sM(B.IntSize(n00.getWidth(), n00.getHeight()), B.IntSize(v, v1), LayoutDirection.Ltr);
                        M0.place$default(m00, n00, u.getX-impl(v3), u.getY-impl(v3), 0.0f, 4, null);
                    }
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicHeight(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).minIntrinsicHeight(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).minIntrinsicHeight(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }

    @Override  // androidx.compose.ui.layout.n0
    public int minIntrinsicWidth(K k0, List list0, int v) {
        if(list0.isEmpty()) {
            throw new NullPointerException();
        }
        Integer integer0 = ((J)list0.get(0)).minIntrinsicWidth(v);
        int v1 = h0.getLastIndex(list0);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                Integer integer1 = ((J)list0.get(v2)).minIntrinsicWidth(v);
                if(integer1.compareTo(integer0) > 0) {
                    integer0 = integer1;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return integer0 == null ? 0 : ((int)integer0);
    }
}

