package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;

public final class h {
    public int a;
    public f b;
    public int c;
    public d d;
    public d e;
    public d f;
    public d g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public final i r;

    public h(i i0, int v, d d0, d d1, d d2, d d3, int v1) {
        super();
        this.r = i0;
        this.b = null;
        this.c = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = 0;
        this.a = v;
        this.d = d0;
        this.e = d1;
        this.f = d2;
        this.g = d3;
        this.h = i0.getPaddingLeft();
        this.i = i0.getPaddingTop();
        this.j = i0.getPaddingRight();
        this.k = i0.getPaddingBottom();
        this.q = v1;
    }

    public void add(f f0) {
        int v = 0;
        i i0 = this.r;
        if(this.a == 0) {
            int v1 = i0.m(f0, this.q);
            if(f0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ++this.p;
                v1 = 0;
            }
            int v2 = i0.q0;
            if(f0.getVisibility() != 8) {
                v = v2;
            }
            this.l = v1 + v + this.l;
            int v3 = i0.l(f0, this.q);
            if(this.b == null || this.c < v3) {
                this.b = f0;
                this.c = v3;
                this.m = v3;
            }
        }
        else {
            int v4 = i0.m(f0, this.q);
            int v5 = i0.l(f0, this.q);
            if(f0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ++this.p;
                v5 = 0;
            }
            int v6 = i0.r0;
            if(f0.getVisibility() != 8) {
                v = v6;
            }
            this.m = v5 + v + this.m;
            if(this.b == null || this.c < v4) {
                this.b = f0;
                this.c = v4;
                this.l = v4;
            }
        }
        ++this.o;
    }

    public void clear() {
        this.c = 0;
        this.b = null;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        this.p = 0;
    }

    public void createConstraints(boolean z, int v, boolean z1) {
        int v21;
        int v16;
        f f4;
        i i0;
        int v1 = this.o;
        for(int v2 = 0; true; ++v2) {
            i0 = this.r;
            if(v2 >= v1) {
                break;
            }
            int v3 = this.n;
            if(v3 + v2 >= i0.C0) {
                break;
            }
            f f0 = i0.B0[v3 + v2];
            if(f0 != null) {
                f0.resetAnchors();
            }
        }
        if(v1 != 0 && this.b != null) {
            boolean z2 = z1 && v == 0;
            int v5 = -1;
            int v6 = -1;
            for(int v4 = 0; v4 < v1; ++v4) {
                int v7 = z ? v1 - 1 - v4 : v4;
                int v8 = this.n;
                if(v8 + v7 >= i0.C0) {
                    break;
                }
                f f1 = i0.B0[v8 + v7];
                if(f1 != null && f1.getVisibility() == 0) {
                    if(v5 == -1) {
                        v5 = v4;
                    }
                    v6 = v4;
                }
            }
            if(this.a == 0) {
                f f2 = this.b;
                f2.setVerticalChainStyle(i0.f0);
                f2.mTop.connect(this.e, (v <= 0 ? this.i : this.i + i0.r0));
                if(z1) {
                    f2.mBottom.connect(this.g, this.k);
                }
                if(v > 0) {
                    this.e.mOwner.mBottom.connect(f2.mTop, 0);
                }
                if(i0.t0 == 3 && !f2.hasBaseline()) {
                    int v9 = 0;
                    while(v9 < v1) {
                        int v10 = z ? v1 - 1 - v9 : v9;
                        int v11 = this.n;
                        if(v11 + v10 >= i0.C0) {
                            break;
                        }
                        f f3 = i0.B0[v11 + v10];
                        if(f3.hasBaseline()) {
                            f4 = f3;
                            goto label_48;
                        }
                        ++v9;
                    }
                }
                f4 = f2;
            label_48:
                int v12 = 0;
                f f5 = null;
                while(v12 < v1) {
                    int v13 = z ? v1 - 1 - v12 : v12;
                    int v14 = this.n;
                    if(v14 + v13 >= i0.C0) {
                        return;
                    }
                    f f6 = i0.B0[v14 + v13];
                    if(f6 == null) {
                        f6 = f5;
                    }
                    else {
                        if(v12 == 0) {
                            f6.connect(f6.mLeft, this.d, this.h);
                        }
                        if(v13 == 0) {
                            int v15 = i0.e0;
                            float f7 = z ? 1.0f - i0.k0 : i0.k0;
                            if(this.n == 0) {
                                v16 = i0.g0;
                                if(v16 != -1) {
                                    f7 = z ? 1.0f - i0.m0 : i0.m0;
                                    f6.setHorizontalChainStyle(v16);
                                    f6.setHorizontalBiasPercent(f7);
                                    goto label_77;
                                }
                            }
                            if(z1) {
                                v16 = i0.i0;
                                if(v16 != -1) {
                                    f7 = z ? 1.0f - i0.o0 : i0.o0;
                                    v15 = v16;
                                }
                            }
                            f6.setHorizontalChainStyle(v15);
                            f6.setHorizontalBiasPercent(f7);
                        }
                    label_77:
                        if(v12 == v1 - 1) {
                            f6.connect(f6.mRight, this.f, this.j);
                        }
                        if(f5 != null) {
                            f6.mLeft.connect(f5.mRight, i0.q0);
                            if(v12 == v5) {
                                f6.mLeft.setGoneMargin(this.h);
                            }
                            f5.mRight.connect(f6.mLeft, 0);
                            if(v12 == v6 + 1) {
                                f5.mRight.setGoneMargin(this.j);
                            }
                        }
                        if(f6 != f2) {
                            if(i0.t0 != 3 || !f4.hasBaseline() || f6 == f4 || !f6.hasBaseline()) {
                                switch(i0.t0) {
                                    case 0: {
                                        f6.mTop.connect(f2.mTop, 0);
                                        break;
                                    }
                                    case 1: {
                                        f6.mBottom.connect(f2.mBottom, 0);
                                        break;
                                    }
                                    default: {
                                        if(z2) {
                                            f6.mTop.connect(this.e, this.i);
                                            f6.mBottom.connect(this.g, this.k);
                                        }
                                        else {
                                            f6.mTop.connect(f2.mTop, 0);
                                            f6.mBottom.connect(f2.mBottom, 0);
                                        }
                                    }
                                }
                            }
                            else {
                                f6.mBaseline.connect(f4.mBaseline, 0);
                            }
                        }
                    }
                    ++v12;
                    f5 = f6;
                }
            }
            else {
                f f8 = this.b;
                f8.setHorizontalChainStyle(i0.e0);
                int v17 = v <= 0 ? this.h : this.h + i0.q0;
                if(z) {
                    f8.mRight.connect(this.f, v17);
                    if(z1) {
                        f8.mLeft.connect(this.d, this.j);
                    }
                    if(v > 0) {
                        this.f.mOwner.mLeft.connect(f8.mRight, 0);
                    }
                }
                else {
                    f8.mLeft.connect(this.d, v17);
                    if(z1) {
                        f8.mRight.connect(this.f, this.j);
                    }
                    if(v > 0) {
                        this.d.mOwner.mRight.connect(f8.mLeft, 0);
                    }
                }
                f f9 = null;
                int v18 = 0;
                while(v18 < v1) {
                    int v19 = this.n;
                    if(v19 + v18 >= i0.C0) {
                        break;
                    }
                    f f10 = i0.B0[v19 + v18];
                    if(f10 != null) {
                        if(v18 == 0) {
                            f10.connect(f10.mTop, this.e, this.i);
                            int v20 = i0.f0;
                            float f11 = i0.l0;
                            if(this.n == 0) {
                                v21 = i0.h0;
                                if(v21 != -1) {
                                    f11 = i0.n0;
                                    f10.setVerticalChainStyle(v21);
                                    f10.setVerticalBiasPercent(f11);
                                    goto label_145;
                                }
                            }
                            if(z1) {
                                v21 = i0.j0;
                                if(v21 != -1) {
                                    f11 = i0.p0;
                                    v20 = v21;
                                }
                            }
                            f10.setVerticalChainStyle(v20);
                            f10.setVerticalBiasPercent(f11);
                        }
                    label_145:
                        if(v18 == v1 - 1) {
                            f10.connect(f10.mBottom, this.g, this.k);
                        }
                        if(f9 != null) {
                            f10.mTop.connect(f9.mBottom, i0.r0);
                            if(v18 == v5) {
                                f10.mTop.setGoneMargin(this.i);
                            }
                            f9.mBottom.connect(f10.mTop, 0);
                            if(v18 == v6 + 1) {
                                f9.mBottom.setGoneMargin(this.k);
                            }
                        }
                        if(f10 != f8) {
                            if(z) {
                                int v22 = i0.s0;
                                if(v22 == 0) {
                                    f10.mRight.connect(f8.mRight, 0);
                                }
                                else {
                                    switch(v22) {
                                        case 1: {
                                            f10.mLeft.connect(f8.mLeft, 0);
                                            break;
                                        }
                                        case 2: {
                                            f10.mLeft.connect(f8.mLeft, 0);
                                            f10.mRight.connect(f8.mRight, 0);
                                        }
                                    }
                                }
                            }
                            else {
                                int v23 = i0.s0;
                                if(v23 == 0) {
                                    f10.mLeft.connect(f8.mLeft, 0);
                                }
                                else {
                                    switch(v23) {
                                        case 1: {
                                            f10.mRight.connect(f8.mRight, 0);
                                            break;
                                        }
                                        case 2: {
                                            if(z2) {
                                                f10.mLeft.connect(this.d, this.h);
                                                f10.mRight.connect(this.f, this.j);
                                            }
                                            else {
                                                f10.mLeft.connect(f8.mLeft, 0);
                                                f10.mRight.connect(f8.mRight, 0);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        f9 = f10;
                    }
                    ++v18;
                }
            }
        }
    }

    public int getHeight() {
        return this.a == 1 ? this.m - this.r.r0 : this.m;
    }

    public int getWidth() {
        return this.a == 0 ? this.l - this.r.q0 : this.l;
    }

    public void measureMatchConstraints(int v) {
        i i0;
        int v1 = this.p;
        if(v1 == 0) {
            return;
        }
        int v2 = this.o;
        int v3 = v / v1;
        for(int v4 = 0; true; ++v4) {
            i0 = this.r;
            if(v4 >= v2) {
                break;
            }
            int v5 = this.n;
            if(v5 + v4 >= i0.C0) {
                break;
            }
            f f0 = i0.B0[v5 + v4];
            if(this.a != 0) {
                if(f0 != null && f0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultHeight == 0) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = f0.getHorizontalDimensionBehaviour();
                    int v7 = f0.getWidth();
                    this.r.k(f0, constraintWidget$DimensionBehaviour1, v7, ConstraintWidget.DimensionBehaviour.FIXED, v3);
                }
            }
            else if(f0 != null && f0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultWidth == 0) {
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = f0.getVerticalDimensionBehaviour();
                int v6 = f0.getHeight();
                this.r.k(f0, ConstraintWidget.DimensionBehaviour.FIXED, v3, constraintWidget$DimensionBehaviour0, v6);
            }
        }
        this.l = 0;
        this.m = 0;
        this.b = null;
        this.c = 0;
        int v8 = this.o;
        for(int v9 = 0; v9 < v8; ++v9) {
            int v10 = this.n + v9;
            if(v10 >= i0.C0) {
                break;
            }
            f f1 = i0.B0[v10];
            if(this.a == 0) {
                this.l = f1.getWidth() + (f1.getVisibility() == 8 ? 0 : i0.q0) + this.l;
                int v11 = i0.l(f1, this.q);
                if(this.b == null || this.c < v11) {
                    this.b = f1;
                    this.c = v11;
                    this.m = v11;
                }
            }
            else {
                int v12 = i0.m(f1, this.q);
                this.m = i0.l(f1, this.q) + (f1.getVisibility() == 8 ? 0 : i0.r0) + this.m;
                if(this.b == null || this.c < v12) {
                    this.b = f1;
                    this.c = v12;
                    this.l = v12;
                }
            }
        }
    }

    public void setStartIndex(int v) {
        this.n = v;
    }

    public void setup(int v, d d0, d d1, d d2, d d3, int v1, int v2, int v3, int v4, int v5) {
        this.a = v;
        this.d = d0;
        this.e = d1;
        this.f = d2;
        this.g = d3;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        this.k = v4;
        this.q = v5;
    }
}

