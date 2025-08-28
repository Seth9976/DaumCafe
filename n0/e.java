package n0;

import androidx.constraintlayout.core.widgets.ConstraintAnchor.Type;

public abstract class e {
    public static final int[] a;

    static {
        int[] arr_v = new int[ConstraintAnchor.Type.values().length];
        e.a = arr_v;
        try {
            arr_v[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            e.a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

