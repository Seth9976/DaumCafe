package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public final class f extends g {
    public static final int $stable = 8;
    public final List a;

    public f(List list0) {
        A.checkNotNullParameter(list0, "adItems");
        super(null);
        this.a = list0;
    }

    public final List component1() {
        return this.a;
    }

    public final f copy(List list0) {
        A.checkNotNullParameter(list0, "adItems");
        return new f(list0);
    }

    public static f copy$default(f f0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = f0.a;
        }
        return f0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof f ? A.areEqual(this.a, ((f)object0).a) : false;
    }

    public final List getAdItems() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return d.d(new StringBuilder("LoadAd(adItems="), this.a, ")");
    }
}

