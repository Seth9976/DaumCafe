package com.kakao.kandinsky.crop.math;

import B.e;
import O.i;
import O.j;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\b\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001D\u0010\f\u001A\u0004\u0018\u00010\t2\u0006\u0010\b\u001A\u00020\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\n\u0010\u000BJ\u001A\u0010\u0010\u001A\u0004\u0018\u00010\t2\u0006\u0010\r\u001A\u00020\tø\u0001\u0001¢\u0006\u0004\b\u000E\u0010\u000FJ\u0010\u0010\u0011\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J.\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001B\u001A\u00020\u001AHÖ\u0001¢\u0006\u0004\b\u001B\u0010\u001CJ\u001A\u0010\u001E\u001A\u00020\u001D2\b\u0010\b\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001E\u0010\u001FR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001A\u0004\b!\u0010\u0012R\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001A\u0004\b\"\u0010\u0012R\u0017\u0010\u0005\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001A\u0004\b#\u0010\u0012\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/crop/math/LinearEquation;", "", "", "a", "b", "c", "<init>", "(FFF)V", "other", "LO/i;", "intersection-x-9fifI", "(Lcom/kakao/kandinsky/crop/math/LinearEquation;)LO/i;", "intersection", "point", "perpendicularIntersection-PeaRLWg", "(J)LO/i;", "perpendicularIntersection", "component1", "()F", "component2", "component3", "copy", "(FFF)Lcom/kakao/kandinsky/crop/math/LinearEquation;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "F", "getA", "getB", "getC", "Companion", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LinearEquation {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\n\u001A\u00020\u00072\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0006\u001A\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001E0\u0001¨\u0006\u000B"}, d2 = {"Lcom/kakao/kandinsky/crop/math/LinearEquation$Companion;", "", "<init>", "()V", "LO/i;", "start", "end", "Lcom/kakao/kandinsky/crop/math/LinearEquation;", "from-0a9Yr6o", "(JJ)Lcom/kakao/kandinsky/crop/math/LinearEquation;", "from", "crop_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final LinearEquation from-0a9Yr6o(long v, long v1) {
            return new LinearEquation(i.getY-impl(v) - i.getY-impl(v1), i.getX-impl(v1) - i.getX-impl(v), i.getY-impl(v1) * i.getX-impl(v) - i.getY-impl(v) * i.getX-impl(v1));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final float a;
    private final float b;
    private final float c;

    static {
        LinearEquation.Companion = new Companion(null);
    }

    public LinearEquation(float f, float f1, float f2) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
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

    public final LinearEquation copy(float f, float f1, float f2) {
        return new LinearEquation(f, f1, f2);
    }

    public static LinearEquation copy$default(LinearEquation linearEquation0, float f, float f1, float f2, int v, Object object0) {
        if((v & 1) != 0) {
            f = linearEquation0.a;
        }
        if((v & 2) != 0) {
            f1 = linearEquation0.b;
        }
        if((v & 4) != 0) {
            f2 = linearEquation0.c;
        }
        return linearEquation0.copy(f, f1, f2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LinearEquation)) {
            return false;
        }
        if(Float.compare(this.a, ((LinearEquation)object0).a) != 0) {
            return false;
        }
        return Float.compare(this.b, ((LinearEquation)object0).b) == 0 ? Float.compare(this.c, ((LinearEquation)object0).c) == 0 : false;
    }

    public final float getA() {
        return this.a;
    }

    public final float getB() {
        return this.b;
    }

    public final float getC() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.c) + e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F);
    }

    public final i intersection-x-9fifI(LinearEquation linearEquation0) {
        A.checkNotNullParameter(linearEquation0, "other");
        i i0 = i.box-impl(j.Offset((this.b * linearEquation0.c - linearEquation0.b * this.c) / (this.a * linearEquation0.b - linearEquation0.a * this.b), (this.c * linearEquation0.a - linearEquation0.c * this.a) / (this.a * linearEquation0.b - linearEquation0.a * this.b)));
        return j.isSpecified-k-4lQ0M(i0.unbox-impl()) ? i0 : null;
    }

    public final i perpendicularIntersection-PeaRLWg(long v) {
        return new LinearEquation(-this.b, this.a, i.getX-impl(v) * this.b - i.getY-impl(v) * this.a).intersection-x-9fifI(this);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LinearEquation(a=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", b=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", c=");
        return e.h(this.c, ")", stringBuilder0);
    }
}

