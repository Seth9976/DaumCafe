package androidx.constraintlayout.widget;

import androidx.constraintlayout.core.widgets.ConstraintWidget.DimensionBehaviour;

public abstract class c {
    public static final int[] a;

    static {
        int[] arr_v = new int[ConstraintWidget.DimensionBehaviour.values().length];
        c.a = arr_v;
        try {
            arr_v[ConstraintWidget.DimensionBehaviour.FIXED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[ConstraintWidget.DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[ConstraintWidget.DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            c.a[ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

