package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.A;
import g0.B;
import g0.c;
import g0.d;
import g0.z;
import kotlin.L;

public final class AspectRatioNode extends v implements K {
    public float o;
    public boolean p;

    public AspectRatioNode(float f, boolean z) {
        super();
        this.o = f;
        this.p = z;
    }

    public final long b(long v, boolean z) {
        int v1 = c.getMaxHeight-impl(v);
        if(v1 != 0x7FFFFFFF) {
            int v2 = Math.round(((float)v1) * this.o);
            if(v2 > 0) {
                long v3 = B.IntSize(v2, v1);
                return z && !d.isSatisfiedBy-4WqzIAM(v, v3) ? A.Companion.getZero-YbymL2g() : v3;
            }
        }
        return A.Companion.getZero-YbymL2g();
    }

    public final long c(long v, boolean z) {
        int v1 = c.getMaxWidth-impl(v);
        if(v1 != 0x7FFFFFFF) {
            int v2 = Math.round(((float)v1) / this.o);
            if(v2 > 0) {
                long v3 = B.IntSize(v1, v2);
                return z && !d.isSatisfiedBy-4WqzIAM(v, v3) ? A.Companion.getZero-YbymL2g() : v3;
            }
        }
        return A.Companion.getZero-YbymL2g();
    }

    public final long d(long v, boolean z) {
        int v1 = c.getMinHeight-impl(v);
        int v2 = Math.round(((float)v1) * this.o);
        if(v2 > 0) {
            long v3 = B.IntSize(v2, v1);
            return z && !d.isSatisfiedBy-4WqzIAM(v, v3) ? A.Companion.getZero-YbymL2g() : v3;
        }
        return A.Companion.getZero-YbymL2g();
    }

    public final long e(long v, boolean z) {
        int v1 = c.getMinWidth-impl(v);
        int v2 = Math.round(((float)v1) / this.o);
        if(v2 > 0) {
            long v3 = B.IntSize(v1, v2);
            return z && !d.isSatisfiedBy-4WqzIAM(v, v3) ? A.Companion.getZero-YbymL2g() : v3;
        }
        return A.Companion.getZero-YbymL2g();
    }

    public final float getAspectRatio() {
        return this.o;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return v == 0x7FFFFFFF ? j0.maxIntrinsicHeight(0x7FFFFFFF) : Math.round(((float)v) / this.o);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return v == 0x7FFFFFFF ? j0.maxIntrinsicWidth(0x7FFFFFFF) : Math.round(((float)v) * this.o);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v1;
        if(this.p) {
            v1 = this.b(v, true);
            z z1 = A.Companion;
            if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                v1 = this.c(v, true);
                if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                    v1 = this.d(v, true);
                    if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                        v1 = this.e(v, true);
                        if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                            v1 = this.b(v, false);
                            if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                                v1 = this.c(v, false);
                                if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                                    v1 = this.d(v, false);
                                    if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                                        v1 = this.e(v, false);
                                        if(A.equals-impl0(v1, z1.getZero-YbymL2g())) {
                                            v1 = A.Companion.getZero-YbymL2g();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else {
            v1 = this.c(v, true);
            z z0 = A.Companion;
            if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                v1 = this.b(v, true);
                if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                    v1 = this.e(v, true);
                    if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                        v1 = this.d(v, true);
                        if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                            v1 = this.c(v, false);
                            if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                                v1 = this.b(v, false);
                                if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                                    v1 = this.e(v, false);
                                    if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                                        v1 = this.d(v, false);
                                        if(A.equals-impl0(v1, z0.getZero-YbymL2g())) {
                                            v1 = A.Companion.getZero-YbymL2g();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if(!A.equals-impl0(v1, A.Companion.getZero-YbymL2g())) {
            v = c.Companion.fixed-JhjzzOo(A.getWidth-impl(v1), A.getHeight-impl(v1));
        }
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
            final N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.placeRelative$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return v == 0x7FFFFFFF ? j0.minIntrinsicHeight(0x7FFFFFFF) : Math.round(((float)v) / this.o);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return v == 0x7FFFFFFF ? j0.minIntrinsicWidth(0x7FFFFFFF) : Math.round(((float)v) * this.o);
    }

    public final void setAspectRatio(float f) {
        this.o = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.p = z;
    }
}

