package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;

public final class v implements x {
    public static final int $stable = 8;
    public final long a;
    public final FavoriteState b;

    public v(long v, FavoriteState favoriteState0) {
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

    public final v copy(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        return new v(v, favoriteState0);
    }

    public static v copy$default(v v0, long v1, FavoriteState favoriteState0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v1 = v0.a;
        }
        if((v2 & 2) != 0) {
            favoriteState0 = v0.b;
        }
        return v0.copy(v1, favoriteState0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return this.a == ((v)object0).a ? A.areEqual(this.b, ((v)object0).b) : false;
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
        return "Subscribe(tableId=" + this.a + ", favoriteState=" + this.b + ")";
    }
}

