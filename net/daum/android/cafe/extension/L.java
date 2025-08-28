package net.daum.android.cafe.extension;

import U7.a;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class l {
    public static final int $stable;
    public final int a;
    public final int b;
    public final a c;

    public l(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "action");
        super();
        this.a = v;
        this.b = v1;
        this.c = a0;
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final a component3() {
        return this.c;
    }

    public final l copy(int v, int v1, a a0) {
        A.checkNotNullParameter(a0, "action");
        return new l(v, v1, a0);
    }

    public static l copy$default(l l0, int v, int v1, a a0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = l0.a;
        }
        if((v2 & 2) != 0) {
            v1 = l0.b;
        }
        if((v2 & 4) != 0) {
            a0 = l0.c;
        }
        return l0.copy(v, v1, a0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof l)) {
            return false;
        }
        if(this.a != ((l)object0).a) {
            return false;
        }
        return this.b == ((l)object0).b ? A.areEqual(this.c, ((l)object0).c) : false;
    }

    public final a getAction() {
        return this.c;
    }

    public final int getActionIdRes() {
        return this.a;
    }

    public final int getActionNameRes() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "CustomAction(actionIdRes=" + this.a + ", actionNameRes=" + this.b + ", action=" + this.c + ")";
    }
}

