package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import n0.d;
import n0.f;
import n0.l;

public final class r extends v {
    public h baseline;
    public a g;

    public r(f f0) {
        super(f0);
        h h0 = new h(this);
        this.baseline = h0;
        this.g = null;
        this.start.b = DependencyNode.Type.TOP;
        this.end.b = DependencyNode.Type.BOTTOM;
        h0.b = DependencyNode.Type.BASELINE;
        this.orientation = 1;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void applyToWidget() {
        h h0 = this.start;
        if(h0.resolved) {
            this.a.setY(h0.value);
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void c() {
        f f0 = this.a;
        i i0 = this.d;
        if(f0.measured) {
            i0.resolve(f0.getHeight());
        }
        if(!i0.resolved) {
            this.c = this.a.getVerticalDimensionBehaviour();
            if(this.a.hasBaseline()) {
                this.g = new a(this);  // 初始化器: Landroidx/constraintlayout/core/widgets/analyzer/i;-><init>(Landroidx/constraintlayout/core/widgets/analyzer/v;)V
            }
            ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = this.c;
            if(constraintWidget$DimensionBehaviour0 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if(constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    f f1 = this.a.getParent();
                    if(f1 != null && f1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
                        int v = f1.getHeight();
                        int v1 = this.a.mTop.getMargin();
                        int v2 = this.a.mBottom.getMargin();
                        v.a(this.start, f1.mVerticalRun.start, this.a.mTop.getMargin());
                        v.a(this.end, f1.mVerticalRun.end, -this.a.mBottom.getMargin());
                        i0.resolve(v - v1 - v2);
                        return;
                    }
                }
                if(this.c == ConstraintWidget.DimensionBehaviour.FIXED) {
                    i0.resolve(this.a.getHeight());
                }
            }
        }
        else if(this.c == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            f f2 = this.a.getParent();
            if(f2 != null && f2.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
                v.a(this.start, f2.mVerticalRun.start, this.a.mTop.getMargin());
                v.a(this.end, f2.mVerticalRun.end, -this.a.mBottom.getMargin());
                return;
            }
        }
        boolean z = i0.resolved;
        if(z) {
            f f3 = this.a;
            if(f3.measured) {
                d[] arr_d = f3.mListAnchors;
                d d0 = arr_d[2];
                d d1 = d0.mTarget;
                if(d1 != null && arr_d[3].mTarget != null) {
                    if(f3.isInVerticalChain()) {
                        this.start.c = this.a.mListAnchors[2].getMargin();
                        this.end.c = -this.a.mListAnchors[3].getMargin();
                    }
                    else {
                        h h0 = v.f(this.a.mListAnchors[2]);
                        if(h0 != null) {
                            v.a(this.start, h0, this.a.mListAnchors[2].getMargin());
                        }
                        h h1 = v.f(this.a.mListAnchors[3]);
                        if(h1 != null) {
                            v.a(this.end, h1, -this.a.mListAnchors[3].getMargin());
                        }
                        this.start.delegateToWidgetRun = true;
                        this.end.delegateToWidgetRun = true;
                    }
                    if(this.a.hasBaseline()) {
                        v.a(this.baseline, this.start, this.a.getBaselineDistance());
                    }
                }
                else if(d1 != null) {
                    h h2 = v.f(d0);
                    if(h2 != null) {
                        v.a(this.start, h2, this.a.mListAnchors[2].getMargin());
                        v.a(this.end, this.start, i0.value);
                        if(this.a.hasBaseline()) {
                            v.a(this.baseline, this.start, this.a.getBaselineDistance());
                        }
                    }
                }
                else {
                    d d2 = arr_d[3];
                    if(d2.mTarget == null) {
                        d d3 = arr_d[4];
                        if(d3.mTarget != null) {
                            h h4 = v.f(d3);
                            if(h4 != null) {
                                v.a(this.baseline, h4, 0);
                                v.a(this.start, this.baseline, -this.a.getBaselineDistance());
                                v.a(this.end, this.start, i0.value);
                            }
                        }
                        else if(!(f3 instanceof l) && f3.getParent() != null && this.a.getAnchor(ConstraintAnchor.Type.CENTER).mTarget == null) {
                            v.a(this.start, this.a.getParent().mVerticalRun.start, this.a.getY());
                            v.a(this.end, this.start, i0.value);
                            if(this.a.hasBaseline()) {
                                v.a(this.baseline, this.start, this.a.getBaselineDistance());
                            }
                        }
                    }
                    else {
                        h h3 = v.f(d2);
                        if(h3 != null) {
                            v.a(this.end, h3, -this.a.mListAnchors[3].getMargin());
                            v.a(this.start, this.end, -i0.value);
                        }
                        if(this.a.hasBaseline()) {
                            v.a(this.baseline, this.start, this.a.getBaselineDistance());
                        }
                    }
                }
            }
            else {
                goto label_83;
            }
        }
        else {
        label_83:
            if(z || this.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                i0.addDependency(this);
            }
            else {
                f f4 = this.a;
                switch(f4.mMatchConstraintDefaultHeight) {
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
                        if(!f4.isInVerticalChain()) {
                            f f6 = this.a;
                            if(f6.mMatchConstraintDefaultWidth != 3) {
                                i i2 = f6.mHorizontalRun.d;
                                i0.g.add(i2);
                                i2.f.add(i0);
                                i0.delegateToWidgetRun = true;
                                i0.f.add(this.start);
                                i0.f.add(this.end);
                            }
                        }
                    }
                }
            }
            f f7 = this.a;
            d[] arr_d1 = f7.mListAnchors;
            d d4 = arr_d1[2];
            d d5 = d4.mTarget;
            if(d5 != null && arr_d1[3].mTarget != null) {
                if(f7.isInVerticalChain()) {
                    this.start.c = this.a.mListAnchors[2].getMargin();
                    this.end.c = -this.a.mListAnchors[3].getMargin();
                }
                else {
                    h h5 = v.f(this.a.mListAnchors[2]);
                    h h6 = v.f(this.a.mListAnchors[3]);
                    if(h5 != null) {
                        h5.addDependency(this);
                    }
                    if(h6 != null) {
                        h6.addDependency(this);
                    }
                    this.f = WidgetRun.RunType.CENTER;
                }
                if(this.a.hasBaseline()) {
                    this.b(this.baseline, this.start, 1, this.g);
                }
            }
            else if(d5 == null) {
                d d6 = arr_d1[3];
                if(d6.mTarget == null) {
                    d d7 = arr_d1[4];
                    if(d7.mTarget != null) {
                        h h9 = v.f(d7);
                        if(h9 != null) {
                            v.a(this.baseline, h9, 0);
                            this.b(this.start, this.baseline, -1, this.g);
                            this.b(this.end, this.start, 1, i0);
                        }
                    }
                    else if(!(f7 instanceof l) && f7.getParent() != null) {
                        v.a(this.start, this.a.getParent().mVerticalRun.start, this.a.getY());
                        this.b(this.end, this.start, 1, i0);
                        if(this.a.hasBaseline()) {
                            this.b(this.baseline, this.start, 1, this.g);
                        }
                        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if(this.c == constraintWidget$DimensionBehaviour2 && this.a.getDimensionRatio() > 0.0f) {
                            o o1 = this.a.mHorizontalRun;
                            if(o1.c == constraintWidget$DimensionBehaviour2) {
                                o1.d.f.add(i0);
                                i0.g.add(this.a.mHorizontalRun.d);
                                i0.updateDelegate = this;
                            }
                        }
                    }
                }
                else {
                    h h8 = v.f(d6);
                    if(h8 != null) {
                        v.a(this.end, h8, -this.a.mListAnchors[3].getMargin());
                        this.b(this.start, this.end, -1, i0);
                        if(this.a.hasBaseline()) {
                            this.b(this.baseline, this.start, 1, this.g);
                        }
                    }
                }
            }
            else {
                h h7 = v.f(d4);
                if(h7 != null) {
                    v.a(this.start, h7, this.a.mListAnchors[2].getMargin());
                    this.b(this.end, this.start, 1, i0);
                    if(this.a.hasBaseline()) {
                        this.b(this.baseline, this.start, 1, this.g);
                    }
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if(this.c == constraintWidget$DimensionBehaviour1 && this.a.getDimensionRatio() > 0.0f) {
                        o o0 = this.a.mHorizontalRun;
                        if(o0.c == constraintWidget$DimensionBehaviour1) {
                            o0.d.f.add(i0);
                            i0.g.add(this.a.mHorizontalRun.d);
                            i0.updateDelegate = this;
                        }
                    }
                }
            }
            if(i0.g.size() == 0) {
                i0.readyToSolve = true;
            }
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final void d() {
        this.b = null;
        this.start.clear();
        this.end.clear();
        this.baseline.clear();
        this.d.clear();
        this.e = false;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public final boolean h() {
        return this.c != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.a.mMatchConstraintDefaultHeight == 0;
    }

    public final void j() {
        this.e = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.baseline.clear();
        this.baseline.resolved = false;
        this.d.resolved = false;
    }

    @Override
    public String toString() {
        return "VerticalRun " + this.a.getDebugName();
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.v
    public void update(androidx.constraintlayout.core.widgets.analyzer.f f0) {
        int v;
        if(q.a[this.f.ordinal()] != 3) {
            i i0 = this.d;
            if(i0.readyToSolve && !i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                f f1 = this.a;
                switch(f1.mMatchConstraintDefaultHeight) {
                    case 2: {
                        f f2 = f1.getParent();
                        if(f2 != null) {
                            i i1 = f2.mVerticalRun.d;
                            if(i1.resolved) {
                                i0.resolve(((int)(((float)i1.value) * this.a.mMatchConstraintPercentHeight + 0.5f)));
                            }
                        }
                        break;
                    }
                    case 3: {
                        if(f1.mHorizontalRun.d.resolved) {
                            switch(f1.getDimensionRatioSide()) {
                                case -1: {
                                    v = (int)(((float)this.a.mHorizontalRun.d.value) / this.a.getDimensionRatio() + 0.5f);
                                    break;
                                }
                                case 0: {
                                    v = (int)(this.a.getDimensionRatio() * ((float)this.a.mHorizontalRun.d.value) + 0.5f);
                                    break;
                                }
                                case 1: {
                                    v = (int)(((float)this.a.mHorizontalRun.d.value) / this.a.getDimensionRatio() + 0.5f);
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
            if(!i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (this.a.mMatchConstraintDefaultWidth == 0 && !this.a.isInVerticalChain())) {
                h h0 = (h)this.start.g.get(0);
                h h1 = (h)this.end.g.get(0);
                int v1 = h0.value + this.start.c;
                int v2 = h1.value + this.end.c;
                this.start.resolve(v1);
                this.end.resolve(v2);
                i0.resolve(v2 - v1);
                return;
            }
            if(!i0.resolved && this.c == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.matchConstraintsType == 1 && this.start.g.size() > 0 && this.end.g.size() > 0) {
                h h2 = (h)this.start.g.get(0);
                int v3 = ((h)this.end.g.get(0)).value + this.end.c - (h2.value + this.start.c);
                int v4 = i0.wrapValue;
                if(v3 < v4) {
                    i0.resolve(v3);
                }
                else {
                    i0.resolve(v4);
                }
            }
            if(!i0.resolved) {
                return;
            }
            if(this.start.g.size() > 0 && this.end.g.size() > 0) {
                h h3 = (h)this.start.g.get(0);
                h h4 = (h)this.end.g.get(0);
                int v5 = h3.value + this.start.c;
                int v6 = h4.value + this.end.c;
                float f3 = this.a.getVerticalBiasPercent();
                if(h3 == h4) {
                    v5 = h3.value;
                    v6 = h4.value;
                    f3 = 0.5f;
                }
                this.start.resolve(((int)(((float)(v6 - v5 - i0.value)) * f3 + (((float)v5) + 0.5f))));
                this.end.resolve(this.start.value + i0.value);
            }
            return;
        }
        this.i(this.a.mTop, this.a.mBottom, 1);
    }
}

