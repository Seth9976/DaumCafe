package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;

public final class n implements x {
    public static final int $stable = 8;
    public final long a;
    public final FavoriteState b;

    public n(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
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

    public final n copy(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        return new n(v, favoriteState0);
    }

    public static n copy$default(n n0, long v, FavoriteState favoriteState0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = n0.a;
        }
        if((v1 & 2) != 0) {
            favoriteState0 = n0.b;
        }
        return n0.copy(v, favoriteState0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof n)) {
            return false;
        }
        return this.a == ((n)object0).a ? A.areEqual(this.b, ((n)object0).b) : false;
    }

    public final FavoriteState getFavoriteState() {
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
        return "Favorite(tableId=" + this.a + ", favoriteState=" + this.b + ")";
    }
}

