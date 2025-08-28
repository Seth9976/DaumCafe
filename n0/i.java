package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.c;
import j0.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public final class i extends p {
    public int[] A0;
    public f[] B0;
    public int C0;
    public static final int HORIZONTAL_ALIGN_CENTER = 2;
    public static final int HORIZONTAL_ALIGN_END = 1;
    public static final int HORIZONTAL_ALIGN_START = 0;
    public static final int VERTICAL_ALIGN_BASELINE = 3;
    public static final int VERTICAL_ALIGN_BOTTOM = 1;
    public static final int VERTICAL_ALIGN_CENTER = 2;
    public static final int VERTICAL_ALIGN_TOP = 0;
    public static final int WRAP_ALIGNED = 2;
    public static final int WRAP_CHAIN = 1;
    public static final int WRAP_CHAIN_NEW = 3;
    public static final int WRAP_NONE;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public float k0;
    public float l0;
    public float m0;
    public float n0;
    public float o0;
    public float p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public final ArrayList x0;
    public f[] y0;
    public f[] z0;

    public i() {
        super();
        this.e0 = -1;
        this.f0 = -1;
        this.g0 = -1;
        this.h0 = -1;
        this.i0 = -1;
        this.j0 = -1;
        this.k0 = 0.5f;
        this.l0 = 0.5f;
        this.m0 = 0.5f;
        this.n0 = 0.5f;
        this.o0 = 0.5f;
        this.p0 = 0.5f;
        this.q0 = 0;
        this.r0 = 0;
        this.s0 = 2;
        this.t0 = 2;
        this.u0 = 0;
        this.v0 = -1;
        this.w0 = 0;
        this.x0 = new ArrayList();
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        this.C0 = 0;
    }

    @Override  // n0.f
    public void addToSolver(g g0, boolean z) {
        float f2;
        int v6;
        super.addToSolver(g0, z);
        boolean z1 = this.getParent() != null && ((n0.g)this.getParent()).isRtl();
        ArrayList arrayList0 = this.x0;
        switch(this.u0) {
            case 0: {
                if(arrayList0.size() > 0) {
                    ((h)arrayList0.get(0)).createConstraints(z1, 0, true);
                }
                break;
            }
            case 1: {
                int v = arrayList0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    ((h)arrayList0.get(v1)).createConstraints(z1, v1, v1 == v - 1);
                }
                break;
            }
            case 2: {
                if(this.A0 != null && this.z0 != null && this.y0 != null) {
                    for(int v2 = 0; v2 < this.C0; ++v2) {
                        this.B0[v2].resetAnchors();
                    }
                    int[] arr_v = this.A0;
                    int v3 = arr_v[0];
                    int v4 = arr_v[1];
                    float f = this.k0;
                    f f1 = null;
                    int v5 = 0;
                    while(v5 < v3) {
                        if(z1) {
                            v6 = v3 - v5 - 1;
                            f2 = 1.0f - this.k0;
                        }
                        else {
                            f2 = f;
                            v6 = v5;
                        }
                        f f3 = this.z0[v6];
                        if(f3 != null && f3.getVisibility() != 8) {
                            if(v5 == 0) {
                                f3.connect(f3.mLeft, this.mLeft, this.getPaddingLeft());
                                f3.setHorizontalChainStyle(this.e0);
                                f3.setHorizontalBiasPercent(f2);
                            }
                            if(v5 == v3 - 1) {
                                f3.connect(f3.mRight, this.mRight, this.getPaddingRight());
                            }
                            if(v5 > 0 && f1 != null) {
                                f3.connect(f3.mLeft, f1.mRight, this.q0);
                                f1.connect(f1.mRight, f3.mLeft, 0);
                            }
                            f1 = f3;
                        }
                        ++v5;
                        f = f2;
                    }
                    for(int v7 = 0; v7 < v4; ++v7) {
                        f f4 = this.y0[v7];
                        if(f4 != null && f4.getVisibility() != 8) {
                            if(v7 == 0) {
                                f4.connect(f4.mTop, this.mTop, this.getPaddingTop());
                                f4.setVerticalChainStyle(this.f0);
                                f4.setVerticalBiasPercent(this.l0);
                            }
                            if(v7 == v4 - 1) {
                                f4.connect(f4.mBottom, this.mBottom, this.getPaddingBottom());
                            }
                            if(v7 > 0 && f1 != null) {
                                f4.connect(f4.mTop, f1.mBottom, this.r0);
                                f1.connect(f1.mBottom, f4.mTop, 0);
                            }
                            f1 = f4;
                        }
                    }
                    for(int v8 = 0; v8 < v3; ++v8) {
                        for(int v9 = 0; v9 < v4; ++v9) {
                            int v10 = this.w0 == 1 ? v8 * v4 + v9 : v9 * v3 + v8;
                            f[] arr_f = this.B0;
                            if(v10 < arr_f.length) {
                                f f5 = arr_f[v10];
                                if(f5 != null && f5.getVisibility() != 8) {
                                    f f6 = this.z0[v8];
                                    f f7 = this.y0[v9];
                                    if(f5 != f6) {
                                        f5.connect(f5.mLeft, f6.mLeft, 0);
                                        f5.connect(f5.mRight, f6.mRight, 0);
                                    }
                                    if(f5 != f7) {
                                        f5.connect(f5.mTop, f7.mTop, 0);
                                        f5.connect(f5.mBottom, f7.mBottom, 0);
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            }
            case 3: {
                int v11 = arrayList0.size();
                for(int v12 = 0; v12 < v11; ++v12) {
                    ((h)arrayList0.get(v12)).createConstraints(z1, v12, v12 == v11 - 1);
                }
            }
        }
        this.Z = false;
    }

    @Override  // n0.m
    public void copy(f f0, HashMap hashMap0) {
        super.copy(f0, hashMap0);
        this.e0 = ((i)f0).e0;
        this.f0 = ((i)f0).f0;
        this.g0 = ((i)f0).g0;
        this.h0 = ((i)f0).h0;
        this.i0 = ((i)f0).i0;
        this.j0 = ((i)f0).j0;
        this.k0 = ((i)f0).k0;
        this.l0 = ((i)f0).l0;
        this.m0 = ((i)f0).m0;
        this.n0 = ((i)f0).n0;
        this.o0 = ((i)f0).o0;
        this.p0 = ((i)f0).p0;
        this.q0 = ((i)f0).q0;
        this.r0 = ((i)f0).r0;
        this.s0 = ((i)f0).s0;
        this.t0 = ((i)f0).t0;
        this.u0 = ((i)f0).u0;
        this.v0 = ((i)f0).v0;
        this.w0 = ((i)f0).w0;
    }

    public float getMaxElementsWrap() {
        return (float)this.v0;
    }

    public final int l(f f0, int v) {
        if(f0 == null) {
            return 0;
        }
        if(f0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int v1 = f0.mMatchConstraintDefaultHeight;
            if(v1 == 0) {
                return 0;
            }
            switch(v1) {
                case 1: {
                    return f0.getHeight();
                }
                case 2: {
                    int v2 = (int)(f0.mMatchConstraintPercentHeight * ((float)v));
                    if(v2 != f0.getHeight()) {
                        f0.setMeasureRequested(true);
                        this.k(f0, f0.getHorizontalDimensionBehaviour(), f0.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, v2);
                    }
                    return v2;
                }
                case 3: {
                    return (int)(((float)f0.getWidth()) * f0.mDimensionRatio + 0.5f);
                }
                default: {
                    return f0.getHeight();
                }
            }
        }
        return f0.getHeight();
    }

    public final int m(f f0, int v) {
        if(f0 == null) {
            return 0;
        }
        if(f0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int v1 = f0.mMatchConstraintDefaultWidth;
            if(v1 == 0) {
                return 0;
            }
            switch(v1) {
                case 1: {
                    return f0.getWidth();
                }
                case 2: {
                    int v2 = (int)(f0.mMatchConstraintPercentWidth * ((float)v));
                    if(v2 != f0.getWidth()) {
                        f0.setMeasureRequested(true);
                        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = f0.getVerticalDimensionBehaviour();
                        int v3 = f0.getHeight();
                        this.k(f0, ConstraintWidget.DimensionBehaviour.FIXED, v2, constraintWidget$DimensionBehaviour0, v3);
                    }
                    return v2;
                }
                case 3: {
                    return (int)(((float)f0.getHeight()) * f0.mDimensionRatio + 0.5f);
                }
                default: {
                    return f0.getWidth();
                }
            }
        }
        return f0.getWidth();
    }

    @Override  // n0.p
    public void measure(int v, int v1, int v2, int v3) {
        int v18;
        ArrayList arrayList3;
        int v42;
        int v41;
        ArrayList arrayList2;
        f[] arr_f2;
        f f3;
        int v25;
        int v21;
        int v76;
        int v74;
        int v67;
        ArrayList arrayList5;
        int v52;
        f f6;
        int v48;
        h h7;
        int v15;
        if(this.mWidgetsCount > 0) {
            c c0 = this.mParent == null ? null : ((n0.g)this.mParent).getMeasurer();
            if(c0 == null) {
                this.setMeasure(0, 0);
                this.Z = false;
                return;
            }
            for(int v4 = 0; v4 < this.mWidgetsCount; ++v4) {
                f f0 = this.mWidgets[v4];
                if(f0 != null && !(f0 instanceof k)) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = f0.getDimensionBehaviour(0);
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = f0.getDimensionBehaviour(1);
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if(constraintWidget$DimensionBehaviour0 != constraintWidget$DimensionBehaviour2 || f0.mMatchConstraintDefaultWidth == 1 || constraintWidget$DimensionBehaviour1 != constraintWidget$DimensionBehaviour2 || f0.mMatchConstraintDefaultHeight == 1) {
                        if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2) {
                            constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2) {
                            constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        this.c0.horizontalBehavior = constraintWidget$DimensionBehaviour0;
                        this.c0.verticalBehavior = constraintWidget$DimensionBehaviour1;
                        this.c0.horizontalDimension = f0.getWidth();
                        this.c0.verticalDimension = f0.getHeight();
                        ((androidx.constraintlayout.widget.f)c0).measure(f0, this.c0);
                        f0.setWidth(this.c0.measuredWidth);
                        f0.setHeight(this.c0.measuredHeight);
                        f0.setBaselineDistance(this.c0.measuredBaseline);
                    }
                }
            }
        }
        int v5 = this.getPaddingLeft();
        int v6 = this.getPaddingRight();
        int v7 = this.getPaddingTop();
        int v8 = this.getPaddingBottom();
        int v9 = 0;
        int v10 = 0;
        int v11 = v1 - v5 - v6;
        int v12 = this.w0;
        if(v12 == 1) {
            v11 = v3 - v7 - v8;
        }
        if(v12 == 0) {
            if(this.e0 == -1) {
                this.e0 = 0;
            }
            if(this.f0 == -1) {
                this.f0 = 0;
            }
        }
        else {
            if(this.e0 == -1) {
                this.e0 = 0;
            }
            if(this.f0 == -1) {
                this.f0 = 0;
            }
        }
        f[] arr_f = this.mWidgets;
        int v14 = 0;
        for(int v13 = 0; true; ++v13) {
            v15 = this.mWidgetsCount;
            if(v13 >= v15) {
                break;
            }
            if(this.mWidgets[v13].getVisibility() == 8) {
                ++v14;
            }
        }
        if(v14 > 0) {
            arr_f = new f[v15 - v14];
            v15 = 0;
            for(int v16 = 0; v16 < this.mWidgetsCount; ++v16) {
                f f1 = this.mWidgets[v16];
                if(f1.getVisibility() != 8) {
                    arr_f[v15] = f1;
                    ++v15;
                }
            }
        }
        f[] arr_f1 = arr_f;
        this.B0 = arr_f1;
        this.C0 = v15;
        int v17 = this.u0;
        ArrayList arrayList0 = this.x0;
        switch(v17) {
            case 0: {
                v18 = v5;
                int v45 = this.w0;
                if(v15 != 0) {
                    if(arrayList0.size() == 0) {
                        h7 = new h(this, v45, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                        arrayList0.add(h7);
                    }
                    else {
                        h7 = (h)arrayList0.get(0);
                        h7.clear();
                        h7.setup(v45, this.mLeft, this.mTop, this.mRight, this.mBottom, this.getPaddingLeft(), this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom(), v11);
                    }
                    for(int v46 = 0; v46 < v15; ++v46) {
                        h7.add(arr_f1[v46]);
                    }
                    v9 = h7.getWidth();
                    v10 = h7.getHeight();
                }
                break;
            }
            case 1: {
                ArrayList arrayList4 = arrayList0;
                v18 = v5;
                int v47 = this.w0;
                if(v15 != 0) {
                    arrayList4.clear();
                    h h8 = new h(this, v47, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                    arrayList4.add(h8);
                    if(v47 == 0) {
                        v48 = 0;
                        int v49 = 0;
                        int v50 = 0;
                        while(v50 < v15) {
                            f f5 = arr_f1[v50];
                            int v51 = this.m(f5, v11);
                            if(f5.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                ++v48;
                            }
                            if(((v49 == v11 || this.q0 + v49 + v51 > v11) && h8.b != null || v50 <= 0 || (this.v0 <= 0 || v50 % this.v0 != 0) ? (v49 == v11 || this.q0 + v49 + v51 > v11) && h8.b != null : true)) {
                                f6 = f5;
                                h8 = new h(this, 0, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                                h8.setStartIndex(v50);
                                arrayList4.add(h8);
                            }
                            else {
                                f6 = f5;
                                if(v50 > 0) {
                                    v49 = this.q0 + v51 + v49;
                                    goto label_263;
                                }
                            }
                            v49 = v51;
                        label_263:
                            h8.add(f6);
                            ++v50;
                        }
                        v52 = 0;
                    }
                    else {
                        v52 = v47;
                        v48 = 0;
                        int v53 = 0;
                        int v54 = 0;
                        while(v54 < v15) {
                            f f7 = arr_f1[v54];
                            int v55 = this.l(f7, v11);
                            if(f7.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                ++v48;
                            }
                            if(((v53 == v11 || this.r0 + v53 + v55 > v11) && h8.b != null || v54 <= 0 || (this.v0 <= 0 || v54 % this.v0 != 0) ? (v53 == v11 || this.r0 + v53 + v55 > v11) && h8.b != null : true)) {
                                h8 = new h(this, v52, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                                h8.setStartIndex(v54);
                                arrayList4.add(h8);
                            }
                            else if(v54 > 0) {
                                v53 = this.r0 + v55 + v53;
                                goto label_286;
                            }
                            v53 = v55;
                        label_286:
                            h8.add(f7);
                            ++v54;
                        }
                    }
                    int v56 = arrayList4.size();
                    d d6 = this.mLeft;
                    d d7 = this.mTop;
                    d d8 = this.mRight;
                    d d9 = this.mBottom;
                    int v57 = this.getPaddingLeft();
                    int v58 = this.getPaddingTop();
                    int v59 = this.getPaddingRight();
                    int v60 = this.getPaddingBottom();
                    if(v48 > 0 && (this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || this.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                        for(int v61 = 0; v61 < v56; ++v61) {
                            h h9 = (h)arrayList4.get(v61);
                            if(v52 == 0) {
                                h9.measureMatchConstraints(v11 - h9.getWidth());
                            }
                            else {
                                h9.measureMatchConstraints(v11 - h9.getHeight());
                            }
                        }
                    }
                    int v62 = 0;
                    int v63 = 0;
                    int v64 = 0;
                    while(v62 < v56) {
                        h h10 = (h)arrayList4.get(v62);
                        if(v52 == 0) {
                            if(v62 < v56 - 1) {
                                d9 = ((h)arrayList4.get(v62 + 1)).b.mTop;
                                arrayList5 = arrayList4;
                                v60 = 0;
                            }
                            else {
                                d9 = this.mBottom;
                                v60 = this.getPaddingBottom();
                                arrayList5 = arrayList4;
                            }
                            d d10 = h10.b.mBottom;
                            h10.setup(0, d6, d7, d8, d9, v57, v58, v59, v60, v11);
                            int v65 = Math.max(v63, h10.getWidth());
                            int v66 = h10.getHeight() + v64;
                            if(v62 > 0) {
                                v66 += this.r0;
                            }
                            v67 = v56;
                            v63 = v65;
                            v64 = v66;
                            d7 = d10;
                            arrayList4 = arrayList5;
                            v58 = 0;
                        }
                        else {
                            if(v62 < v56 - 1) {
                                d8 = ((h)arrayList4.get(v62 + 1)).b.mLeft;
                                v67 = v56;
                                v59 = 0;
                            }
                            else {
                                d8 = this.mRight;
                                v59 = this.getPaddingRight();
                                v67 = v56;
                            }
                            d d11 = h10.b.mRight;
                            h10.setup(v52, d6, d7, d8, d9, v57, v58, v59, v60, v11);
                            int v68 = h10.getWidth() + v63;
                            int v69 = Math.max(v64, h10.getHeight());
                            if(v62 > 0) {
                                v68 += this.q0;
                            }
                            v63 = v68;
                            v64 = v69;
                            v57 = 0;
                            d6 = d11;
                        }
                        ++v62;
                        v56 = v67;
                    }
                    v9 = v63;
                    v10 = v64;
                }
                break;
            }
            case 2: {
                v18 = v5;
                int v70 = this.w0;
                if(v70 == 0) {
                    int v71 = this.v0;
                    if(v71 <= 0) {
                        int v73 = 0;
                        v74 = 0;
                        for(int v72 = 0; v72 < v15; ++v72) {
                            if(v72 > 0) {
                                v73 += this.q0;
                            }
                            f f8 = arr_f1[v72];
                            if(f8 != null) {
                                int v75 = this.m(f8, v11) + v73;
                                if(v75 > v11) {
                                    break;
                                }
                                ++v74;
                                v73 = v75;
                            }
                        }
                    }
                    else {
                        v74 = v71;
                    }
                    v76 = 0;
                }
                else {
                    v76 = this.v0;
                    if(v76 <= 0) {
                        int v78 = 0;
                        int v79 = 0;
                        for(int v77 = 0; v77 < v15; ++v77) {
                            if(v77 > 0) {
                                v78 += this.r0;
                            }
                            f f9 = arr_f1[v77];
                            if(f9 != null) {
                                int v80 = this.l(f9, v11) + v78;
                                if(v80 > v11) {
                                    break;
                                }
                                ++v79;
                                v78 = v80;
                            }
                        }
                        v76 = v79;
                    }
                    v74 = 0;
                }
                if(this.A0 == null) {
                    this.A0 = new int[2];
                }
                boolean z = v76 == 0 && v70 == 1 || v74 == 0 && v70 == 0;
                while(!z) {
                    if(v70 == 0) {
                        v76 = (int)Math.ceil(((float)v15) / ((float)v74));
                    }
                    else {
                        v74 = (int)Math.ceil(((float)v15) / ((float)v76));
                    }
                    f[] arr_f3 = this.z0;
                    if(arr_f3 == null || arr_f3.length < v74) {
                        this.z0 = new f[v74];
                    }
                    else {
                        Arrays.fill(arr_f3, null);
                    }
                    f[] arr_f4 = this.y0;
                    if(arr_f4 == null || arr_f4.length < v76) {
                        this.y0 = new f[v76];
                    }
                    else {
                        Arrays.fill(arr_f4, null);
                    }
                    for(int v81 = 0; v81 < v74; ++v81) {
                        for(int v82 = 0; v82 < v76; ++v82) {
                            int v83 = v70 == 1 ? v81 * v76 + v82 : v82 * v74 + v81;
                            if(v83 < arr_f1.length) {
                                f f10 = arr_f1[v83];
                                if(f10 != null) {
                                    int v84 = this.m(f10, v11);
                                    f f11 = this.z0[v81];
                                    if(f11 == null || f11.getWidth() < v84) {
                                        this.z0[v81] = f10;
                                    }
                                    int v85 = this.l(f10, v11);
                                    f f12 = this.y0[v82];
                                    if(f12 == null || f12.getHeight() < v85) {
                                        this.y0[v82] = f10;
                                    }
                                }
                            }
                        }
                    }
                    int v87 = 0;
                    for(int v86 = 0; v86 < v74; ++v86) {
                        f f13 = this.z0[v86];
                        if(f13 != null) {
                            if(v86 > 0) {
                                v87 += this.q0;
                            }
                            v87 = this.m(f13, v11) + v87;
                        }
                    }
                    int v89 = 0;
                    for(int v88 = 0; v88 < v76; ++v88) {
                        f f14 = this.y0[v88];
                        if(f14 != null) {
                            if(v88 > 0) {
                                v89 += this.r0;
                            }
                            v89 = this.l(f14, v11) + v89;
                        }
                    }
                    v9 = v87;
                    v10 = v89;
                    if(v70 != 0) {
                        if(v89 > v11 && v76 > 1) {
                            --v76;
                            continue;
                        }
                    }
                    else if(v87 > v11 && v74 > 1) {
                        --v74;
                        continue;
                    }
                    z = true;
                }
                int[] arr_v = this.A0;
                arr_v[0] = v74;
                arr_v[1] = v76;
                break;
            }
            default: {
                if(v17 == 3) {
                    int v19 = this.w0;
                    if(v15 == 0) {
                        v18 = v5;
                    }
                    else {
                        arrayList0.clear();
                        ArrayList arrayList1 = arrayList0;
                        h h0 = new h(this, v19, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                        arrayList1.add(h0);
                        if(v19 == 0) {
                            h h1 = h0;
                            int v20 = 0;
                            v21 = 0;
                            int v22 = 0;
                            int v23 = 0;
                            while(v23 < v15) {
                                ++v20;
                                f f2 = arr_f1[v23];
                                int v24 = this.m(f2, v11);
                                if(f2.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                    ++v21;
                                }
                                if(((v22 == v11 || this.q0 + v22 + v24 > v11) && h1.b != null || v23 <= 0 || (this.v0 <= 0 || v20 <= this.v0) ? (v22 == v11 || this.q0 + v22 + v24 > v11) && h1.b != null : true)) {
                                    v25 = v5;
                                    f3 = f2;
                                    h h2 = new h(this, 0, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                                    h2.setStartIndex(v23);
                                    arrayList1.add(h2);
                                    h1 = h2;
                                    v22 = v24;
                                    v20 = 1;
                                }
                                else {
                                    v25 = v5;
                                    f3 = f2;
                                    v22 = v23 <= 0 ? v24 : this.q0 + v24 + v22;
                                }
                                h1.add(f3);
                                ++v23;
                                v5 = v25;
                            }
                            v18 = v5;
                        }
                        else {
                            v18 = v5;
                            h h3 = h0;
                            int v26 = 0;
                            v21 = 0;
                            int v27 = 0;
                            int v28 = 0;
                            while(v28 < v15) {
                                ++v26;
                                f f4 = arr_f1[v28];
                                int v29 = this.l(f4, v11);
                                if(f4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                    ++v21;
                                }
                                if(((v27 == v11 || this.r0 + v27 + v29 > v11) && h3.b != null || v28 <= 0 || (this.v0 <= 0 || v26 <= this.v0) ? (v27 == v11 || this.r0 + v27 + v29 > v11) && h3.b != null : true)) {
                                    arr_f2 = arr_f1;
                                    h h4 = new h(this, v19, this.mLeft, this.mTop, this.mRight, this.mBottom, v11);
                                    h4.setStartIndex(v28);
                                    arrayList1.add(h4);
                                    h3 = h4;
                                    v27 = v29;
                                    v26 = 1;
                                }
                                else {
                                    arr_f2 = arr_f1;
                                    v27 = v28 <= 0 ? v29 : this.r0 + v29 + v27;
                                }
                                h3.add(f4);
                                ++v28;
                                arr_f1 = arr_f2;
                            }
                        }
                        int v30 = arrayList1.size();
                        d d0 = this.mLeft;
                        d d1 = this.mTop;
                        d d2 = this.mRight;
                        d d3 = this.mBottom;
                        int v31 = this.getPaddingLeft();
                        int v32 = this.getPaddingTop();
                        int v33 = this.getPaddingRight();
                        int v34 = this.getPaddingBottom();
                        if(v21 > 0 && (this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || this.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                            for(int v35 = 0; v35 < v30; ++v35) {
                                h h5 = (h)arrayList1.get(v35);
                                if(v19 == 0) {
                                    h5.measureMatchConstraints(v11 - h5.getWidth());
                                }
                                else {
                                    h5.measureMatchConstraints(v11 - h5.getHeight());
                                }
                            }
                        }
                        int v36 = 0;
                        int v37 = 0;
                        int v38 = 0;
                        while(v36 < v30) {
                            h h6 = (h)arrayList1.get(v36);
                            if(v19 == 0) {
                                if(v36 < v30 - 1) {
                                    d3 = ((h)arrayList1.get(v36 + 1)).b.mTop;
                                    arrayList2 = arrayList1;
                                    v34 = 0;
                                }
                                else {
                                    d3 = this.mBottom;
                                    v34 = this.getPaddingBottom();
                                    arrayList2 = arrayList1;
                                }
                                d d4 = h6.b.mBottom;
                                h6.setup(0, d0, d1, d2, d3, v31, v32, v33, v34, v11);
                                int v39 = Math.max(v37, h6.getWidth());
                                int v40 = h6.getHeight() + v38;
                                if(v36 > 0) {
                                    v40 += this.r0;
                                }
                                v41 = v30;
                                v37 = v39;
                                v38 = v40;
                                d1 = d4;
                                v32 = 0;
                                v42 = v33;
                                arrayList3 = arrayList2;
                            }
                            else {
                                if(v36 < v30 - 1) {
                                    arrayList3 = arrayList1;
                                    d2 = ((h)arrayList3.get(v36 + 1)).b.mLeft;
                                    v41 = v30;
                                    v42 = 0;
                                }
                                else {
                                    arrayList3 = arrayList1;
                                    d2 = this.mRight;
                                    v42 = this.getPaddingRight();
                                    v41 = v30;
                                }
                                d d5 = h6.b.mRight;
                                h6.setup(v19, d0, d1, d2, d3, v31, v32, v42, v34, v11);
                                int v43 = h6.getWidth() + v37;
                                int v44 = Math.max(v38, h6.getHeight());
                                if(v36 > 0) {
                                    v43 += this.q0;
                                }
                                v37 = v43;
                                v38 = v44;
                                v31 = 0;
                                d0 = d5;
                            }
                            ++v36;
                            v30 = v41;
                            arrayList1 = arrayList3;
                            v33 = v42;
                        }
                        v9 = v37;
                        v10 = v38;
                    }
                }
                else {
                    v18 = v5;
                }
            }
        }
        int v90 = v9 + v18 + v6;
        int v91 = v10 + v7 + v8;
        if(v == 0x40000000) {
            v90 = v1;
        }
        else if(v == 0x80000000) {
            v90 = Math.min(v90, v1);
        }
        else if(v != 0) {
            v90 = 0;
        }
        if(v2 == 0x40000000) {
            v91 = v3;
        }
        else if(v2 == 0x80000000) {
            v91 = Math.min(v91, v3);
        }
        else if(v2 != 0) {
            v91 = 0;
        }
        this.setMeasure(v90, v91);
        this.setWidth(v90);
        this.setHeight(v91);
        this.Z = this.mWidgetsCount > 0;
    }

    public void setFirstHorizontalBias(float f) {
        this.m0 = f;
    }

    public void setFirstHorizontalStyle(int v) {
        this.g0 = v;
    }

    public void setFirstVerticalBias(float f) {
        this.n0 = f;
    }

    public void setFirstVerticalStyle(int v) {
        this.h0 = v;
    }

    public void setHorizontalAlign(int v) {
        this.s0 = v;
    }

    public void setHorizontalBias(float f) {
        this.k0 = f;
    }

    public void setHorizontalGap(int v) {
        this.q0 = v;
    }

    public void setHorizontalStyle(int v) {
        this.e0 = v;
    }

    public void setLastHorizontalBias(float f) {
        this.o0 = f;
    }

    public void setLastHorizontalStyle(int v) {
        this.i0 = v;
    }

    public void setLastVerticalBias(float f) {
        this.p0 = f;
    }

    public void setLastVerticalStyle(int v) {
        this.j0 = v;
    }

    public void setMaxElementsWrap(int v) {
        this.v0 = v;
    }

    public void setOrientation(int v) {
        this.w0 = v;
    }

    public void setVerticalAlign(int v) {
        this.t0 = v;
    }

    public void setVerticalBias(float f) {
        this.l0 = f;
    }

    public void setVerticalGap(int v) {
        this.r0 = v;
    }

    public void setVerticalStyle(int v) {
        this.f0 = v;
    }

    public void setWrapMode(int v) {
        this.u0 = v;
    }
}

