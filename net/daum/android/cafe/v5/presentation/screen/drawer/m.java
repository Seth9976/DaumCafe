package net.daum.android.cafe.v5.presentation.screen.drawer;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;

public final class m implements n {
    public static final int $stable = 8;
    public final long a;
    public final FavoriteState b;

    public m(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "currentState");
        super();
        this.a = v;
        this.b = favoriteState0;
    }

    public final long component1() {
        return this.a;
    }

    public final FavoriteState component2() {
        return this.b;
    }

    public final m copy(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "currentState");
        return new m(v, favoriteState0);
    }

    public static m copy$default(m m0, long v, FavoriteState favoriteState0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = m0.a;
        }
        if((v1 & 2) != 0) {
            favoriteState0 = m0.b;
        }
        return m0.copy(v, favoriteState0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof m)) {
            return false;
        }
        return this.a == ((m)object0).a ? A.areEqual(this.b, ((m)object0).b) : false;
    }

    public final FavoriteState getCurrentState() {
        return this.b;
    }

    public final long getTableId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + Long.hashCode(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "ToggleSubscribe(tableId=" + this.a + ", currentState=" + this.b + ")";
    }
}

