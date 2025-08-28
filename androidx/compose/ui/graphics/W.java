package androidx.compose.ui.graphics;

import androidx.graphics.path.PathSegment.Type;

public abstract class w {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PathSegment.Type.values().length];
        try {
            arr_v[PathSegment.Type.Move.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Line.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Quadratic.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Conic.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Cubic.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Close.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PathSegment.Type.Done.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        w.$EnumSwitchMapping$0 = arr_v;
    }
}

