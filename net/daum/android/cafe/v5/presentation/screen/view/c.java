package net.daum.android.cafe.v5.presentation.screen.view;

import B.e;
import kotlin.jvm.internal.s;

public final class c {
    public static final int $stable;
    public final int a;
    public final float b;
    public final int c;

    public c() {
        this(0, 0.0f, 0, 7, null);
    }

    public c(int v, float f, int v1) {
        super();
        this.a = v;
        this.b = f;
        this.c = v1;
    }

    public c(int v, float f, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            f = 0.0f;
        }
        if((v2 & 4) != 0) {
            v1 = 0;
        }
        this(v, f, v1);
    }

    public final int component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final c copy(int v, float f, int v1) {
        return new c(v, f, v1);
    }

    public static c copy$default(c c0, int v, float f, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = c0.a;
        }
        if((v2 & 2) != 0) {
            f = c0.b;
        }
        if((v2 & 4) != 0) {
            v1 = c0.c;
        }
        return c0.copy(v, f, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(this.a != ((c)object0).a) {
            return false;
        }
        return Float.compare(this.b, ((c)object0).b) == 0 ? this.c == ((c)object0).c : false;
    }

    public final int getCurrentPage() {
        return this.a;
    }

    public final float getCurrentPageOffsetFraction() {
        return this.b;
    }

    public final int getPageCount() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.c + e.a(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PagerState(currentPage=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", currentPageOffsetFraction=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", pageCount=");
        return e.l(this.c, ")", stringBuilder0);
    }
}

