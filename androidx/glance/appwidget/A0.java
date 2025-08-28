package androidx.glance.appwidget;

import androidx.compose.animation.j0;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a0 {
    public static final int $stable = 8;
    public final int a;
    public final int b;
    public final Map c;

    public a0() {
        this(0, 0, null, 7, null);
    }

    public a0(int v, int v1, Map map0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = map0;
    }

    public a0(int v, int v1, Map map0, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = -1;
        }
        if((v2 & 2) != 0) {
            v1 = -1;
        }
        if((v2 & 4) != 0) {
            map0 = G0.emptyMap();
        }
        this(v, v1, map0);
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final Map component3() {
        return this.c;
    }

    public final a0 copy(int v, int v1, Map map0) {
        return new a0(v, v1, map0);
    }

    public static a0 copy$default(a0 a00, int v, int v1, Map map0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = a00.a;
        }
        if((v2 & 2) != 0) {
            v1 = a00.b;
        }
        if((v2 & 4) != 0) {
            map0 = a00.c;
        }
        return a00.copy(v, v1, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a0)) {
            return false;
        }
        if(this.a != ((a0)object0).a) {
            return false;
        }
        return this.b == ((a0)object0).b ? A.areEqual(this.c, ((a0)object0).c) : false;
    }

    public final Map getChildren() {
        return this.c;
    }

    public final int getComplexViewId() {
        return this.b;
    }

    public final int getMainViewId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.c(this.b, this.a * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        return "InsertedViewInfo(mainViewId=" + this.a + ", complexViewId=" + this.b + ", children=" + this.c + ')';
    }
}

