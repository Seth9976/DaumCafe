package n0;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;

public final class n {
    public static final int OPTIMIZATION_BARRIER = 2;
    public static final int OPTIMIZATION_CACHE_MEASURES = 0x100;
    public static final int OPTIMIZATION_CHAIN = 4;
    public static final int OPTIMIZATION_DEPENDENCY_ORDERING = 0x200;
    public static final int OPTIMIZATION_DIMENSIONS = 8;
    public static final int OPTIMIZATION_DIRECT = 1;
    public static final int OPTIMIZATION_GRAPH = 0x40;
    public static final int OPTIMIZATION_GRAPH_WRAP = 0x80;
    public static final int OPTIMIZATION_GROUPING = 0x400;
    public static final int OPTIMIZATION_GROUPS = 0x20;
    public static final int OPTIMIZATION_NONE = 0;
    public static final int OPTIMIZATION_RATIO = 16;
    public static final int OPTIMIZATION_STANDARD = 0x101;
    public static final boolean[] a;

    static {
        n.a = new boolean[3];
    }

    public n() {
        super();
    }

    public static void a(g g0, j0.g g1, f f0) {
        f0.mHorizontalResolution = -1;
        f0.mVerticalResolution = -1;
        ConstraintWidget.DimensionBehaviour constraintWidget$DimensionBehaviour0 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if(g0.mListDimensionBehaviors[0] != constraintWidget$DimensionBehaviour0 && f0.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int v = f0.mLeft.mMargin;
            int v1 = g0.getWidth() - f0.mRight.mMargin;
            d d0 = f0.mLeft;
            d0.e = g1.createObjectVariable(d0);
            d d1 = f0.mRight;
            d1.e = g1.createObjectVariable(d1);
            g1.addEquality(f0.mLeft.e, v);
            g1.addEquality(f0.mRight.e, v1);
            f0.mHorizontalResolution = 2;
            f0.setHorizontalDimension(v, v1);
        }
        if(g0.mListDimensionBehaviors[1] != constraintWidget$DimensionBehaviour0 && f0.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int v2 = f0.mTop.mMargin;
            int v3 = g0.getHeight() - f0.mBottom.mMargin;
            d d2 = f0.mTop;
            d2.e = g1.createObjectVariable(d2);
            d d3 = f0.mBottom;
            d3.e = g1.createObjectVariable(d3);
            g1.addEquality(f0.mTop.e, v2);
            g1.addEquality(f0.mBottom.e, v3);
            if(f0.C > 0 || f0.getVisibility() == 8) {
                d d4 = f0.mBaseline;
                d4.e = g1.createObjectVariable(d4);
                g1.addEquality(f0.mBaseline.e, f0.C + v2);
            }
            f0.mVerticalResolution = 2;
            f0.setVerticalDimension(v2, v3);
        }
    }

    public static final boolean enabled(int v, int v1) {
        return (v & v1) == v1;
    }
}

