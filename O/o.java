package O;

import B.e;
import kotlin.jvm.internal.s;

public final class o {
    public static final int $stable;
    public static final n Companion;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public o i;
    public static final o j;

    static {
        o.Companion = new n(null);
        o.j = p.RoundRect-gG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, b.Companion.getZero-kKHJgLs());
    }

    public o(float f, float f1, float f2, float f3, long v, long v1, long v2, long v3, int v4, s s0) {
        this(f, f1, f2, f3, ((v4 & 16) == 0 ? v : b.Companion.getZero-kKHJgLs()), ((v4 & 0x20) == 0 ? v1 : b.Companion.getZero-kKHJgLs()), ((v4 & 0x40) == 0 ? v2 : b.Companion.getZero-kKHJgLs()), ((v4 & 0x80) == 0 ? v3 : b.Companion.getZero-kKHJgLs()), null);
    }

    public o(float f, float f1, float f2, float f3, long v, long v1, long v2, long v3, s s0) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
        this.e = v;
        this.f = v1;
        this.g = v2;
        this.h = v3;
    }

    public static float a(float f, float f1, float f2, float f3) {
        float f4 = f1 + f2;
        return f4 <= f3 || f4 == 0.0f ? f : Math.min(f, f3 / f4);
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

    public final long component5-kKHJgLs() {
        return this.e;
    }

    public final long component6-kKHJgLs() {
        return this.f;
    }

    public final long component7-kKHJgLs() {
        return this.g;
    }

    public final long component8-kKHJgLs() {
        return this.h;
    }

    public final boolean contains-k-4lQ0M(long v) {
        float f8;
        float f7;
        float f6;
        float f5;
        float f = this.a;
        if(i.getX-impl(v) >= f) {
            float f1 = this.c;
            if(i.getX-impl(v) < f1) {
                float f2 = this.b;
                if(i.getY-impl(v) >= f2) {
                    float f3 = this.d;
                    if(i.getY-impl(v) < f3) {
                        o o0 = this.i;
                        if(o0 == null) {
                            float f4 = o.a(o.a(o.a(o.a(1.0f, b.getY-impl(this.h), b.getY-impl(this.e), this.getHeight()), b.getX-impl(this.e), b.getX-impl(this.f), this.getWidth()), b.getY-impl(this.f), b.getY-impl(this.g), this.getHeight()), b.getX-impl(this.g), b.getX-impl(this.h), this.getWidth());
                            o o1 = new o(f * f4, f2 * f4, f1 * f4, f3 * f4, c.CornerRadius(b.getX-impl(this.e) * f4, b.getY-impl(this.e) * f4), c.CornerRadius(b.getX-impl(this.f) * f4, b.getY-impl(this.f) * f4), c.CornerRadius(b.getX-impl(this.g) * f4, b.getY-impl(this.g) * f4), c.CornerRadius(b.getX-impl(this.h) * f4, b.getY-impl(this.h) * f4), null);
                            this.i = o1;
                            o0 = o1;
                        }
                        long v1 = o0.e;
                        if(Float.compare(i.getX-impl(v), b.getX-impl(v1) + f) < 0 && i.getY-impl(v) < b.getY-impl(v1) + f2) {
                            f5 = i.getX-impl(v) - f - b.getX-impl(v1);
                            f6 = i.getY-impl(v) - f2 - b.getY-impl(v1);
                            f7 = b.getX-impl(v1);
                            f8 = b.getY-impl(v1);
                            return f6 / f8 * (f6 / f8) + f5 / f7 * (f5 / f7) <= 1.0f;
                        }
                        long v2 = o0.f;
                        if(i.getX-impl(v) > f1 - b.getX-impl(v2) && i.getY-impl(v) < b.getY-impl(v2) + f2) {
                            f5 = i.getX-impl(v) - f1 + b.getX-impl(v2);
                            f6 = i.getY-impl(v) - f2 - b.getY-impl(v2);
                            f7 = b.getX-impl(v2);
                            f8 = b.getY-impl(v2);
                            return f6 / f8 * (f6 / f8) + f5 / f7 * (f5 / f7) <= 1.0f;
                        }
                        long v3 = o0.g;
                        if(i.getX-impl(v) > f1 - b.getX-impl(v3) && i.getY-impl(v) > f3 - b.getY-impl(v3)) {
                            f5 = i.getX-impl(v) - f1 + b.getX-impl(v3);
                            f6 = i.getY-impl(v) - f3 + b.getY-impl(v3);
                            f7 = b.getX-impl(v3);
                            f8 = b.getY-impl(v3);
                            return f6 / f8 * (f6 / f8) + f5 / f7 * (f5 / f7) <= 1.0f;
                        }
                        long v4 = o0.h;
                        if(i.getX-impl(v) < b.getX-impl(v4) + f && i.getY-impl(v) > f3 - b.getY-impl(v4)) {
                            f5 = i.getX-impl(v) - f - b.getX-impl(v4);
                            f6 = i.getY-impl(v) - f3 + b.getY-impl(v4);
                            f7 = b.getX-impl(v4);
                            f8 = b.getY-impl(v4);
                            return f6 / f8 * (f6 / f8) + f5 / f7 * (f5 / f7) <= 1.0f;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final o copy-MDFrsts(float f, float f1, float f2, float f3, long v, long v1, long v2, long v3) {
        return new o(f, f1, f2, f3, v, v1, v2, v3, null);
    }

    public static o copy-MDFrsts$default(o o0, float f, float f1, float f2, float f3, long v, long v1, long v2, long v3, int v4, Object object0) {
        float f4 = (v4 & 1) == 0 ? f : o0.a;
        float f5 = (v4 & 2) == 0 ? f1 : o0.b;
        float f6 = (v4 & 4) == 0 ? f2 : o0.c;
        float f7 = (v4 & 8) == 0 ? f3 : o0.d;
        long v5 = (v4 & 16) == 0 ? v : o0.e;
        long v6 = (v4 & 0x20) == 0 ? v1 : o0.f;
        long v7 = (v4 & 0x40) == 0 ? v2 : o0.g;
        return (v4 & 0x80) == 0 ? o0.copy-MDFrsts(f4, f5, f6, f7, v5, v6, v7, v3) : o0.copy-MDFrsts(f4, f5, f6, f7, v5, v6, v7, o0.h);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(Float.compare(this.a, ((o)object0).a) != 0) {
            return false;
        }
        if(Float.compare(this.b, ((o)object0).b) != 0) {
            return false;
        }
        if(Float.compare(this.c, ((o)object0).c) != 0) {
            return false;
        }
        if(Float.compare(this.d, ((o)object0).d) != 0) {
            return false;
        }
        if(!b.equals-impl0(this.e, ((o)object0).e)) {
            return false;
        }
        if(!b.equals-impl0(this.f, ((o)object0).f)) {
            return false;
        }
        return b.equals-impl0(this.g, ((o)object0).g) ? b.equals-impl0(this.h, ((o)object0).h) : false;
    }

    public final float getBottom() {
        return this.d;
    }

    public final long getBottomLeftCornerRadius-kKHJgLs() {
        return this.h;
    }

    public final long getBottomRightCornerRadius-kKHJgLs() {
        return this.g;
    }

    public final float getHeight() {
        return this.d - this.b;
    }

    public final float getLeft() {
        return this.a;
    }

    public final float getRight() {
        return this.c;
    }

    public final float getTop() {
        return this.b;
    }

    public final long getTopLeftCornerRadius-kKHJgLs() {
        return this.e;
    }

    public final long getTopRightCornerRadius-kKHJgLs() {
        return this.f;
    }

    public final float getWidth() {
        return this.c - this.a;
    }

    public static final o getZero() {
        return o.Companion.getZero();
    }

    @Override
    public int hashCode() {
        return b.hashCode-impl(this.h) + (b.hashCode-impl(this.g) + (b.hashCode-impl(this.f) + (b.hashCode-impl(this.e) + e.a(this.d, e.a(this.c, e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F), 0x1F)) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        String s = d.toStringAsFixed(this.a, 1) + ", " + d.toStringAsFixed(this.b, 1) + ", " + d.toStringAsFixed(this.c, 1) + ", " + d.toStringAsFixed(this.d, 1);
        long v = this.e;
        long v1 = this.f;
        long v2 = this.g;
        long v3 = this.h;
        if(b.equals-impl0(v, v1) && b.equals-impl0(v1, v2) && b.equals-impl0(v2, v3)) {
            if(b.getX-impl(v) == b.getY-impl(v)) {
                StringBuilder stringBuilder0 = e.y("RoundRect(rect=", s, ", radius=");
                stringBuilder0.append(d.toStringAsFixed(b.getX-impl(v), 1));
                stringBuilder0.append(')');
                return stringBuilder0.toString();
            }
            StringBuilder stringBuilder1 = e.y("RoundRect(rect=", s, ", x=");
            stringBuilder1.append(d.toStringAsFixed(b.getX-impl(v), 1));
            stringBuilder1.append(", y=");
            stringBuilder1.append(d.toStringAsFixed(b.getY-impl(v), 1));
            stringBuilder1.append(')');
            return stringBuilder1.toString();
        }
        StringBuilder stringBuilder2 = e.y("RoundRect(rect=", s, ", topLeft=");
        stringBuilder2.append(b.toString-impl(v));
        stringBuilder2.append(", topRight=");
        stringBuilder2.append(b.toString-impl(v1));
        stringBuilder2.append(", bottomRight=");
        stringBuilder2.append(b.toString-impl(v2));
        stringBuilder2.append(", bottomLeft=");
        stringBuilder2.append(b.toString-impl(v3));
        stringBuilder2.append(')');
        return stringBuilder2.toString();
    }
}

