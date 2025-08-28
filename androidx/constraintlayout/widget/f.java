package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.c;
import j0.h;
import n0.g;
import n0.n;
import n0.p;

public final class f implements c {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final ConstraintLayout h;

    public f(ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1) {
        super();
        this.h = constraintLayout0;
        this.a = constraintLayout1;
    }

    public static boolean a(int v, int v1, int v2) {
        if(v == v1) {
            return true;
        }
        int v3 = View.MeasureSpec.getMode(v);
        return View.MeasureSpec.getMode(v1) == 0x40000000 && (v3 == 0x80000000 || v3 == 0) && v2 == View.MeasureSpec.getSize(v1);
    }

    public void captureLayoutInfo(int v, int v1, int v2, int v3, int v4, int v5) {
        this.b = v2;
        this.c = v3;
        this.d = v4;
        this.e = v5;
        this.f = v;
        this.g = v1;
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.c
    public final void didMeasures() {
        ConstraintLayout constraintLayout0 = this.a;
        int v = constraintLayout0.getChildCount();
        for(int v2 = 0; v2 < v; ++v2) {
            View view0 = constraintLayout0.getChildAt(v2);
            if(view0 instanceof v) {
                ((v)view0).updatePostMeasure(constraintLayout0);
            }
        }
        int v3 = constraintLayout0.mConstraintHelpers.size();
        if(v3 > 0) {
            for(int v1 = 0; v1 < v3; ++v1) {
                ((b)constraintLayout0.mConstraintHelpers.get(v1)).updatePostMeasure(constraintLayout0);
            }
        }
    }

    @Override  // androidx.constraintlayout.core.widgets.analyzer.c
    @SuppressLint({"WrongCall"})
    public final void measure(n0.f f0, androidx.constraintlayout.core.widgets.analyzer.b b0) {
        int v10;
        int v9;
        int v8;
        int v15;
        int v7;
        int v5;
        long v;
        if(f0 == null) {
            return;
        }
        if(f0.getVisibility() == 8 && !f0.isInPlaceholder()) {
            b0.measuredWidth = 0;
            b0.measuredHeight = 0;
            b0.measuredBaseline = 0;
            return;
        }
        if(f0.getParent() == null) {
            return;
        }
        ConstraintLayout constraintLayout0 = this.h;
        if(constraintLayout0.mMetrics == null) {
            v = 0L;
        }
        else {
            h h0 = constraintLayout0.mMetrics;
            ++h0.mNumberOfMeasures;
            v = System.nanoTime();
        }
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = b0.horizontalBehavior;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = b0.verticalBehavior;
        int v1 = b0.horizontalDimension;
        int v2 = b0.verticalDimension;
        int v3 = this.b + this.c;
        int v4 = this.d;
        View view0 = (View)f0.getCompanionWidget();
        int[] arr_v = androidx.constraintlayout.widget.c.a;
        switch(arr_v[constraintWidget$DimensionBehaviour0.ordinal()]) {
            case 1: {
                v5 = View.MeasureSpec.makeMeasureSpec(v1, 0x40000000);
                break;
            }
            case 2: {
                v5 = ViewGroup.getChildMeasureSpec(this.f, v4, -2);
                break;
            }
            case 3: {
                v5 = ViewGroup.getChildMeasureSpec(this.f, f0.getHorizontalMargin() + v4, -1);
                break;
            }
            case 4: {
                int v6 = ViewGroup.getChildMeasureSpec(this.f, v4, -2);
                boolean z = f0.mMatchConstraintDefaultWidth == 1;
                if(b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.TRY_GIVEN_DIMENSIONS || b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.USE_GIVEN_DIMENSIONS) {
                    boolean z1 = view0.getMeasuredHeight() == f0.getHeight();
                    v5 = b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.USE_GIVEN_DIMENSIONS || !z || z1 || view0 instanceof v || f0.isResolvedHorizontally() ? View.MeasureSpec.makeMeasureSpec(f0.getWidth(), 0x40000000) : v6;
                }
                else {
                    v5 = v6;
                }
                break;
            }
            default: {
                v5 = 0;
            }
        }
        switch(arr_v[constraintWidget$DimensionBehaviour1.ordinal()]) {
            case 1: {
                v7 = View.MeasureSpec.makeMeasureSpec(v2, 0x40000000);
                break;
            }
            case 2: {
                v7 = ViewGroup.getChildMeasureSpec(this.g, v3, -2);
                break;
            }
            case 3: {
                v7 = ViewGroup.getChildMeasureSpec(this.g, f0.getVerticalMargin() + v3, -1);
                break;
            }
            case 4: {
                v7 = ViewGroup.getChildMeasureSpec(this.g, v3, -2);
                boolean z2 = f0.mMatchConstraintDefaultHeight == 1;
                if(b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.TRY_GIVEN_DIMENSIONS || b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.USE_GIVEN_DIMENSIONS) {
                    boolean z3 = view0.getMeasuredWidth() == f0.getWidth();
                    if(b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.USE_GIVEN_DIMENSIONS || !z2 || z3 || view0 instanceof v || f0.isResolvedVertically()) {
                        v7 = View.MeasureSpec.makeMeasureSpec(f0.getHeight(), 0x40000000);
                    }
                }
                break;
            }
            default: {
                v7 = 0;
            }
        }
        g g0 = (g)f0.getParent();
        if(g0 != null && n.enabled(constraintLayout0.mOptimizationLevel, 0x100) && view0.getMeasuredWidth() == f0.getWidth() && view0.getMeasuredWidth() < g0.getWidth() && view0.getMeasuredHeight() == f0.getHeight() && view0.getMeasuredHeight() < g0.getHeight() && view0.getBaseline() == f0.getBaselineDistance() && !f0.isMeasureRequested() && f.a(f0.getLastHorizontalMeasureSpec(), v5, f0.getWidth()) && f.a(f0.getLastVerticalMeasureSpec(), v7, f0.getHeight())) {
            b0.measuredWidth = f0.getWidth();
            b0.measuredHeight = f0.getHeight();
            b0.measuredBaseline = f0.getBaselineDistance();
            return;
        }
        boolean z4 = constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z5 = constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z6 = constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z7 = constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.FIXED;
        boolean z8 = z4 && f0.mDimensionRatio > 0.0f;
        boolean z9 = z5 && f0.mDimensionRatio > 0.0f;
        if(view0 == null) {
            return;
        }
        e e0 = (e)view0.getLayoutParams();
        if(b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.TRY_GIVEN_DIMENSIONS || b0.measureStrategy == androidx.constraintlayout.core.widgets.analyzer.b.USE_GIVEN_DIMENSIONS || !z4 || f0.mMatchConstraintDefaultWidth != 0 || !z5 || f0.mMatchConstraintDefaultHeight != 0) {
            if(!(view0 instanceof D) || !(f0 instanceof p)) {
                view0.measure(v5, v7);
            }
            else {
                ((D)view0).onMeasure(((p)f0), v5, v7);
            }
            f0.setLastMeasureSpec(v5, v7);
            int v11 = view0.getMeasuredWidth();
            int v12 = view0.getMeasuredHeight();
            v8 = view0.getBaseline();
            v9 = f0.mMatchConstraintMinWidth <= 0 ? v11 : Math.max(f0.mMatchConstraintMinWidth, v11);
            int v13 = f0.mMatchConstraintMaxWidth;
            if(v13 > 0) {
                v9 = Math.min(v13, v9);
            }
            int v14 = f0.mMatchConstraintMinHeight;
            if(v14 > 0) {
                v10 = Math.max(v14, v12);
                v15 = v5;
            }
            else {
                v15 = v5;
                v10 = v12;
            }
            int v16 = f0.mMatchConstraintMaxHeight;
            if(v16 > 0) {
                v10 = Math.min(v16, v10);
            }
            if(!n.enabled(constraintLayout0.mOptimizationLevel, 1)) {
                if(z8 && z6) {
                    v9 = (int)(((float)v10) * f0.mDimensionRatio + 0.5f);
                }
                else if(z9 && z7) {
                    v10 = (int)(((float)v9) / f0.mDimensionRatio + 0.5f);
                }
            }
            if(v11 != v9 || v12 != v10) {
                int v17 = v11 == v9 ? v15 : View.MeasureSpec.makeMeasureSpec(v9, 0x40000000);
                int v18 = v12 == v10 ? v7 : View.MeasureSpec.makeMeasureSpec(v10, 0x40000000);
                view0.measure(v17, v18);
                f0.setLastMeasureSpec(v17, v18);
                v9 = view0.getMeasuredWidth();
                v10 = view0.getMeasuredHeight();
                v8 = view0.getBaseline();
            }
        }
        else {
            v8 = 0;
            v9 = 0;
            v10 = 0;
        }
        boolean z10 = v8 != -1;
        b0.measuredNeedsSolverPass = v9 != b0.horizontalDimension || v10 != b0.verticalDimension;
        if(e0.mNeedsBaseline) {
            z10 = true;
        }
        if(z10 && v8 != -1 && f0.getBaselineDistance() != v8) {
            b0.measuredNeedsSolverPass = true;
        }
        b0.measuredWidth = v9;
        b0.measuredHeight = v10;
        b0.measuredHasBaseline = z10;
        b0.measuredBaseline = v8;
        if(constraintLayout0.mMetrics != null) {
            h h1 = constraintLayout0.mMetrics;
            h1.measuresWidgetsDuration = System.nanoTime() - v + h1.measuresWidgetsDuration;
        }
    }
}

