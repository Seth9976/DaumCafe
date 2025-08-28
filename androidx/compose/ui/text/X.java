package androidx.compose.ui.text;

import B.e;
import O.i;
import O.j;
import O.l;
import Z7.B;
import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.r;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class x {
    public static final int $stable = 8;
    public final w a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public float f;
    public float g;

    public x(w w0, int v, int v1, int v2, int v3, float f, float f1) {
        super();
        this.a = w0;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = f;
        this.g = f1;
    }

    public x(w w0, int v, int v1, int v2, int v3, float f, float f1, int v4, s s0) {
        this(w0, v, v1, ((v4 & 8) == 0 ? v2 : -1), ((v4 & 16) == 0 ? v3 : -1), ((v4 & 0x20) == 0 ? f : -1.0f), ((v4 & 0x40) == 0 ? f1 : -1.0f));
    }

    public final w component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final float component6() {
        return this.f;
    }

    public final float component7() {
        return this.g;
    }

    public final x copy(w w0, int v, int v1, int v2, int v3, float f, float f1) {
        return new x(w0, v, v1, v2, v3, f, f1);
    }

    public static x copy$default(x x0, w w0, int v, int v1, int v2, int v3, float f, float f1, int v4, Object object0) {
        if((v4 & 1) != 0) {
            w0 = x0.a;
        }
        if((v4 & 2) != 0) {
            v = x0.b;
        }
        if((v4 & 4) != 0) {
            v1 = x0.c;
        }
        if((v4 & 8) != 0) {
            v2 = x0.d;
        }
        if((v4 & 16) != 0) {
            v3 = x0.e;
        }
        if((v4 & 0x20) != 0) {
            f = x0.f;
        }
        if((v4 & 0x40) != 0) {
            f1 = x0.g;
        }
        return x0.copy(w0, v, v1, v2, v3, f, f1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(!A.areEqual(this.a, ((x)object0).a)) {
            return false;
        }
        if(this.b != ((x)object0).b) {
            return false;
        }
        if(this.c != ((x)object0).c) {
            return false;
        }
        if(this.d != ((x)object0).d) {
            return false;
        }
        if(this.e != ((x)object0).e) {
            return false;
        }
        return Float.compare(this.f, ((x)object0).f) == 0 ? Float.compare(this.g, ((x)object0).g) == 0 : false;
    }

    public final float getBottom() {
        return this.g;
    }

    public final int getEndIndex() {
        return this.c;
    }

    public final int getEndLineIndex() {
        return this.e;
    }

    public final int getLength() {
        return this.c - this.b;
    }

    public final w getParagraph() {
        return this.a;
    }

    public final int getStartIndex() {
        return this.b;
    }

    public final int getStartLineIndex() {
        return this.d;
    }

    public final float getTop() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.g) + e.a(this.f, j0.c(this.e, j0.c(this.d, j0.c(this.c, j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F), 0x1F), 0x1F), 0x1F), 0x1F);
    }

    public final void setBottom(float f) {
        this.g = f;
    }

    public final void setEndLineIndex(int v) {
        this.e = v;
    }

    public final void setStartLineIndex(int v) {
        this.d = v;
    }

    public final void setTop(float f) {
        this.f = f;
    }

    public final l toGlobal(l l0) {
        return l0.translate-k-4lQ0M(j.Offset(0.0f, this.f));
    }

    public final U0 toGlobal(U0 u00) {
        ((r)u00).translate-k-4lQ0M(j.Offset(0.0f, this.f));
        return (r)u00;
    }

    public final long toGlobal-xdX6-G0(long v, boolean z) {
        if(z) {
            return h0.equals-impl0(v, h0.Companion.getZero-d9O1mEE()) ? h0.Companion.getZero-d9O1mEE() : i0.TextRange(this.toGlobalIndex(h0.getStart-impl(v)), this.toGlobalIndex(h0.getEnd-impl(v)));
        }
        return i0.TextRange(this.toGlobalIndex(h0.getStart-impl(v)), this.toGlobalIndex(h0.getEnd-impl(v)));
    }

    public static long toGlobal-xdX6-G0$default(x x0, long v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = true;
        }
        return x0.toGlobal-xdX6-G0(v, z);
    }

    public final int toGlobalIndex(int v) {
        return v + this.b;
    }

    public final int toGlobalLineIndex(int v) {
        return v + this.d;
    }

    public final float toGlobalYPosition(float f) {
        return f + this.f;
    }

    public final l toLocal(l l0) {
        return l0.translate-k-4lQ0M(j.Offset(0.0f, -this.f));
    }

    public final long toLocal-MK-Hz9U(long v) {
        return j.Offset(i.getX-impl(v), i.getY-impl(v) - this.f);
    }

    public final int toLocalIndex(int v) {
        return B.coerceIn(v, this.b, this.c) - this.b;
    }

    public final int toLocalLineIndex(int v) {
        return v - this.d;
    }

    public final float toLocalYPosition(float f) {
        return f - this.f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ParagraphInfo(paragraph=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", startIndex=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", endIndex=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", startLineIndex=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", endLineIndex=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", top=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", bottom=");
        return e.q(stringBuilder0, this.g, ')');
    }
}

