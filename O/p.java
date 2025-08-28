package O;

public abstract class p {
    public static final o RoundRect(float f, float f1, float f2, float f3, float f4, float f5) {
        long v = c.CornerRadius(f4, f5);
        return new o(f, f1, f2, f3, v, v, v, v, null);
    }

    public static final o RoundRect(l l0, float f, float f1) {
        return p.RoundRect(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom(), f, f1);
    }

    public static final o RoundRect-ZAM2FJo(l l0, long v, long v1, long v2, long v3) {
        return new o(l0.getLeft(), l0.getTop(), l0.getRight(), l0.getBottom(), v, v1, v2, v3, null);
    }

    public static o RoundRect-ZAM2FJo$default(l l0, long v, long v1, long v2, long v3, int v4, Object object0) {
        long v5 = (v4 & 2) == 0 ? v : b.Companion.getZero-kKHJgLs();
        long v6 = (v4 & 4) == 0 ? v1 : b.Companion.getZero-kKHJgLs();
        long v7 = (v4 & 8) == 0 ? v2 : b.Companion.getZero-kKHJgLs();
        return (v4 & 16) == 0 ? p.RoundRect-ZAM2FJo(l0, v5, v6, v7, v3) : p.RoundRect-ZAM2FJo(l0, v5, v6, v7, b.Companion.getZero-kKHJgLs());
    }

    public static final o RoundRect-gG7oq9Y(float f, float f1, float f2, float f3, long v) {
        return p.RoundRect(f, f1, f2, f3, b.getX-impl(v), b.getY-impl(v));
    }

    public static final o RoundRect-sniSvfs(l l0, long v) {
        return p.RoundRect(l0, b.getX-impl(v), b.getY-impl(v));
    }

    public static final l getBoundingRect(o o0) {
        return new l(o0.getLeft(), o0.getTop(), o0.getRight(), o0.getBottom());
    }

    public static final long getCenter(o o0) {
        return j.Offset(o0.getWidth() / 2.0f + o0.getLeft(), o0.getHeight() / 2.0f + o0.getTop());
    }

    public static final float getMaxDimension(o o0) {
        return Math.max(Math.abs(o0.getWidth()), Math.abs(o0.getHeight()));
    }

    public static final float getMinDimension(o o0) {
        return Math.min(Math.abs(o0.getWidth()), Math.abs(o0.getHeight()));
    }

    public static final l getSafeInnerRect(o o0) {
        return new l(Math.max(b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()), b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs())) * 0.292893f + o0.getLeft(), Math.max(b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()), b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs())) * 0.292893f + o0.getTop(), o0.getRight() - Math.max(b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()), b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs())) * 0.292893f, o0.getBottom() - Math.max(b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()), b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs())) * 0.292893f);
    }

    public static final boolean isCircle(o o0) {
        return o0.getWidth() == o0.getHeight() && p.isEllipse(o0);
    }

    public static final boolean isEllipse(o o0) {
        return b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()) && b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()) == b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs()) && b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) == b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs()) == b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) && b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()) == b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) && ((double)o0.getWidth()) <= ((double)b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs())) * 2.0 && ((double)o0.getHeight()) <= ((double)b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs())) * 2.0;
    }

    public static final boolean isEmpty(o o0) {
        return o0.getLeft() >= o0.getRight() || o0.getTop() >= o0.getBottom();
    }

    public static final boolean isFinite(o o0) {
        float f = o0.getLeft();
        if(!Float.isInfinite(f) && !Float.isNaN(f)) {
            float f1 = o0.getTop();
            if(!Float.isInfinite(f1) && !Float.isNaN(f1)) {
                float f2 = o0.getRight();
                if(!Float.isInfinite(f2) && !Float.isNaN(f2)) {
                    float f3 = o0.getBottom();
                    return !Float.isInfinite(f3) && !Float.isNaN(f3);
                }
            }
        }
        return false;
    }

    public static final boolean isRect(o o0) {
        return (b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == 0.0f || b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == 0.0f) && (b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()) == 0.0f || b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) == 0.0f) && (b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) == 0.0f || b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) == 0.0f) && (b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs()) == 0.0f || b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()) == 0.0f);
    }

    public static final boolean isSimple(o o0) {
        return b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getY-impl(o0.getTopLeftCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getX-impl(o0.getTopRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getY-impl(o0.getTopRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getX-impl(o0.getBottomRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getY-impl(o0.getBottomRightCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getX-impl(o0.getBottomLeftCornerRadius-kKHJgLs()) && b.getX-impl(o0.getTopLeftCornerRadius-kKHJgLs()) == b.getY-impl(o0.getBottomLeftCornerRadius-kKHJgLs());
    }

    public static final o lerp(o o0, o o1, float f) {
        return new o(i0.b.lerp(o0.getLeft(), o1.getLeft(), f), i0.b.lerp(o0.getTop(), o1.getTop(), f), i0.b.lerp(o0.getRight(), o1.getRight(), f), i0.b.lerp(o0.getBottom(), o1.getBottom(), f), c.lerp-3Ry4LBc(o0.getTopLeftCornerRadius-kKHJgLs(), o1.getTopLeftCornerRadius-kKHJgLs(), f), c.lerp-3Ry4LBc(o0.getTopRightCornerRadius-kKHJgLs(), o1.getTopRightCornerRadius-kKHJgLs(), f), c.lerp-3Ry4LBc(o0.getBottomRightCornerRadius-kKHJgLs(), o1.getBottomRightCornerRadius-kKHJgLs(), f), c.lerp-3Ry4LBc(o0.getBottomLeftCornerRadius-kKHJgLs(), o1.getBottomLeftCornerRadius-kKHJgLs(), f), null);
    }

    public static final o translate-Uv8p0NA(o o0, long v) {
        return new o(i.getX-impl(v) + o0.getLeft(), i.getY-impl(v) + o0.getTop(), i.getX-impl(v) + o0.getRight(), i.getY-impl(v) + o0.getBottom(), o0.getTopLeftCornerRadius-kKHJgLs(), o0.getTopRightCornerRadius-kKHJgLs(), o0.getBottomRightCornerRadius-kKHJgLs(), o0.getBottomLeftCornerRadius-kKHJgLs(), null);
    }
}

