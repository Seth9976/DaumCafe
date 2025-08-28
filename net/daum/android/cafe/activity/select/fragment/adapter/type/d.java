package net.daum.android.cafe.activity.select.fragment.adapter.type;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Cafe;

public final class d extends g {
    public static final int $stable = 8;
    public final Cafe b;

    public d(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        super(CafeAndTableSelectAdapter.ItemType.Cafe, null);
        this.b = cafe0;
    }

    public final Cafe component1() {
        return this.b;
    }

    public final d copy(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        return new d(cafe0);
    }

    public static d copy$default(d d0, Cafe cafe0, int v, Object object0) {
        if((v & 1) != 0) {
            cafe0 = d0.b;
        }
        return d0.copy(cafe0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.b, ((d)object0).b) : false;
    }

    public final Cafe getCafe() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public String toString() {
        return "CafeType(cafe=" + this.b + ")";
    }
}

