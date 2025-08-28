package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;

public abstract class u {
    public static final int[] a;

    static {
        int[] arr_v = new int[ConstraintAnchor.Type.values().length];
        u.a = arr_v;
        try {
            arr_v[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            u.a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

