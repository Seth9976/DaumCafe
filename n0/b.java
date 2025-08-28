package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import j0.n;
import java.util.ArrayList;

public final class b {
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public b() {
        super();
    }

    public static void applyChainConstraints(g g0, j0.g g1, ArrayList arrayList0, int v) {
        int v5;
        int v4;
        d d22;
        d d21;
        f f35;
        f f34;
        f f33;
        n n12;
        n n11;
        d d13;
        d d16;
        n n13;
        f f26;
        f f25;
        f f24;
        f f23;
        f f28;
        n n7;
        f f27;
        d d11;
        f f18;
        f f17;
        f f16;
        f f37;
        ArrayList arrayList2;
        c c1;
        f f9;
        f f8;
        boolean z3;
        int v11;
        f f7;
        int v8;
        int v7;
        f f6;
        boolean z1;
        int v6;
        int v2;
        c[] arr_c;
        int v1;
        if(v == 0) {
            v1 = g0.mHorizontalChainsSize;
            arr_c = g0.b0;
            v2 = 0;
        }
        else {
            v1 = g0.mVerticalChainsSize;
            arr_c = g0.a0;
            v2 = 2;
        }
        int v3 = 0;
        while(v3 < v1) {
            c c0 = arr_c[v3];
            c0.define();
            f f0 = c0.a;
            if(arrayList0 == null || arrayList0.contains(f0)) {
                f f1 = c0.c;
                f f2 = c0.b;
                f f3 = c0.d;
                f f4 = c0.e;
                float f5 = c0.k;
                boolean z = g0.mListDimensionBehaviors[v] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if(v == 0) {
                    v6 = v3;
                    z1 = f4.N == 2;
                    f6 = f0;
                    v7 = f4.N == 0 ? 1 : 0;
                    v8 = f4.N == 1 ? 1 : 0;
                }
                else {
                    v6 = v3;
                    v8 = f4.O == 1 ? 1 : 0;
                    z1 = f4.O == 2;
                    f6 = f0;
                    v7 = f4.O == 0 ? 1 : 0;
                }
                boolean z2 = false;
                while(true) {
                    f7 = null;
                    if(z2) {
                        break;
                    }
                    d d0 = f6.mListAnchors[v2];
                    int v9 = z1 ? 1 : 4;
                    int v10 = d0.getMargin();
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if(f6.mListDimensionBehaviors[v] != constraintWidget$DimensionBehaviour0 || f6.mResolvedMatchConstraintDefault[v] != 0) {
                        v11 = v1;
                        z3 = false;
                    }
                    else {
                        v11 = v1;
                        z3 = true;
                    }
                    d d1 = d0.mTarget;
                    if(d1 != null && f6 != f0) {
                        v10 = d1.getMargin() + v10;
                    }
                    if(!z1 || f6 == f0 || f6 == f2) {
                        f8 = f4;
                    }
                    else {
                        f8 = f4;
                        v9 = 8;
                    }
                    d d2 = d0.mTarget;
                    if(d2 == null) {
                        c1 = c0;
                        f9 = f0;
                    }
                    else {
                        if(f6 == f2) {
                            f9 = f0;
                            c1 = c0;
                            g1.addGreaterThan(d0.e, d2.e, v10, 6);
                        }
                        else {
                            c1 = c0;
                            f9 = f0;
                            g1.addGreaterThan(d0.e, d2.e, v10, 8);
                        }
                        if(z3 && !z1) {
                            v9 = 5;
                        }
                        int v12 = f6 != f2 || !z1 || !f6.isInBarrier(v) ? v9 : 5;
                        g1.addEquality(d0.e, d0.mTarget.e, v10, v12);
                    }
                    if(z) {
                        if(f6.getVisibility() != 8 && f6.mListDimensionBehaviors[v] == constraintWidget$DimensionBehaviour0) {
                            g1.addGreaterThan(f6.mListAnchors[v2 + 1].e, f6.mListAnchors[v2].e, 0, 5);
                        }
                        g1.addGreaterThan(f6.mListAnchors[v2].e, g0.mListAnchors[v2].e, 0, 8);
                    }
                    d d3 = f6.mListAnchors[v2 + 1].mTarget;
                    if(d3 != null) {
                        f f10 = d3.mOwner;
                        d d4 = f10.mListAnchors[v2].mTarget;
                        if(d4 != null && d4.mOwner == f6) {
                            f7 = f10;
                        }
                    }
                    if(f7 == null) {
                        z2 = true;
                    }
                    else {
                        f6 = f7;
                    }
                    f4 = f8;
                    v1 = v11;
                    f0 = f9;
                    c0 = c1;
                }
                float f11 = f5;
                v5 = v1;
                if(f3 != null && f1.mListAnchors[v2 + 1].mTarget != null) {
                    d d5 = f3.mListAnchors[v2 + 1];
                    if(f3.mListDimensionBehaviors[v] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f3.mResolvedMatchConstraintDefault[v] == 0 && !z1) {
                        d d6 = d5.mTarget;
                        if(d6.mOwner == g0) {
                            g1.addEquality(d5.e, d6.e, -d5.getMargin(), 5);
                        }
                    }
                    else if(z1) {
                        d d7 = d5.mTarget;
                        if(d7.mOwner == g0) {
                            g1.addEquality(d5.e, d7.e, -d5.getMargin(), 4);
                        }
                    }
                    g1.addLowerThan(d5.e, f1.mListAnchors[v2 + 1].mTarget.e, -d5.getMargin(), 6);
                }
                if(z) {
                    n n0 = g0.mListAnchors[v2 + 1].e;
                    d d8 = f1.mListAnchors[v2 + 1];
                    g1.addGreaterThan(n0, d8.e, d8.getMargin(), 8);
                }
                c c2 = c0;
                ArrayList arrayList1 = c2.h;
                if(arrayList1 != null) {
                    int v13 = arrayList1.size();
                    if(v13 > 1) {
                        if(c2.n && !c2.p) {
                            f11 = (float)c2.j;
                        }
                        float f12 = 0.0f;
                        f f13 = null;
                        int v14 = 0;
                        while(v14 < v13) {
                            f f14 = (f)arrayList1.get(v14);
                            float f15 = f14.mWeight[v];
                            if(f15 < 0.0f) {
                                if(c2.p) {
                                    g1.addEquality(f14.mListAnchors[v2 + 1].e, f14.mListAnchors[v2].e, 0, 4);
                                    ++v14;
                                    continue;
                                }
                                else {
                                    f15 = 1.0f;
                                }
                            }
                            if(f15 == 0.0f) {
                                g1.addEquality(f14.mListAnchors[v2 + 1].e, f14.mListAnchors[v2].e, 0, 8);
                                arrayList2 = arrayList1;
                            }
                            else {
                                if(f13 == null) {
                                    arrayList2 = arrayList1;
                                }
                                else {
                                    d[] arr_d = f13.mListAnchors;
                                    n n1 = arr_d[v2].e;
                                    n n2 = arr_d[v2 + 1].e;
                                    d[] arr_d1 = f14.mListAnchors;
                                    n n3 = arr_d1[v2].e;
                                    n n4 = arr_d1[v2 + 1].e;
                                    arrayList2 = arrayList1;
                                    j0.c c3 = g1.createRow();
                                    c3.createRowEqualMatchDimensions(f12, f11, f15, n1, n2, n3, n4);
                                    g1.addConstraint(c3);
                                }
                                f12 = f15;
                                f13 = f14;
                            }
                            ++v14;
                            arrayList1 = arrayList2;
                        }
                    }
                }
                if(f2 != null && (f2 == f3 || z1)) {
                    d d23 = f0.mListAnchors[v2];
                    d d24 = f1.mListAnchors[v2 + 1];
                    n n14 = d23.mTarget == null ? null : d23.mTarget.e;
                    n n15 = d24.mTarget == null ? null : d24.mTarget.e;
                    d d25 = f2.mListAnchors[v2];
                    if(f3 != null) {
                        d24 = f3.mListAnchors[v2 + 1];
                    }
                    if(n14 == null || n15 == null) {
                        f16 = f3;
                        f17 = f2;
                        f37 = f1;
                        v4 = v6;
                    }
                    else {
                        float f36 = v == 0 ? f4.F : f4.G;
                        int v22 = d25.getMargin();
                        int v23 = d24.getMargin();
                        f16 = f3;
                        f37 = f1;
                        f17 = f2;
                        v4 = v6;
                        g1.addCentering(d25.e, n14, v22, f36, n15, d24.e, v23, 7);
                    }
                    f18 = f37;
                }
                else {
                    f16 = f3;
                    f17 = f2;
                    f18 = f1;
                    v4 = v6;
                    f f19 = f0;
                    if(v7 != 0 && f17 != null) {
                        boolean z4 = c2.j > 0 && c2.i == c2.j;
                        f f20 = f17;
                        f f21 = f20;
                        while(f21 != null) {
                            f f22;
                            for(f22 = f21.Q[v]; f22 != null && f22.getVisibility() == 8; f22 = f22.Q[v]) {
                            }
                            if(f22 != null || f21 == f16) {
                                d d9 = f21.mListAnchors[v2];
                                n n5 = d9.e;
                                n n6 = d9.mTarget == null ? null : d9.mTarget.e;
                                if(f20 != f21) {
                                    n6 = f20.mListAnchors[v2 + 1].e;
                                }
                                else if(f21 == f17) {
                                    d d10 = f19.mListAnchors[v2].mTarget;
                                    n6 = d10 == null ? null : d10.e;
                                }
                                int v15 = d9.getMargin();
                                int v16 = f21.mListAnchors[v2 + 1].getMargin();
                                if(f22 == null) {
                                    f27 = f19;
                                    d11 = f18.mListAnchors[v2 + 1].mTarget;
                                    if(d11 == null) {
                                        f28 = null;
                                        n7 = null;
                                    }
                                    else {
                                        n7 = d11.e;
                                        f28 = null;
                                    }
                                }
                                else {
                                    d11 = f22.mListAnchors[v2];
                                    f27 = f19;
                                    n7 = d11.e;
                                    f28 = f22;
                                }
                                n n8 = f21.mListAnchors[v2 + 1].e;
                                if(d11 != null) {
                                    v16 += d11.getMargin();
                                }
                                int v17 = f20.mListAnchors[v2 + 1].getMargin() + v15;
                                if(n5 == null || n6 == null || n7 == null || n8 == null) {
                                    f26 = f21;
                                    f24 = f28;
                                    f23 = f27;
                                    f25 = f20;
                                }
                                else {
                                    if(f21 == f17) {
                                        v17 = f17.mListAnchors[v2].getMargin();
                                    }
                                    f24 = f28;
                                    f25 = f20;
                                    f23 = f27;
                                    f26 = f21;
                                    g1.addCentering(n5, n6, v17, 0.5f, n7, n8, (f21 == f16 ? f16.mListAnchors[v2 + 1].getMargin() : v16), (z4 ? 8 : 5));
                                }
                            }
                            else {
                                f23 = f19;
                                f24 = null;
                                f25 = f20;
                                f26 = f21;
                            }
                            f20 = f26.getVisibility() == 8 ? f25 : f26;
                            f21 = f24;
                            f19 = f23;
                        }
                    }
                    else if(v8 != 0 && f17 != null) {
                        boolean z5 = c2.j > 0 && c2.i == c2.j;
                        f f29 = f17;
                        f f30 = f29;
                        while(f29 != null) {
                            f f31;
                            for(f31 = f29.Q[v]; f31 != null && f31.getVisibility() == 8; f31 = f31.Q[v]) {
                            }
                            if(f29 == f17 || f29 == f16 || f31 == null) {
                                f34 = f30;
                                f35 = f31;
                            }
                            else {
                                f f32 = f31 == f16 ? null : f31;
                                d d12 = f29.mListAnchors[v2];
                                n n9 = d12.e;
                                n n10 = f30.mListAnchors[v2 + 1].e;
                                int v18 = d12.getMargin();
                                int v19 = f29.mListAnchors[v2 + 1].getMargin();
                                if(f32 == null) {
                                    d d15 = f16.mListAnchors[v2];
                                    if(d15 == null) {
                                        d16 = null;
                                        n13 = null;
                                    }
                                    else {
                                        n13 = d15.e;
                                        d16 = d15;
                                    }
                                    n12 = f29.mListAnchors[v2 + 1].e;
                                    d13 = d16;
                                    n11 = n13;
                                }
                                else {
                                    d13 = f32.mListAnchors[v2];
                                    n11 = d13.e;
                                    d d14 = d13.mTarget;
                                    n12 = d14 == null ? null : d14.e;
                                }
                                int v20 = d13 == null ? v19 : d13.getMargin() + v19;
                                int v21 = f30.mListAnchors[v2 + 1].getMargin() + v18;
                                if(n9 == null || n10 == null || n11 == null || n12 == null) {
                                    f33 = f32;
                                    f34 = f30;
                                }
                                else {
                                    f33 = f32;
                                    f34 = f30;
                                    g1.addCentering(n9, n10, v21, 0.5f, n11, n12, v20, (z5 ? 8 : 4));
                                }
                                f35 = f33;
                            }
                            f30 = f29.getVisibility() == 8 ? f34 : f29;
                            f29 = f35;
                        }
                        d d17 = f17.mListAnchors[v2];
                        d d18 = f19.mListAnchors[v2].mTarget;
                        d d19 = f16.mListAnchors[v2 + 1];
                        d d20 = f18.mListAnchors[v2 + 1].mTarget;
                        if(d18 == null) {
                            d21 = d20;
                            d22 = d19;
                        }
                        else if(f17 != f16) {
                            g1.addEquality(d17.e, d18.e, d17.getMargin(), 5);
                            d21 = d20;
                            d22 = d19;
                        }
                        else if(d20 != null) {
                            d21 = d20;
                            d22 = d19;
                            g1.addCentering(d17.e, d18.e, d17.getMargin(), 0.5f, d19.e, d20.e, d19.getMargin(), 5);
                        }
                        if(d21 != null && f17 != f16) {
                            g1.addEquality(d22.e, d21.e, -d22.getMargin(), 5);
                        }
                    }
                }
                if(v7 == 0 && v8 == 0 || f17 == null || f17 == f16) {
                    goto label_332;
                }
                else {
                    d[] arr_d2 = f17.mListAnchors;
                    d d26 = arr_d2[v2];
                    f f38 = f16 == null ? f17 : f16;
                    d d27 = f38.mListAnchors[v2 + 1];
                    n n16 = d26.mTarget == null ? null : d26.mTarget.e;
                    n n17 = d27.mTarget == null ? null : d27.mTarget.e;
                    if(f18 == f38) {
                        f7 = n17;
                    }
                    else {
                        d d28 = f18.mListAnchors[v2 + 1].mTarget;
                        if(d28 != null) {
                            f7 = d28.e;
                        }
                    }
                    if(f17 == f38) {
                        d27 = arr_d2[v2 + 1];
                    }
                    if(n16 != null && f7 != null) {
                        int v24 = d26.getMargin();
                        int v25 = f38.mListAnchors[v2 + 1].getMargin();
                        g1.addCentering(d26.e, n16, v24, 0.5f, ((n)f7), d27.e, v25, 5);
                    }
                }
            }
            else {
                v4 = v3;
                v5 = v1;
            }
            v3 = v4 + 1;
            v1 = v5;
            continue;
        label_332:
            v3 = v4 + 1;
            v1 = v5;
        }
    }
}

