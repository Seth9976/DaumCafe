package g1;

import androidx.graphics.path.PathSegment.Type;

public abstract class f {
    public static final PathSegment.Type[] a;

    static {
        f.a = PathSegment.Type.values();
    }

    public static final PathSegment.Type[] access$getPathSegmentTypes$p() {
        return f.a;
    }

    public static final PathSegment.Type access$platformToAndroidXSegmentType(int v) {
        switch(v) {
            case 0: {
                return PathSegment.Type.Move;
            }
            case 1: {
                return PathSegment.Type.Line;
            }
            case 2: {
                return PathSegment.Type.Quadratic;
            }
            case 3: {
                return PathSegment.Type.Conic;
            }
            case 4: {
                return PathSegment.Type.Cubic;
            }
            case 5: {
                return PathSegment.Type.Close;
            }
            case 6: {
                return PathSegment.Type.Done;
            }
            default: {
                throw new IllegalArgumentException("Unknown path segment type " + v);
            }
        }
    }
}

