package O;

import B.e;

public final class l {
    public static final int $stable;
    public static final k Companion;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public static final l e;

    static {
        l.Companion = new k(null);
        l.e = new l(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public l(float f, float f1, float f2, float f3) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final float component3() {
        return this.c;
    }

    public final float component4() {
        return this.d;
    }

    public final boolean contains-k-4lQ0M(long v) {
        return i.getX-impl(v) >= this.a && i.getX-impl(v) < this.c && i.getY-impl(v) >= this.b && i.getY-impl(v) < this.d;
    }

    public final l copy(float f, float f1, float f2, float f3) {
        return new l(f, f1, f2, f3);
    }

    public static l copy$default(l l0, float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = l0.a;
        }
        if((v & 2) != 0) {
            f1 = l0.b;
        }
        if((v & 4) != 0) {
            f2 = l0.c;
        }
        if((v & 8) != 0) {
            f3 = l0.d;
        }
        return l0.copy(f, f1, f2, f3);
    }

    public final l deflate(float f) {
        return this.inflate(-f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(Float.compare(this.a, ((l)object0).a) != 0) {
            return false;
        }
        if(Float.compare(this.b, ((l)object0).b) != 0) {
            return false;
        }
        return Float.compare(this.c, ((l)object0).c) == 0 ? Float.compare(this.d, ((l)object0).d) == 0 : false;
    }

    public final float getBottom() {
        return this.d;
    }

    public static void getBottom$annotations() {
    }

    public final long getBottomCenter-F1C5BW0() {
        return j.Offset(this.getWidth() / 2.0f + this.a, this.d);
    }

    public final long getBottomLeft-F1C5BW0() {
        return j.Offset(this.a, this.d);
    }

    public final long getBottomRight-F1C5BW0() {
        return j.Offset(this.c, this.d);
    }

    public final long getCenter-F1C5BW0() {
        return j.Offset(this.getWidth() / 2.0f + this.a, this.getHeight() / 2.0f + this.b);
    }

    public final long getCenterLeft-F1C5BW0() {
        return j.Offset(this.a, this.getHeight() / 2.0f + this.b);
    }

    public final long getCenterRight-F1C5BW0() {
        return j.Offset(this.c, this.getHeight() / 2.0f + this.b);
    }

    public final float getHeight() {
        return this.d - this.b;
    }

    public static void getHeight$annotations() {
    }

    public final float getLeft() {
        return this.a;
    }

    public static void getLeft$annotations() {
    }

    public final float getMaxDimension() {
        return Math.max(Math.abs(this.getWidth()), Math.abs(this.getHeight()));
    }

    public final float getMinDimension() {
        return Math.min(Math.abs(this.getWidth()), Math.abs(this.getHeight()));
    }

    public final float getRight() {
        return this.c;
    }

    public static void getRight$annotations() {
    }

    public final long getSize-NH-jbRc() {
        return s.Size(this.getWidth(), this.getHeight());
    }

    public static void getSize-NH-jbRc$annotations() {
    }

    public final float getTop() {
        return this.b;
    }

    public static void getTop$annotations() {
    }

    public final long getTopCenter-F1C5BW0() {
        return j.Offset(this.getWidth() / 2.0f + this.a, this.b);
    }

    public final long getTopLeft-F1C5BW0() {
        return j.Offset(this.a, this.b);
    }

    public final long getTopRight-F1C5BW0() {
        return j.Offset(this.c, this.b);
    }

    public final float getWidth() {
        return this.c - this.a;
    }

    public static void getWidth$annotations() {
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + e.a(this.c, e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F);
    }

    public final l inflate(float f) {
        return new l(this.a - f, this.b - f, this.c + f, this.d + f);
    }

    public final l intersect(float f, float f1, float f2, float f3) {
        return new l(Math.max(this.a, f), Math.max(this.b, f1), Math.min(this.c, f2), Math.min(this.d, f3));
    }

    public final l intersect(l l0) {
        return new l(Math.max(this.a, l0.a), Math.max(this.b, l0.b), Math.min(this.c, l0.c), Math.min(this.d, l0.d));
    }

    public final boolean isEmpty() {
        return this.a >= this.c || this.b >= this.d;
    }

    public static void isEmpty$annotations() {
    }

    // 去混淆评级： 中等(80)
    public final boolean isFinite() {
        return !Float.isInfinite(this.a) && !Float.isNaN(this.a) && (!Float.isInfinite(this.b) && !Float.isNaN(this.b)) && (!Float.isInfinite(this.c) && !Float.isNaN(this.c)) && (!Float.isInfinite(this.d) && !Float.isNaN(this.d));
    }

    public static void isFinite$annotations() {
    }

    public final boolean isInfinite() {
        return this.a >= Infinityf || this.b >= Infinityf || this.c >= Infinityf || this.d >= Infinityf;
    }

    public static void isInfinite$annotations() {
    }

    public final boolean overlaps(l l0) {
        return Float.compare(this.c, l0.a) > 0 && l0.c > this.a && this.d > l0.b && l0.d > this.b;
    }

    @Override
    public String toString() {
        return "Rect.fromLTRB(" + d.toStringAsFixed(this.a, 1) + ", " + d.toStringAsFixed(this.b, 1) + ", " + d.toStringAsFixed(this.c, 1) + ", " + d.toStringAsFixed(this.d, 1) + ')';
    }

    public final l translate(float f, float f1) {
        return new l(this.a + f, this.b + f1, this.c + f, this.d + f1);
    }

    public final l translate-k-4lQ0M(long v) {
        return new l(i.getX-impl(v) + this.a, i.getY-impl(v) + this.b, i.getX-impl(v) + this.c, i.getY-impl(v) + this.d);
    }
}

