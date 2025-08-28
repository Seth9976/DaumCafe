package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.b;
import androidx.constraintlayout.core.widgets.analyzer.c;
import java.util.HashSet;

public class p extends m {
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public boolean Z;
    public int a0;
    public int b0;
    public final b c0;
    public c d0;

    public p() {
        super();
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = false;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = new b();
        this.d0 = null;
    }

    public void applyRtl(boolean z) {
        int v = this.V;
        if(v > 0 || this.W > 0) {
            if(z) {
                this.X = this.W;
                this.Y = v;
                return;
            }
            this.X = v;
            this.Y = this.W;
        }
    }

    public void captureWidgets() {
        for(int v = 0; v < this.mWidgetsCount; ++v) {
            f f0 = this.mWidgets[v];
            if(f0 != null) {
                f0.setInVirtualLayout(true);
            }
        }
    }

    public boolean contains(HashSet hashSet0) {
        for(int v = 0; v < this.mWidgetsCount; ++v) {
            if(hashSet0.contains(this.mWidgets[v])) {
                return true;
            }
        }
        return false;
    }

    public int getMeasuredHeight() {
        return this.b0;
    }

    public int getMeasuredWidth() {
        return this.a0;
    }

    public int getPaddingBottom() {
        return this.U;
    }

    public int getPaddingLeft() {
        return this.X;
    }

    public int getPaddingRight() {
        return this.Y;
    }

    public int getPaddingTop() {
        return this.T;
    }

    public final void k(f f0, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0, int v, ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1, int v1) {
        while(this.d0 == null && this.getParent() != null) {
            this.d0 = ((g)this.getParent()).getMeasurer();
        }
        this.c0.horizontalBehavior = constraintWidget$DimensionBehaviour0;
        this.c0.verticalBehavior = constraintWidget$DimensionBehaviour1;
        this.c0.horizontalDimension = v;
        this.c0.verticalDimension = v1;
        ((androidx.constraintlayout.widget.f)this.d0).measure(f0, this.c0);
        f0.setWidth(this.c0.measuredWidth);
        f0.setHeight(this.c0.measuredHeight);
        f0.setHasBaseline(this.c0.measuredHasBaseline);
        f0.setBaselineDistance(this.c0.measuredBaseline);
    }

    public void measure(int v, int v1, int v2, int v3) {
    }

    public boolean needSolverPass() {
        return this.Z;
    }

    public void setMeasure(int v, int v1) {
        this.a0 = v;
        this.b0 = v1;
    }

    public void setPadding(int v) {
        this.T = v;
        this.U = v;
        this.V = v;
        this.W = v;
    }

    public void setPaddingBottom(int v) {
        this.U = v;
    }

    public void setPaddingEnd(int v) {
        this.W = v;
    }

    public void setPaddingLeft(int v) {
        this.X = v;
    }

    public void setPaddingRight(int v) {
        this.Y = v;
    }

    public void setPaddingStart(int v) {
        this.V = v;
        this.X = v;
        this.Y = v;
    }

    public void setPaddingTop(int v) {
        this.T = v;
    }

    @Override  // n0.m
    public void updateConstraints(g g0) {
        this.captureWidgets();
    }
}

