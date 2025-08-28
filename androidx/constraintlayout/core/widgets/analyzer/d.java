package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import j0.h;
import java.util.ArrayList;
import n0.a;
import n0.f;
import n0.g;
import n0.k;
import n0.l;
import n0.n;
import n0.p;

public final class d {
    public static final int AT_MOST = 0x80000000;
    public static final int EXACTLY = 0x40000000;
    public static final int FIXED = -3;
    public static final int MATCH_PARENT = -1;
    public static final int UNSPECIFIED = 0;
    public static final int WRAP_CONTENT = -2;
    public final ArrayList a;
    public final b b;
    public final g c;

    public d(g g0) {
        super();
        this.a = new ArrayList();
        this.b = new b();
        this.c = g0;
    }

    public final boolean a(int v, c c0, f f0) {
        b b0 = this.b;
        b0.horizontalBehavior = f0.getHorizontalDimensionBehaviour();
        b0.verticalBehavior = f0.getVerticalDimensionBehaviour();
        b0.horizontalDimension = f0.getWidth();
        b0.verticalDimension = f0.getHeight();
        b0.measuredNeedsSolverPass = false;
        b0.measureStrategy = v;
        boolean z = b0.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mDimensionRatio > 0.0f;
        if(b0.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mDimensionRatio > 0.0f && f0.mResolvedMatchConstraintDefault[0] == 4) {
            b0.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if(z && f0.mResolvedMatchConstraintDefault[1] == 4) {
            b0.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        ((androidx.constraintlayout.widget.f)c0).measure(f0, b0);
        f0.setWidth(b0.measuredWidth);
        f0.setHeight(b0.measuredHeight);
        f0.setHasBaseline(b0.measuredHasBaseline);
        f0.setBaselineDistance(b0.measuredBaseline);
        b0.measureStrategy = b.SELF_DIMENSIONS;
        return b0.measuredNeedsSolverPass;
    }

    public final void b(g g0, int v, int v1, int v2) {
        long v3 = g0.mMetrics == null ? 0L : System.nanoTime();
        g0.setMinWidth(0);
        g0.setMinHeight(0);
        g0.setWidth(v1);
        g0.setHeight(v2);
        g0.setMinWidth(g0.getMinWidth());
        g0.setMinHeight(g0.getMinHeight());
        this.c.setPass(v);
        this.c.layout();
        if(g0.mMetrics != null) {
            ++g0.mMetrics.mSolverPasses;
            g0.mMetrics.measuresLayoutDuration = System.nanoTime() - v3 + g0.mMetrics.measuresLayoutDuration;
        }
    }

    public long solverMeasure(g g0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) {
        int v47;
        int v39;
        ArrayList arrayList1;
        int v38;
        long v26;
        boolean z6;
        boolean z5;
        int v22;
        int v17;
        boolean z2;
        int v18;
        c c0 = g0.getMeasurer();
        int v9 = g0.mChildren.size();
        int v10 = g0.getWidth();
        int v11 = g0.getHeight();
        boolean z = n.enabled(v, 0x80);
        int v12 = z || n.enabled(v, 0x40) ? 1 : 0;
        if(v12 != 0) {
            int v13 = 0;
            while(v13 < v9) {
                f f0 = (f)g0.mChildren.get(v13);
                boolean z1 = f0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.getDimensionRatio() > 0.0f;
                if((!f0.isInHorizontalChain() || !z1) && ((!f0.isInVerticalChain() || !z1) && !(f0 instanceof p) && !f0.isInHorizontalChain() && !f0.isInVerticalChain())) {
                    ++v13;
                }
                else {
                    v12 = 0;
                    if(true) {
                        break;
                    }
                }
            }
        }
        if(v12 != 0) {
            h h0 = j0.g.sMetrics;
            if(h0 != null) {
                ++h0.measures;
            }
        }
        int v14 = v12 & ((v3 != 0x40000000 || v5 != 0x40000000) && !z ? 0 : 1);
        if(v14 == 0) {
            z2 = false;
            v17 = 0;
        }
        else {
            int v15 = Math.min(g0.getMaxWidth(), v4);
            int v16 = Math.min(g0.getMaxHeight(), v6);
            if(v3 == 0x40000000 && g0.getWidth() != v15) {
                g0.setWidth(v15);
                g0.invalidateGraph();
            }
            if(v5 == 0x40000000 && g0.getHeight() != v16) {
                g0.setHeight(v16);
                g0.invalidateGraph();
            }
            if(v3 != 0x40000000 || v5 != 0x40000000) {
                boolean z3 = g0.directMeasureSetup(z);
                if(v3 == 0x40000000) {
                    v18 = z3 & g0.directMeasureWithOrientation(z, 0);
                    v17 = 1;
                }
                else {
                    v18 = z3;
                    v17 = 0;
                }
                if(v5 == 0x40000000) {
                    z2 = g0.directMeasureWithOrientation(z, 1) & v18;
                    ++v17;
                }
                else {
                    z2 = v18;
                }
            }
            else {
                z2 = g0.directMeasure(z);
                v17 = 2;
            }
            if(z2) {
                g0.updateFromRuns(v3 == 0x40000000, v5 == 0x40000000);
            }
        }
        if(z2 && v17 == 2) {
            return g0.mMetrics == null ? 0L : System.nanoTime();
        }
        int v19 = g0.getOptimizationLevel();
        if(v9 > 0) {
            int v20 = g0.mChildren.size();
            boolean z4 = g0.optimizeFor(0x40);
            c c1 = g0.getMeasurer();
            int v21 = 0;
            while(v21 < v20) {
                f f1 = (f)g0.mChildren.get(v21);
                if(f1 instanceof k) {
                    v22 = v20;
                    z5 = z4;
                }
                else if(!(f1 instanceof a) && !f1.isInVirtualLayout() && (!z4 || (f1.mHorizontalRun == null || (f1.mVerticalRun == null || !f1.mHorizontalRun.d.resolved || !f1.mVerticalRun.d.resolved)))) {
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = f1.getDimensionBehaviour(0);
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = f1.getDimensionBehaviour(1);
                    ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    v22 = v20;
                    if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2) {
                        z5 = z4;
                        if(f1.mMatchConstraintDefaultWidth != 1 && constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2 && f1.mMatchConstraintDefaultHeight != 1) {
                            z6 = true;
                            goto label_74;
                        }
                    }
                    else {
                        z5 = z4;
                    }
                    z6 = false;
                label_74:
                    if(!z6 && g0.optimizeFor(1) && !(f1 instanceof p)) {
                        if(constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2 && f1.mMatchConstraintDefaultWidth == 0 && constraintWidget$DimensionBehaviour1 != constraintWidget$DimensionBehaviour2 && !f1.isInHorizontalChain()) {
                            z6 = true;
                        }
                        if(constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2 && f1.mMatchConstraintDefaultHeight == 0 && constraintWidget$DimensionBehaviour0 != constraintWidget$DimensionBehaviour2 && !f1.isInHorizontalChain()) {
                            z6 = true;
                        }
                        if((constraintWidget$DimensionBehaviour0 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour1 == constraintWidget$DimensionBehaviour2) && f1.mDimensionRatio > 0.0f) {
                            z6 = true;
                        }
                    }
                    if(!z6) {
                        this.a(b.SELF_DIMENSIONS, c1, f1);
                        h h1 = g0.mMetrics;
                        if(h1 != null) {
                            ++h1.measuredWidgets;
                        }
                    }
                }
                else {
                    v22 = v20;
                    z5 = z4;
                }
                ++v21;
                v20 = v22;
                z4 = z5;
            }
            ((androidx.constraintlayout.widget.f)c1).didMeasures();
        }
        long v23 = g0.mMetrics == null ? 0L : System.nanoTime();
        this.updateHierarchy(g0);
        ArrayList arrayList0 = this.a;
        int v24 = arrayList0.size();
        if(v9 > 0) {
            this.b(g0, 0, v10, v11);
        }
        if(v24 > 0) {
            boolean z7 = g0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z8 = g0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            int v25 = Math.max(g0.getWidth(), this.c.getMinWidth());
            v26 = v23;
            int v27 = Math.max(g0.getHeight(), this.c.getMinHeight());
            boolean z9 = false;
            for(int v28 = 0; v28 < v24; ++v28) {
                f f2 = (f)arrayList0.get(v28);
                if(f2 instanceof p) {
                    int v29 = f2.getWidth();
                    int v30 = f2.getHeight();
                    int v31 = z9 | this.a(b.TRY_GIVEN_DIMENSIONS, c0, f2);
                    h h2 = g0.mMetrics;
                    if(h2 != null) {
                        ++h2.measuredMatchWidgets;
                    }
                    int v32 = f2.getWidth();
                    int v33 = f2.getHeight();
                    if(v32 != v29) {
                        f2.setWidth(v32);
                        if(z7 && f2.getRight() > v25) {
                            int v34 = f2.getRight();
                            v25 = Math.max(v25, f2.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin() + v34);
                        }
                        v31 = 1;
                    }
                    if(v33 != v30) {
                        f2.setHeight(v33);
                        if(z8 && f2.getBottom() > v27) {
                            int v35 = f2.getBottom();
                            v27 = Math.max(v27, f2.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin() + v35);
                        }
                        v31 = 1;
                    }
                    z9 = ((p)f2).needSolverPass() | v31;
                }
            }
            int v36 = 0;
            while(v36 < 2) {
                int v37 = 0;
                while(v37 < v24) {
                    f f3 = (f)arrayList0.get(v37);
                    if((!(f3 instanceof l) || f3 instanceof p) && !(f3 instanceof k) && f3.getVisibility() != 8 && (v14 == 0 || !f3.mHorizontalRun.d.resolved || !f3.mVerticalRun.d.resolved) && !(f3 instanceof p)) {
                        int v40 = f3.getWidth();
                        int v41 = f3.getHeight();
                        int v42 = f3.getBaselineDistance();
                        v38 = v14;
                        z9 |= this.a((v36 == 1 ? b.USE_GIVEN_DIMENSIONS : b.TRY_GIVEN_DIMENSIONS), c0, f3);
                        h h3 = g0.mMetrics;
                        arrayList1 = arrayList0;
                        v39 = v24;
                        if(h3 != null) {
                            ++h3.measuredMatchWidgets;
                        }
                        int v43 = f3.getWidth();
                        int v44 = f3.getHeight();
                        if(v43 != v40) {
                            f3.setWidth(v43);
                            if(z7 && f3.getRight() > v25) {
                                int v45 = f3.getRight();
                                v25 = Math.max(v25, f3.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin() + v45);
                            }
                            z9 = true;
                        }
                        if(v44 != v41) {
                            f3.setHeight(v44);
                            if(z8 && f3.getBottom() > v27) {
                                int v46 = f3.getBottom();
                                v27 = Math.max(v27, f3.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin() + v46);
                            }
                            z9 = true;
                        }
                        if(f3.hasBaseline() && v42 != f3.getBaselineDistance()) {
                            z9 = true;
                        }
                    }
                    else {
                        v38 = v14;
                        arrayList1 = arrayList0;
                        v39 = v24;
                    }
                    ++v37;
                    arrayList0 = arrayList1;
                    v24 = v39;
                    v14 = v38;
                }
                if(z9) {
                    ++v36;
                    this.b(g0, v36, v10, v11);
                    z9 = false;
                    continue;
                }
                else {
                    v47 = v19;
                }
                g0.setOptimizationLevel(v47);
                return g0.mMetrics == null ? v26 : System.nanoTime() - v26;
            }
        }
        else {
            v26 = v23;
        }
        v47 = v19;
        g0.setOptimizationLevel(v47);
        return g0.mMetrics == null ? v26 : System.nanoTime() - v26;
    }

    public void updateHierarchy(g g0) {
        ArrayList arrayList0 = this.a;
        arrayList0.clear();
        int v = g0.mChildren.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)g0.mChildren.get(v1);
            if(f0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || f0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                arrayList0.add(f0);
            }
        }
        g0.invalidateGraph();
    }
}

