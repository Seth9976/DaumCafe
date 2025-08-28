package net.daum.android.cafe.activity.popular.adapter;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.popular.PopularCategoryType;

public final class h implements j {
    public static final int $stable;
    public final int a;
    public final PopularCategoryType b;

    public h(int v, PopularCategoryType popularCategoryType0) {
        A.checkNotNullParameter(popularCategoryType0, "categoryType");
        super();
        this.a = v;
        this.b = popularCategoryType0;
    }

    public final int component1() {
        return this.a;
    }

    public final PopularCategoryType component2() {
        return this.b;
    }

    public final h copy(int v, PopularCategoryType popularCategoryType0) {
        A.checkNotNullParameter(popularCategoryType0, "categoryType");
        return new h(v, popularCategoryType0);
    }

    public static h copy$default(h h0, int v, PopularCategoryType popularCategoryType0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        if((v1 & 2) != 0) {
            popularCategoryType0 = h0.b;
        }
        return h0.copy(v, popularCategoryType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof h)) {
            return false;
        }
        return this.a == ((h)object0).a ? this.b == ((h)object0).b : false;
    }

    public final PopularCategoryType getCategoryType() {
        return this.b;
    }

    public final int getPosition() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a * 0x1F;
    }

    @Override
    public String toString() {
        return "RefreshTableList(position=" + this.a + ", categoryType=" + this.b + ")";
    }
}

