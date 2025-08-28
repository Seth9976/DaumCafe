package O;

import i0.b;

public abstract class m {
    public static final l Rect-0a9Yr6o(long v, long v1) {
        return new l(i.getX-impl(v), i.getY-impl(v), i.getX-impl(v1), i.getY-impl(v1));
    }

    public static final l Rect-3MmeM6k(long v, float f) {
        return new l(i.getX-impl(v) - f, i.getY-impl(v) - f, i.getX-impl(v) + f, i.getY-impl(v) + f);
    }

    public static final l Rect-tz77jQw(long v, long v1) {
        return new l(i.getX-impl(v), i.getY-impl(v), r.getWidth-impl(v1) + i.getX-impl(v), r.getHeight-impl(v1) + i.getY-impl(v));
    }

    public static final l lerp(l l0, l l1, float f) {
        return new l(b.lerp(l0.getLeft(), l1.getLeft(), f), b.lerp(l0.getTop(), l1.getTop(), f), b.lerp(l0.getRight(), l1.getRight(), f), b.lerp(l0.getBottom(), l1.getBottom(), f));
    }
}

