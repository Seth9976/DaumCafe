package s2;

import com.airbnb.lottie.model.content.ShapeStroke.LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke.LineJoinType;

public abstract class r {
    public static final int[] a;
    public static final int[] b;

    static {
        int[] arr_v = new int[ShapeStroke.LineJoinType.values().length];
        r.b = arr_v;
        try {
            arr_v[ShapeStroke.LineJoinType.BEVEL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            r.b[ShapeStroke.LineJoinType.MITER.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            r.b[ShapeStroke.LineJoinType.ROUND.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[ShapeStroke.LineCapType.values().length];
        r.a = arr_v1;
        try {
            arr_v1[ShapeStroke.LineCapType.BUTT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            r.a[ShapeStroke.LineCapType.ROUND.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            r.a[ShapeStroke.LineCapType.UNKNOWN.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

