package net.daum.android.cafe.activity.popular.adapter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.popular.PopularContent;

public final class d implements j {
    public static final int $stable = 8;
    public final PopularContent a;

    public d(PopularContent popularContent0) {
        A.checkNotNullParameter(popularContent0, "content");
        super();
        this.a = popularContent0;
    }

    public final PopularContent component1() {
        return this.a;
    }

    public final d copy(PopularContent popularContent0) {
        A.checkNotNullParameter(popularContent0, "content");
        return new d(popularContent0);
    }

    public static d copy$default(d d0, PopularContent popularContent0, int v, Object object0) {
        if((v & 1) != 0) {
            popularContent0 = d0.a;
        }
        return d0.copy(popularContent0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
    }

    public final PopularContent getContent() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "ClickTableListInnerItem(content=" + this.a + ")";
    }
}

