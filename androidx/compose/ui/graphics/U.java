package androidx.compose.ui.graphics;

public abstract class u {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[PathIterator.ConicEvaluation.values().length];
        try {
            arr_v[PathIterator.ConicEvaluation.AsConic.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathIterator.ConicEvaluation.AsQuadratics.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PathSegment.Type.values().length];
        try {
            arr_v1[PathSegment.Type.Move.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PathSegment.Type.Line.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PathSegment.Type.Quadratic.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PathSegment.Type.Conic.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PathSegment.Type.Cubic.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        u.$EnumSwitchMapping$1 = arr_v1;
    }
}

