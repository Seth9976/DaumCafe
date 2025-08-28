package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import n0.d;
import n0.f;
import n0.l;

public final class o extends v {
    public static final int[] g;

    static {
        o.g = new int[2];
    }

    public o(f f0) {
        super(f0);
        this.start.b = DependencyNode.Type.LEFT;
        this.end.b = DependencyNode.Type.RIGHT;
        this.orientation = 0;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void applyToWidget() {
        h h0 = this.start;
        if(h0.resolved) {
            this.a.setX(h0.value);
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void c() {
        f f0 = this.a;
        i i0 = this.d;
        if(f0.measured) {
            i0.resolve(f0.getWidth());
        }
        if(i0.resolved) {
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if(this.c == constraintWidget$DimensionBehaviour2) {
                f f2 = this.a.getParent();
                if(f2 != null && (f2.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || f2.getHorizontalDimensionBehaviour() == constraintWidget$DimensionBehaviour2)) {
                    v.a(this.start, f2.mHorizontalRun.start, this.a.mLeft.getMargin());
                    v.a(this.end, f2.mHorizontalRun.end, -this.a.mRight.getMargin());
                    return;
                }
            }
        }
        else {
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = this.a.getHorizontalDimensionBehaviour();
            this.c = constraintWidget$DimensionBehaviour0;
            if(constraintWidget$DimensionBehaviour0 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour1) {
                    f f1 = this.a.getParent();
                    if(f1 != null && (f1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || f1.getHorizontalDimensionBehaviour() == constraintWidget$DimensionBehaviour1)) {
                        int v = f1.getWidth();
                        int v1 = this.a.mLeft.getMargin();
                        int v2 = this.a.mRight.getMargin();
                        v.a(this.start, f1.mHorizontalRun.start, this.a.mLeft.getMargin());
                        v.a(this.end, f1.mHorizontalRun.end, -this.a.mRight.getMargin());
                        i0.resolve(v - v1 - v2);
                        return;
                    }
                }
                if(this.c == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i0.resolve(this.a.getWidth());
                }
            }
        }
        if(i0.resolved) {
            f f3 = this.a;
            if(f3.measured) {
                d[] arr_d = f3.mListAnchors;
                d d0 = arr_d[0];
                d d1 = d0.mTarget;
                if(d1 != null && arr_d[1].mTarget != null) {
                    if(f3.isInHorizontalChain()) {
                        this.start.c = this.a.mListAnchors[0].getMargin();
                        this.end.c = -this.a.mListAnchors[1].getMargin();
                        return;
                    }
                    h h0 = v.f(this.a.mListAnchors[0]);
                    if(h0 != null) {
                        v.a(this.start, h0, this.a.mListAnchors[0].getMargin());
                    }
                    h h1 = v.f(this.a.mListAnchors[1]);
                    if(h1 != null) {
                        v.a(this.end, h1, -this.a.mListAnchors[1].getMargin());
                    }
                    this.start.delegateToWidgetRun = true;
                    this.end.delegateToWidgetRun = true;
                    return;
                }
                if(d1 == null) {
                    d d2 = arr_d[1];
                    if(d2.mTarget != null) {
                        h h3 = v.f(d2);
                        if(h3 != null) {
                            v.a(this.end, h3, -this.a.mListAnchors[1].getMargin());
                            v.a(this.start, this.end, -i0.value);
                        }
                    }
                    else if(!(f3 instanceof l) && f3.getParent() != null && this.a.getAnchor(ConstraintAnchor.Type.CENTER).mTarget == null) {
                        v.a(this.start, this.a.getParent().mHorizontalRun.start, this.a.getX());
                        v.a(this.end, this.start, i0.value);
                    }
                }
                else {
                    h h2 = v.f(d0);
                    if(h2 != null) {
                        v.a(this.start, h2, this.a.mListAnchors[0].getMargin());
                        v.a(this.end, this.start, i0.value);
                    }
                }
            }
            else {
                goto label_66;
            }
        }
        else {
        label_66:
            if(this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                f f4 = this.a;
                switch(f4.mMatchConstraintDefaultWidth) {
                    case 2: {
                        f f5 = f4.getParent();
                        if(f5 != null) {
                            i i1 = f5.mVerticalRun.d;
                            i0.g.add(i1);
                            i1.f.add(i0);
                            i0.delegateToWidgetRun = true;
                            i0.f.add(this.start);
                            i0.f.add(this.end);
                        }
                        break;
                    }
                    case 3: {
                        if(f4.mMatchConstraintDefaultHeight == 3) {
                            this.start.updateDelegate = this;
                            this.end.updateDelegate = this;
                            f4.mVerticalRun.start.updateDelegate = this;
                            f4.mVerticalRun.end.updateDelegate = this;
                            i0.updateDelegate = this;
                            if(f4.isInVerticalChain()) {
                                i0.g.add(this.a.mVerticalRun.d);
                                this.a.mVerticalRun.d.f.add(i0);
                                this.a.mVerticalRun.d.updateDelegate = this;
                                i0.g.add(this.a.mVerticalRun.start);
                                i0.g.add(this.a.mVerticalRun.end);
                                this.a.mVerticalRun.start.f.add(i0);
                                this.a.mVerticalRun.end.f.add(i0);
                            }
                            else if(this.a.isInHorizontalChain()) {
                                this.a.mVerticalRun.d.g.add(i0);
                                i0.f.add(this.a.mVerticalRun.d);
                            }
                            else {
                                this.a.mVerticalRun.d.g.add(i0);
                            }
                        }
                        else {
                            i i2 = f4.mVerticalRun.d;
                            i0.g.add(i2);
                            i2.f.add(i0);
                            this.a.mVerticalRun.start.f.add(i0);
                            this.a.mVerticalRun.end.f.add(i0);
                            i0.delegateToWidgetRun = true;
                            i0.f.add(this.start);
                            i0.f.add(this.end);
                            this.start.g.add(i0);
                            this.end.g.add(i0);
                        }
                    }
                }
            }
            f f6 = this.a;
            d[] arr_d1 = f6.mListAnchors;
            d d3 = arr_d1[0];
            d d4 = d3.mTarget;
            if(d4 != null && arr_d1[1].mTarget != null) {
                if(f6.isInHorizontalChain()) {
                    this.start.c = this.a.mListAnchors[0].getMargin();
                    this.end.c = -this.a.mListAnchors[1].getMargin();
                    return;
                }
                h h4 = v.f(this.a.mListAnchors[0]);
                h h5 = v.f(this.a.mListAnchors[1]);
                if(h4 != null) {
                    h4.addDependency(this);
                }
                if(h5 != null) {
                    h5.addDependency(this);
                }
                this.f = WidgetRun.RunType.CENTER;
                return;
            }
            if(d4 == null) {
                d d5 = arr_d1[1];
                if(d5.mTarget != null) {
                    h h7 = v.f(d5);
                    if(h7 != null) {
                        v.a(this.end, h7, -this.a.mListAnchors[1].getMargin());
                        this.b(this.start, this.end, -1, i0);
                    }
                }
                else if(!(f6 instanceof l) && f6.getParent() != null) {
                    v.a(this.start, this.a.getParent().mHorizontalRun.start, this.a.getX());
                    this.b(this.end, this.start, 1, i0);
                }
            }
            else {
                h h6 = v.f(d3);
                if(h6 != null) {
                    v.a(this.start, h6, this.a.mListAnchors[0].getMargin());
                    this.b(this.end, this.start, 1, i0);
                }
            }
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void d() {
        this.b = null;
        this.start.clear();
        this.end.clear();
        this.d.clear();
        this.e = false;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final boolean h() {
        return this.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.a.mMatchConstraintDefaultWidth == 0;
    }

    public static void j(int[] arr_v, int v, int v1, int v2, int v3, float f, int v4) {
        int v5 = v1 - v;
        int v6 = v3 - v2;
        switch(v4) {
            case -1: {
                int v7 = (int)(((float)v6) * f + 0.5f);
                int v8 = (int)(((float)v5) / f + 0.5f);
                if(v7 <= v5) {
                    arr_v[0] = v7;
                    arr_v[1] = v6;
                    return;
                }
                if(v8 <= v6) {
                    arr_v[0] = v5;
                    arr_v[1] = v8;
                }
                return;
            }
            case 0: {
                arr_v[0] = (int)(((float)v6) * f + 0.5f);
                arr_v[1] = v6;
                return;
            }
            case 1: {
                arr_v[0] = v5;
                arr_v[1] = (int)(((float)v5) * f + 0.5f);
            }
        }
    }

    public final void k() {
        this.e = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.d.resolved = false;
    }

    @Override
    public String toString() {
        return "HorizontalRun " + this.a.getDebugName();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void update(androidx.constraintlayout.core.widgets.analyzer.f f0) {
        int v;
        if(n.a[this.f.ordinal()] != 3) {
            i i0 = this.d;
            if(!i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                f f1 = this.a;
                switch(f1.mMatchConstraintDefaultWidth) {
                    case 2: {
                        f f2 = f1.getParent();
                        if(f2 != null) {
                            i i1 = f2.mHorizontalRun.d;
                            if(i1.resolved) {
                                i0.resolve(((int)(((float)i1.value) * this.a.mMatchConstraintPercentWidth + 0.5f)));
                            }
                        }
                        break;
                    }
                    case 3: {
                        if(f1.mMatchConstraintDefaultHeight == 0 || f1.mMatchConstraintDefaultHeight == 3) {
                            h h0 = f1.mVerticalRun.start;
                            h h1 = f1.mVerticalRun.end;
                            boolean z = f1.mLeft.mTarget != null;
                            boolean z1 = f1.mTop.mTarget != null;
                            boolean z2 = f1.mRight.mTarget != null;
                            boolean z3 = f1.mBottom.mTarget != null;
                            int v1 = f1.getDimensionRatioSide();
                            if(z && z1 && z2 && z3) {
                                float f3 = this.a.getDimensionRatio();
                                int[] arr_v = o.g;
                                if(h0.resolved && h1.resolved) {
                                    h h2 = this.start;
                                    if(h2.readyToSolve && this.end.readyToSolve) {
                                        o.j(arr_v, ((h)h2.g.get(0)).value + this.start.c, ((h)this.end.g.get(0)).value - this.end.c, h0.value + h0.c, h1.value - h1.c, f3, v1);
                                        i0.resolve(arr_v[0]);
                                        this.a.mVerticalRun.d.resolve(arr_v[1]);
                                    }
                                    return;
                                }
                                h h3 = this.start;
                                ArrayList arrayList0 = h0.g;
                                if(h3.resolved) {
                                    h h4 = this.end;
                                    if(h4.resolved) {
                                        if(h0.readyToSolve && h1.readyToSolve) {
                                            o.j(arr_v, h3.value + h3.c, h4.value - h4.c, ((h)arrayList0.get(0)).value + h0.c, ((h)h1.g.get(0)).value - h1.c, f3, v1);
                                            i0.resolve(arr_v[0]);
                                            this.a.mVerticalRun.d.resolve(arr_v[1]);
                                            goto label_51;
                                        }
                                        return;
                                    }
                                }
                            label_51:
                                h h5 = this.start;
                                if(h5.readyToSolve && this.end.readyToSolve && h0.readyToSolve && h1.readyToSolve) {
                                    o.j(arr_v, ((h)h5.g.get(0)).value + this.start.c, ((h)this.end.g.get(0)).value - this.end.c, ((h)arrayList0.get(0)).value + h0.c, ((h)h1.g.get(0)).value - h1.c, f3, v1);
                                    i0.resolve(arr_v[0]);
                                    this.a.mVerticalRun.d.resolve(arr_v[1]);
                                    break;
                                }
                                return;
                            }
                            else if(z && z2) {
                                if(!this.start.readyToSolve || !this.end.readyToSolve) {
                                    return;
                                }
                                float f4 = this.a.getDimensionRatio();
                                int v2 = ((h)this.start.g.get(0)).value + this.start.c;
                                int v3 = ((h)this.end.g.get(0)).value - this.end.c;
                                switch(v1) {
                                    case -1: 
                                    case 0: {
                                        int v4 = this.e(v3 - v2, 0);
                                        int v5 = (int)(((float)v4) * f4 + 0.5f);
                                        int v6 = this.e(v5, 1);
                                        if(v5 != v6) {
                                            v4 = (int)(((float)v6) / f4 + 0.5f);
                                        }
                                        i0.resolve(v4);
                                        this.a.mVerticalRun.d.resolve(v6);
                                        break;
                                    }
                                    case 1: {
                                        int v7 = this.e(v3 - v2, 0);
                                        int v8 = (int)(((float)v7) / f4 + 0.5f);
                                        int v9 = this.e(v8, 1);
                                        if(v8 != v9) {
                                            v7 = (int)(((float)v9) * f4 + 0.5f);
                                        }
                                        i0.resolve(v7);
                                        this.a.mVerticalRun.d.resolve(v9);
                                        break;
                                    }
                                }
                            }
                            else if(z1 && z3) {
                                if(!h0.readyToSolve || !h1.readyToSolve) {
                                    return;
                                }
                                float f5 = this.a.getDimensionRatio();
                                int v10 = ((h)h0.g.get(0)).value + h0.c;
                                int v11 = ((h)h1.g.get(0)).value - h1.c;
                                switch(v1) {
                                    case 0: {
                                        int v15 = this.e(v11 - v10, 1);
                                        int v16 = (int)(((float)v15) * f5 + 0.5f);
                                        int v17 = this.e(v16, 0);
                                        if(v16 != v17) {
                                            v15 = (int)(((float)v17) / f5 + 0.5f);
                                        }
                                        i0.resolve(v17);
                                        this.a.mVerticalRun.d.resolve(v15);
                                        break;
                                    }
                                    case -1: 
                                    case 1: {
                                        int v12 = this.e(v11 - v10, 1);
                                        int v13 = (int)(((float)v12) / f5 + 0.5f);
                                        int v14 = this.e(v13, 0);
                                        if(v13 != v14) {
                                            v12 = (int)(((float)v14) * f5 + 0.5f);
                                        }
                                        i0.resolve(v14);
                                        this.a.mVerticalRun.d.resolve(v12);
                                    }
                                }
                            }
                        }
                        else {
                            switch(f1.getDimensionRatioSide()) {
                                case -1: {
                                    v = (int)(this.a.getDimensionRatio() * ((float)this.a.mVerticalRun.d.value) + 0.5f);
                                    break;
                                }
                                case 0: {
                                    v = (int)(((float)this.a.mVerticalRun.d.value) / this.a.getDimensionRatio() + 0.5f);
                                    break;
                                }
                                case 1: {
                                    v = (int)(this.a.getDimensionRatio() * ((float)this.a.mVerticalRun.d.value) + 0.5f);
                                    break;
                                }
                                default: {
                                    v = 0;
                                }
                            }
                            i0.resolve(v);
                        }
                    }
                }
            }
            if(!this.start.readyToSolve || (!this.end.readyToSolve || this.start.resolved && this.end.resolved && i0.resolved)) {
                return;
            }
            if(!i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (this.a.mMatchConstraintDefaultWidth == 0 && !this.a.isInHorizontalChain())) {
                h h6 = (h)this.start.g.get(0);
                h h7 = (h)this.end.g.get(0);
                int v18 = h6.value + this.start.c;
                int v19 = h7.value + this.end.c;
                this.start.resolve(v18);
                this.end.resolve(v19);
                i0.resolve(v19 - v18);
                return;
            }
            if(!i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.matchConstraintsType == 1 && this.start.g.size() > 0 && this.end.g.size() > 0) {
                h h8 = (h)this.start.g.get(0);
                int v20 = Math.min(((h)this.end.g.get(0)).value + this.end.c - (h8.value + this.start.c), i0.wrapValue);
                int v21 = this.a.mMatchConstraintMaxWidth;
                i0.resolve((v21 <= 0 ? Math.max(this.a.mMatchConstraintMinWidth, v20) : Math.min(v21, Math.max(this.a.mMatchConstraintMinWidth, v20))));
            }
            if(!i0.resolved) {
                return;
            }
            h h9 = (h)this.start.g.get(0);
            h h10 = (h)this.end.g.get(0);
            int v22 = h9.value + this.start.c;
            int v23 = h10.value + this.end.c;
            float f6 = this.a.getHorizontalBiasPercent();
            if(h9 == h10) {
                v22 = h9.value;
                v23 = h10.value;
                f6 = 0.5f;
            }
            this.start.resolve(((int)(((float)(v23 - v22 - i0.value)) * f6 + (((float)v22) + 0.5f))));
            this.end.resolve(this.start.value + i0.value);
            return;
        }
        this.i(this.a.mLeft, this.a.mRight, 0);
    }
}

