package net.daum.android.cafe.activity.popular.adapter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCategory;

public final class c implements j {
    public static final int $stable = 8;
    public final PopularCategory a;
    public final PopularCard b;

    public c(PopularCategory popularCategory0, PopularCard popularCard0) {
        A.checkNotNullParameter(popularCategory0, "category");
        A.checkNotNullParameter(popularCard0, "card");
        super();
        this.a = popularCategory0;
        this.b = popularCard0;
    }

    public final PopularCategory component1() {
        return this.a;
    }

    public final PopularCard component2() {
        return this.b;
    }

    public final c copy(PopularCategory popularCategory0, PopularCard popularCard0) {
        A.checkNotNullParameter(popularCategory0, "category");
        A.checkNotNullParameter(popularCard0, "card");
        return new c(popularCategory0, popularCard0);
    }

    public static c copy$default(c c0, PopularCategory popularCategory0, PopularCard popularCard0, int v, Object object0) {
        if((v & 1) != 0) {
            popularCategory0 = c0.a;
        }
        if((v & 2) != 0) {
            popularCard0 = c0.b;
        }
        return c0.copy(popularCategory0, popularCard0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        return A.areEqual(this.a, ((c)object0).a) ? A.areEqual(this.b, ((c)object0).b) : false;
    }

    public final PopularCard getCard() {
        return this.b;
    }

    public final PopularCategory getCategory() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "ClickItem(category=" + this.a + ", card=" + this.b + ")";
    }
}

