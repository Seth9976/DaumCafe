package androidx.window.core;

import B.e;
import android.graphics.Rect;
import kotlin.jvm.internal.A;

public final class b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public b(int v, int v1, int v2, int v3) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
    }

    public b(Rect rect0) {
        A.checkNotNullParameter(rect0, "rect");
        this(rect0.left, rect0.top, rect0.right, rect0.bottom);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!A.areEqual(b.class, class0)) {
            return false;
        }
        if(object0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.window.core.Bounds");
        }
        if(this.a != ((b)object0).a) {
            return false;
        }
        if(this.b != ((b)object0).b) {
            return false;
        }
        return this.c == ((b)object0).c ? this.d == ((b)object0).d : false;
    }

    public final int getBottom() {
        return this.d;
    }

    public final int getHeight() {
        return this.d - this.b;
    }

    public final int getLeft() {
        return this.a;
    }

    public final int getRight() {
        return this.c;
    }

    public final int getTop() {
        return this.b;
    }

    public final int getWidth() {
        return this.c - this.a;
    }

    @Override
    public int hashCode() {
        return ((this.a * 0x1F + this.b) * 0x1F + this.c) * 0x1F + this.d;
    }

    public final boolean isEmpty() {
        return this.getHeight() == 0 || this.getWidth() == 0;
    }

    public final boolean isZero() {
        return this.getHeight() == 0 && this.getWidth() == 0;
    }

    public final Rect toRect() {
        return new Rect(this.a, this.b, this.c, this.d);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(b.class.getSimpleName());
        stringBuilder0.append(" { [");
        stringBuilder0.append(this.a);
        stringBuilder0.append(',');
        stringBuilder0.append(this.b);
        stringBuilder0.append(',');
        stringBuilder0.append(this.c);
        stringBuilder0.append(',');
        return e.l(this.d, "] }", stringBuilder0);
    }
}

