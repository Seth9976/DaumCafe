package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;
import java.util.ArrayList;
import n0.a;
import n0.d;
import n0.f;
import n0.g;
import n0.k;

public final class j {
    public static final b a;

    static {
        j.a = new b();
    }

    public j() {
        super();
    }

    public static boolean a(f f0) {
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = f0.getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = f0.getVerticalDimensionBehaviour();
        g g0 = f0.getParent() == null ? null : ((g)f0.getParent());
        if(g0 != null) {
            g0.getHorizontalDimensionBehaviour();
        }
        if(g0 != null) {
            g0.getVerticalDimensionBehaviour();
        }
        boolean z = constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.FIXED || f0.isResolvedHorizontally() || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultWidth == 0 && f0.mDimensionRatio == 0.0f && f0.hasDanglingDimension(0) || constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultWidth == 1 && f0.hasResolvedTargets(0, f0.getWidth()));
        boolean z1 = constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.FIXED || f0.isResolvedVertically() || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultHeight == 0 && f0.mDimensionRatio == 0.0f && f0.hasDanglingDimension(1) || constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && f0.mMatchConstraintDefaultHeight == 1 && f0.hasResolvedTargets(1, f0.getHeight()));
        return f0.mDimensionRatio <= 0.0f || !z && !z1 ? z && z1 : true;
    }

    public static void b(int v, c c0, f f0, boolean z) {
        boolean z4;
        boolean z2;
        if(f0.isHorizontalSolvingPassDone()) {
            return;
        }
        if(!(f0 instanceof g) && f0.isMeasureRequested() && j.a(f0)) {
            g.measure(v + 1, f0, c0, new b(), b.SELF_DIMENSIONS);
        }
        d d0 = f0.getAnchor(ConstraintAnchor.Type.LEFT);
        d d1 = f0.getAnchor(ConstraintAnchor.Type.RIGHT);
        int v1 = d0.getFinalValue();
        int v2 = d1.getFinalValue();
        if(d0.getDependents() != null && d0.hasFinalValue()) {
            for(Object object0: d0.getDependents()) {
                d d2 = (d)object0;
                f f1 = d2.mOwner;
                boolean z1 = j.a(f1);
                if(f1.isMeasureRequested() && z1) {
                    g.measure(v + 1, f1, c0, new b(), b.SELF_DIMENSIONS);
                }
                if(d2 == f1.mLeft) {
                    d d3 = f1.mRight.mTarget;
                    if(d3 != null && d3.hasFinalValue()) {
                        z2 = true;
                    }
                }
                else {
                    if(d2 == f1.mRight) {
                        d d4 = f1.mLeft.mTarget;
                        if(d4 != null && d4.hasFinalValue()) {
                            z2 = true;
                            goto label_28;
                        }
                    }
                    z2 = false;
                }
            label_28:
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(f1.getHorizontalDimensionBehaviour() == constraintWidget$DimensionBehaviour0 && !z1) {
                    if(f1.getHorizontalDimensionBehaviour() != constraintWidget$DimensionBehaviour0 || f1.mMatchConstraintMaxWidth < 0 || f1.mMatchConstraintMinWidth < 0 || f1.getVisibility() != 8 && (f1.mMatchConstraintDefaultWidth != 0 || f1.getDimensionRatio() != 0.0f) || f1.isInHorizontalChain() || f1.isInVirtualLayout() || !z2 || f1.isInHorizontalChain()) {
                        continue;
                    }
                    j.d(v + 1, f0, c0, f1, z);
                }
                else if(!f1.isMeasureRequested()) {
                    d d5 = f1.mLeft;
                    if(d2 == d5 && f1.mRight.mTarget == null) {
                        int v3 = d5.getMargin();
                        f1.setFinalHorizontal(v3 + v1, f1.getWidth() + (v3 + v1));
                        j.b(v + 1, c0, f1, z);
                    }
                    else {
                        d d6 = f1.mRight;
                        if(d2 == d6 && d5.mTarget == null) {
                            int v4 = d6.getMargin();
                            f1.setFinalHorizontal(v1 - v4 - f1.getWidth(), v1 - v4);
                            j.b(v + 1, c0, f1, z);
                        }
                        else if(z2 && !f1.isInHorizontalChain()) {
                            j.c(v + 1, c0, f1, z);
                        }
                    }
                }
            }
        }
        if(f0 instanceof k) {
            return;
        }
        if(d1.getDependents() != null && d1.hasFinalValue()) {
            for(Object object1: d1.getDependents()) {
                d d7 = (d)object1;
                f f2 = d7.mOwner;
                boolean z3 = j.a(f2);
                if(f2.isMeasureRequested() && z3) {
                    g.measure(v + 1, f2, c0, new b(), b.SELF_DIMENSIONS);
                }
                if(d7 == f2.mLeft) {
                    d d8 = f2.mRight.mTarget;
                    if(d8 != null && d8.hasFinalValue()) {
                        z4 = true;
                    }
                }
                else {
                    if(d7 == f2.mRight) {
                        d d9 = f2.mLeft.mTarget;
                        if(d9 != null && d9.hasFinalValue()) {
                            z4 = true;
                            goto label_71;
                        }
                    }
                    z4 = false;
                }
            label_71:
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(f2.getHorizontalDimensionBehaviour() == constraintWidget$DimensionBehaviour1 && !z3) {
                    if(f2.getHorizontalDimensionBehaviour() != constraintWidget$DimensionBehaviour1 || f2.mMatchConstraintMaxWidth < 0 || f2.mMatchConstraintMinWidth < 0 || f2.getVisibility() != 8 && (f2.mMatchConstraintDefaultWidth != 0 || f2.getDimensionRatio() != 0.0f) || f2.isInHorizontalChain() || f2.isInVirtualLayout() || !z4 || f2.isInHorizontalChain()) {
                        continue;
                    }
                    j.d(v + 1, f0, c0, f2, z);
                }
                else if(!f2.isMeasureRequested()) {
                    d d10 = f2.mLeft;
                    if(d7 == d10 && f2.mRight.mTarget == null) {
                        int v5 = d10.getMargin();
                        f2.setFinalHorizontal(v5 + v2, f2.getWidth() + (v5 + v2));
                        j.b(v + 1, c0, f2, z);
                    }
                    else {
                        d d11 = f2.mRight;
                        if(d7 == d11 && d10.mTarget == null) {
                            int v6 = d11.getMargin();
                            f2.setFinalHorizontal(v2 - v6 - f2.getWidth(), v2 - v6);
                            j.b(v + 1, c0, f2, z);
                        }
                        else if(z4 && !f2.isInHorizontalChain()) {
                            j.c(v + 1, c0, f2, z);
                        }
                    }
                }
            }
        }
        f0.markHorizontalSolvingPassDone();
    }

    public static void c(int v, c c0, f f0, boolean z) {
        float f1 = f0.getHorizontalBiasPercent();
        int v1 = f0.mLeft.mTarget.getFinalValue();
        int v2 = f0.mRight.mTarget.getFinalValue();
        int v3 = f0.mLeft.getMargin();
        int v4 = f0.mRight.getMargin();
        if(v1 == v2) {
            f1 = 0.5f;
        }
        else {
            v1 = v3 + v1;
            v2 -= v4;
        }
        int v5 = f0.getWidth();
        int v6 = v1 <= v2 ? v2 - v1 - v5 : v1 - v2 - v5;
        int v7 = ((int)(v6 <= 0 ? f1 * ((float)v6) : f1 * ((float)v6) + 0.5f)) + v1;
        f0.setFinalHorizontal(v7, (v1 <= v2 ? v7 + v5 : v7 - v5));
        j.b(v + 1, c0, f0, z);
    }

    public static void d(int v, f f0, c c0, f f1, boolean z) {
        float f2 = f1.getHorizontalBiasPercent();
        int v1 = f1.mLeft.mTarget.getFinalValue();
        int v2 = f1.mLeft.getMargin() + v1;
        int v3 = f1.mRight.mTarget.getFinalValue() - f1.mRight.getMargin();
        if(v3 >= v2) {
            int v4 = f1.getWidth();
            if(f1.getVisibility() != 8) {
                int v5 = f1.mMatchConstraintDefaultWidth;
                if(v5 == 2) {
                    v4 = (int)(f1.getHorizontalBiasPercent() * 0.5f * ((float)(f0 instanceof g ? f0.getWidth() : f0.getParent().getWidth())));
                }
                else if(v5 == 0) {
                    v4 = v3 - v2;
                }
                v4 = Math.max(f1.mMatchConstraintMinWidth, v4);
                int v6 = f1.mMatchConstraintMaxWidth;
                if(v6 > 0) {
                    v4 = Math.min(v6, v4);
                }
            }
            int v7 = v2 + ((int)(f2 * ((float)(v3 - v2 - v4)) + 0.5f));
            f1.setFinalHorizontal(v7, v4 + v7);
            j.b(v + 1, c0, f1, z);
        }
    }

    public static void e(int v, c c0, f f0) {
        float f1 = f0.getVerticalBiasPercent();
        int v1 = f0.mTop.mTarget.getFinalValue();
        int v2 = f0.mBottom.mTarget.getFinalValue();
        int v3 = f0.mTop.getMargin();
        int v4 = f0.mBottom.getMargin();
        if(v1 == v2) {
            f1 = 0.5f;
        }
        else {
            v1 = v3 + v1;
            v2 -= v4;
        }
        int v5 = f0.getHeight();
        int v6 = v1 <= v2 ? v2 - v1 - v5 : v1 - v2 - v5;
        float f2 = v6 <= 0 ? f1 * ((float)v6) : f1 * ((float)v6) + 0.5f;
        int v7 = v1 + ((int)f2);
        int v8 = v7 + v5;
        if(v1 > v2) {
            v7 = v1 - ((int)f2);
            v8 = v7 - v5;
        }
        f0.setFinalVertical(v7, v8);
        j.g(v + 1, c0, f0);
    }

    public static void f(int v, f f0, c c0, f f1) {
        float f2 = f1.getVerticalBiasPercent();
        int v1 = f1.mTop.mTarget.getFinalValue();
        int v2 = f1.mTop.getMargin() + v1;
        int v3 = f1.mBottom.mTarget.getFinalValue() - f1.mBottom.getMargin();
        if(v3 >= v2) {
            int v4 = f1.getHeight();
            if(f1.getVisibility() != 8) {
                int v5 = f1.mMatchConstraintDefaultHeight;
                if(v5 == 2) {
                    v4 = (int)(f2 * 0.5f * ((float)(f0 instanceof g ? f0.getHeight() : f0.getParent().getHeight())));
                }
                else if(v5 == 0) {
                    v4 = v3 - v2;
                }
                v4 = Math.max(f1.mMatchConstraintMinHeight, v4);
                int v6 = f1.mMatchConstraintMaxHeight;
                if(v6 > 0) {
                    v4 = Math.min(v6, v4);
                }
            }
            int v7 = v2 + ((int)(f2 * ((float)(v3 - v2 - v4)) + 0.5f));
            f1.setFinalVertical(v7, v4 + v7);
            j.g(v + 1, c0, f1);
        }
    }

    public static void g(int v, c c0, f f0) {
        boolean z3;
        boolean z1;
        if(f0.isVerticalSolvingPassDone()) {
            return;
        }
        if(!(f0 instanceof g) && f0.isMeasureRequested() && j.a(f0)) {
            g.measure(v + 1, f0, c0, new b(), b.SELF_DIMENSIONS);
        }
        d d0 = f0.getAnchor(ConstraintAnchor.Type.TOP);
        d d1 = f0.getAnchor(ConstraintAnchor.Type.BOTTOM);
        int v1 = d0.getFinalValue();
        int v2 = d1.getFinalValue();
        if(d0.getDependents() != null && d0.hasFinalValue()) {
            for(Object object0: d0.getDependents()) {
                d d2 = (d)object0;
                f f1 = d2.mOwner;
                boolean z = j.a(f1);
                if(f1.isMeasureRequested() && z) {
                    g.measure(v + 1, f1, c0, new b(), b.SELF_DIMENSIONS);
                }
                if(d2 == f1.mTop) {
                    d d3 = f1.mBottom.mTarget;
                    if(d3 != null && d3.hasFinalValue()) {
                        z1 = true;
                    }
                }
                else {
                    if(d2 == f1.mBottom) {
                        d d4 = f1.mTop.mTarget;
                        if(d4 != null && d4.hasFinalValue()) {
                            z1 = true;
                            goto label_28;
                        }
                    }
                    z1 = false;
                }
            label_28:
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(f1.getVerticalDimensionBehaviour() == constraintWidget$DimensionBehaviour0 && !z) {
                    if(f1.getVerticalDimensionBehaviour() != constraintWidget$DimensionBehaviour0 || f1.mMatchConstraintMaxHeight < 0 || f1.mMatchConstraintMinHeight < 0 || f1.getVisibility() != 8 && (f1.mMatchConstraintDefaultHeight != 0 || f1.getDimensionRatio() != 0.0f) || f1.isInVerticalChain() || f1.isInVirtualLayout() || !z1 || f1.isInVerticalChain()) {
                        continue;
                    }
                    j.f(v + 1, f0, c0, f1);
                }
                else if(!f1.isMeasureRequested()) {
                    d d5 = f1.mTop;
                    if(d2 == d5 && f1.mBottom.mTarget == null) {
                        int v3 = d5.getMargin();
                        f1.setFinalVertical(v3 + v1, f1.getHeight() + (v3 + v1));
                        j.g(v + 1, c0, f1);
                    }
                    else {
                        d d6 = f1.mBottom;
                        if(d2 == d6 && d5.mTarget == null) {
                            int v4 = d6.getMargin();
                            f1.setFinalVertical(v1 - v4 - f1.getHeight(), v1 - v4);
                            j.g(v + 1, c0, f1);
                        }
                        else if(z1 && !f1.isInVerticalChain()) {
                            j.e(v + 1, c0, f1);
                        }
                    }
                }
            }
        }
        if(f0 instanceof k) {
            return;
        }
        if(d1.getDependents() != null && d1.hasFinalValue()) {
            for(Object object1: d1.getDependents()) {
                d d7 = (d)object1;
                f f2 = d7.mOwner;
                boolean z2 = j.a(f2);
                if(f2.isMeasureRequested() && z2) {
                    g.measure(v + 1, f2, c0, new b(), b.SELF_DIMENSIONS);
                }
                if(d7 == f2.mTop) {
                    d d8 = f2.mBottom.mTarget;
                    if(d8 != null && d8.hasFinalValue()) {
                        z3 = true;
                    }
                }
                else {
                    if(d7 == f2.mBottom) {
                        d d9 = f2.mTop.mTarget;
                        if(d9 != null && d9.hasFinalValue()) {
                            z3 = true;
                            goto label_71;
                        }
                    }
                    z3 = false;
                }
            label_71:
                ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if(f2.getVerticalDimensionBehaviour() == constraintWidget$DimensionBehaviour1 && !z2) {
                    if(f2.getVerticalDimensionBehaviour() != constraintWidget$DimensionBehaviour1 || f2.mMatchConstraintMaxHeight < 0 || f2.mMatchConstraintMinHeight < 0 || f2.getVisibility() != 8 && (f2.mMatchConstraintDefaultHeight != 0 || f2.getDimensionRatio() != 0.0f) || f2.isInVerticalChain() || f2.isInVirtualLayout() || !z3 || f2.isInVerticalChain()) {
                        continue;
                    }
                    j.f(v + 1, f0, c0, f2);
                }
                else if(!f2.isMeasureRequested()) {
                    d d10 = f2.mTop;
                    if(d7 == d10 && f2.mBottom.mTarget == null) {
                        int v5 = d10.getMargin();
                        f2.setFinalVertical(v5 + v2, f2.getHeight() + (v5 + v2));
                        j.g(v + 1, c0, f2);
                    }
                    else {
                        d d11 = f2.mBottom;
                        if(d7 == d11 && d10.mTarget == null) {
                            int v6 = d11.getMargin();
                            f2.setFinalVertical(v2 - v6 - f2.getHeight(), v2 - v6);
                            j.g(v + 1, c0, f2);
                        }
                        else if(z3 && !f2.isInVerticalChain()) {
                            j.e(v + 1, c0, f2);
                        }
                    }
                }
            }
        }
        d d12 = f0.getAnchor(ConstraintAnchor.Type.BASELINE);
        if(d12.getDependents() != null && d12.hasFinalValue()) {
            int v7 = d12.getFinalValue();
            for(Object object2: d12.getDependents()) {
                d d13 = (d)object2;
                f f3 = d13.mOwner;
                boolean z4 = j.a(f3);
                if(f3.isMeasureRequested() && z4) {
                    g.measure(v + 1, f3, c0, new b(), b.SELF_DIMENSIONS);
                }
                if((f3.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || z4) && !f3.isMeasureRequested() && d13 == f3.mBaseline) {
                    f3.setFinalBaseline(d13.getMargin() + v7);
                    j.g(v + 1, c0, f3);
                }
            }
        }
        f0.markVerticalSolvingPassDone();
    }

    public static String ls(int v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append("  ");
        }
        stringBuilder0.append("+-(" + v + ") ");
        return stringBuilder0.toString();
    }

    public static boolean solveChain(g g0, j0.g g1, int v, int v1, n0.c c0, boolean z, boolean z1, boolean z2) {
        f f8;
        int v15;
        if(z2) {
            return false;
        }
        if(v == 0) {
            if(!g0.isResolvedHorizontally()) {
                return false;
            }
        }
        else if(!g0.isResolvedVertically()) {
            return false;
        }
        boolean z3 = g0.isRtl();
        f f0 = c0.getFirst();
        f f1 = c0.getFirstVisibleWidget();
        f f2 = c0.getLastVisibleWidget();
        f f3 = c0.getHead();
        d d0 = f0.mListAnchors[v1];
        d d1 = c0.getLast().mListAnchors[v1 + 1];
        if(d0.mTarget != null && d1.mTarget != null && d0.mTarget.hasFinalValue() && d1.mTarget.hasFinalValue() && f1 != null && f2 != null) {
            int v2 = d0.mTarget.getFinalValue();
            int v3 = f1.mListAnchors[v1].getMargin() + v2;
            int v4 = d1.mTarget.getFinalValue() - f2.mListAnchors[v1 + 1].getMargin();
            int v5 = v4 - v3;
            if(v5 <= 0) {
                return false;
            }
            b b0 = new b();
            boolean z4 = false;
            int v6 = 0;
            int v7 = 0;
            int v8 = 0;
            f f4 = f0;
            while(true) {
                f f5 = null;
                if(z4) {
                    break;
                }
                if(!j.a(f4)) {
                    return false;
                }
                if(f4.mListDimensionBehaviors[v] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    return false;
                }
                if(f4.isMeasureRequested()) {
                    g.measure(1, f4, g0.getMeasurer(), b0, b.SELF_DIMENSIONS);
                }
                int v9 = f4.mListAnchors[v1].getMargin();
                int v10 = v == 0 ? f4.getWidth() : f4.getHeight();
                v8 = f4.mListAnchors[v1 + 1].getMargin() + (v10 + (v9 + v8));
                ++v7;
                if(f4.getVisibility() != 8) {
                    ++v6;
                }
                d d2 = f4.mListAnchors[v1 + 1].mTarget;
                if(d2 != null) {
                    f f6 = d2.mOwner;
                    d d3 = f6.mListAnchors[v1].mTarget;
                    if(d3 != null && d3.mOwner == f4) {
                        f5 = f6;
                    }
                }
                if(f5 == null) {
                    z4 = true;
                }
                else {
                    f4 = f5;
                    z4 = false;
                }
            }
            if(v6 == 0) {
                return false;
            }
            if(v6 != v7) {
                return false;
            }
            if(v5 < v8) {
                return false;
            }
            int v11 = v5 - v8;
            if(z) {
                v11 /= v6 + 1;
            }
            else if(z1 && v6 > 2) {
                v11 = v11 / v6 - 1;
            }
            if(v6 == 1) {
                int v12 = (int)(((float)v11) * (v == 0 ? f3.getHorizontalBiasPercent() : f3.getVerticalBiasPercent()) + (((float)v3) + 0.5f));
                if(v == 0) {
                    f1.setFinalHorizontal(v12, f1.getWidth() + v12);
                }
                else {
                    f1.setFinalVertical(v12, f1.getHeight() + v12);
                }
                j.b(1, g0.getMeasurer(), f1, z3);
                return true;
            }
            if(z) {
                int v13 = v3 + v11;
                f f7 = f0;
                boolean z5 = false;
                while(!z5) {
                    if(f7.getVisibility() != 8) {
                        int v14 = f7.mListAnchors[v1].getMargin() + v13;
                        if(v == 0) {
                            f7.setFinalHorizontal(v14, f7.getWidth() + v14);
                            j.b(1, g0.getMeasurer(), f7, z3);
                            v15 = f7.getWidth();
                        }
                        else {
                            f7.setFinalVertical(v14, f7.getHeight() + v14);
                            j.g(1, g0.getMeasurer(), f7);
                            v15 = f7.getHeight();
                        }
                        v13 = f7.mListAnchors[v1 + 1].getMargin() + (v15 + v14) + v11;
                    }
                    else if(v == 0) {
                        f7.setFinalHorizontal(v13, v13);
                        j.b(1, g0.getMeasurer(), f7, z3);
                    }
                    else {
                        f7.setFinalVertical(v13, v13);
                        j.g(1, g0.getMeasurer(), f7);
                    }
                    f7.addToSolver(g1, false);
                    d d4 = f7.mListAnchors[v1 + 1].mTarget;
                    if(d4 == null) {
                        f8 = null;
                    }
                    else {
                        f8 = d4.mOwner;
                        d d5 = f8.mListAnchors[v1].mTarget;
                        if(d5 == null || d5.mOwner != f7) {
                            f8 = null;
                        }
                    }
                    if(f8 == null) {
                        z5 = true;
                    }
                    else {
                        f7 = f8;
                    }
                }
                return true;
            }
            if(z1) {
                if(v6 == 2) {
                    if(v == 0) {
                        f1.setFinalHorizontal(v3, f1.getWidth() + v3);
                        f2.setFinalHorizontal(v4 - f2.getWidth(), v4);
                        j.b(1, g0.getMeasurer(), f1, z3);
                        j.b(1, g0.getMeasurer(), f2, z3);
                        return true;
                    }
                    f1.setFinalVertical(v3, f1.getHeight() + v3);
                    f2.setFinalVertical(v4 - f2.getHeight(), v4);
                    j.g(1, g0.getMeasurer(), f1);
                    j.g(1, g0.getMeasurer(), f2);
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static void solvingPass(g g0, c c0) {
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = g0.getHorizontalDimensionBehaviour();
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour1 = g0.getVerticalDimensionBehaviour();
        g0.resetFinalResolution();
        ArrayList arrayList0 = g0.getChildren();
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((f)arrayList0.get(v1)).resetFinalResolution();
        }
        boolean z = g0.isRtl();
        if(constraintWidget$DimensionBehaviour0 == ConstraintWidget.DimensionBehaviour.FIXED) {
            g0.setFinalHorizontal(0, g0.getWidth());
        }
        else {
            g0.setFinalLeft(0);
        }
        boolean z1 = false;
        boolean z2 = false;
        for(int v2 = 0; v2 < v; ++v2) {
            f f0 = (f)arrayList0.get(v2);
            if(!(f0 instanceof k)) {
                if(f0 instanceof a && ((a)f0).getOrientation() == 0) {
                    z2 = true;
                }
            }
            else if(((k)f0).getOrientation() == 1) {
                if(((k)f0).getRelativeBegin() != -1) {
                    ((k)f0).setFinalValue(((k)f0).getRelativeBegin());
                }
                else if(((k)f0).getRelativeEnd() != -1 && g0.isResolvedHorizontally()) {
                    ((k)f0).setFinalValue(g0.getWidth() - ((k)f0).getRelativeEnd());
                }
                else if(g0.isResolvedHorizontally()) {
                    ((k)f0).setFinalValue(((int)(((k)f0).getRelativePercent() * ((float)g0.getWidth()) + 0.5f)));
                }
                z1 = true;
            }
        }
        if(z1) {
            for(int v3 = 0; v3 < v; ++v3) {
                f f1 = (f)arrayList0.get(v3);
                if(f1 instanceof k && ((k)f1).getOrientation() == 1) {
                    j.b(0, c0, ((k)f1), z);
                }
            }
        }
        j.b(0, c0, g0, z);
        if(z2) {
            for(int v4 = 0; v4 < v; ++v4) {
                f f2 = (f)arrayList0.get(v4);
                if(f2 instanceof a && ((a)f2).getOrientation() == 0 && ((a)f2).allSolved()) {
                    j.b(1, c0, ((a)f2), z);
                }
            }
        }
        if(constraintWidget$DimensionBehaviour1 == ConstraintWidget.DimensionBehaviour.FIXED) {
            g0.setFinalVertical(0, g0.getHeight());
        }
        else {
            g0.setFinalTop(0);
        }
        boolean z3 = false;
        boolean z4 = false;
        for(int v5 = 0; v5 < v; ++v5) {
            f f3 = (f)arrayList0.get(v5);
            if(!(f3 instanceof k)) {
                if(f3 instanceof a && ((a)f3).getOrientation() == 1) {
                    z4 = true;
                }
            }
            else if(((k)f3).getOrientation() == 0) {
                if(((k)f3).getRelativeBegin() != -1) {
                    ((k)f3).setFinalValue(((k)f3).getRelativeBegin());
                }
                else if(((k)f3).getRelativeEnd() != -1 && g0.isResolvedVertically()) {
                    ((k)f3).setFinalValue(g0.getHeight() - ((k)f3).getRelativeEnd());
                }
                else if(g0.isResolvedVertically()) {
                    ((k)f3).setFinalValue(((int)(((k)f3).getRelativePercent() * ((float)g0.getHeight()) + 0.5f)));
                }
                z3 = true;
            }
        }
        if(z3) {
            for(int v6 = 0; v6 < v; ++v6) {
                f f4 = (f)arrayList0.get(v6);
                if(f4 instanceof k && ((k)f4).getOrientation() == 0) {
                    j.g(1, c0, ((k)f4));
                }
            }
        }
        j.g(0, c0, g0);
        if(z4) {
            for(int v7 = 0; v7 < v; ++v7) {
                f f5 = (f)arrayList0.get(v7);
                if(f5 instanceof a && ((a)f5).getOrientation() == 1 && ((a)f5).allSolved()) {
                    j.g(1, c0, ((a)f5));
                }
            }
        }
        for(int v8 = 0; v8 < v; ++v8) {
            f f6 = (f)arrayList0.get(v8);
            if(f6.isMeasureRequested() && j.a(f6)) {
                g.measure(0, f6, c0, j.a, b.SELF_DIMENSIONS);
                if(!(f6 instanceof k)) {
                    j.b(0, c0, f6, z);
                    j.g(0, c0, f6);
                }
                else if(((k)f6).getOrientation() == 0) {
                    j.g(0, c0, f6);
                }
                else {
                    j.b(0, c0, f6, z);
                }
            }
        }
    }
}

