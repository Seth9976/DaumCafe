package androidx.compose.ui.graphics;

public abstract class e1 {
    public static final d1 a;
    public static final d1 b;

    static {
        e1.a = new d1(PathSegment.Type.Done, new float[0], 0.0f);
        e1.b = new d1(PathSegment.Type.Close, new float[0], 0.0f);
    }

    public static final d1 getCloseSegment() {
        return e1.b;
    }

    public static final d1 getDoneSegment() {
        return e1.a;
    }
}

