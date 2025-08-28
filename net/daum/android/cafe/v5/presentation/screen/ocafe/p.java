package net.daum.android.cafe.v5.presentation.screen.ocafe;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class p extends s {
    public static final int $stable = 8;
    public final List a;

    public p(List list0) {
        A.checkNotNullParameter(list0, "items");
        super(null);
        this.a = list0;
    }

    public final List component1() {
        return this.a;
    }

    public final p copy(List list0) {
        A.checkNotNullParameter(list0, "items");
        return new p(list0);
    }

    public static p copy$default(p p0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = p0.a;
        }
        return p0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof p ? A.areEqual(this.a, ((p)object0).a) : false;
    }

    public final List getItems() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("LoadAd(items="), this.a, ")");
    }
}

