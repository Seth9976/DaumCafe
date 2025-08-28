package Vc;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.InitNotice;

public final class x implements N {
    public static final int $stable = 8;
    public final InitNotice a;

    public x(InitNotice initNotice0) {
        A.checkNotNullParameter(initNotice0, "notice");
        super();
        this.a = initNotice0;
    }

    public final InitNotice component1() {
        return this.a;
    }

    public final x copy(InitNotice initNotice0) {
        A.checkNotNullParameter(initNotice0, "notice");
        return new x(initNotice0);
    }

    public static x copy$default(x x0, InitNotice initNotice0, int v, Object object0) {
        if((v & 1) != 0) {
            initNotice0 = x0.a;
        }
        return x0.copy(initNotice0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof x ? A.areEqual(this.a, ((x)object0).a) : false;
    }

    public final InitNotice getNotice() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "GoNoticePage(notice=" + this.a + ")";
    }
}

