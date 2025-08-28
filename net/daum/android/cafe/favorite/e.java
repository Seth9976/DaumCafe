package net.daum.android.cafe.favorite;

import kotlin.jvm.internal.A;

public final class e extends f {
    public static final int $stable;
    public final FavoriteState d;
    public final FavoriteToggleType e;
    public final long f;

    public e(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, long v) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        super(favoriteState0, favoriteToggleType0, null);
        this.d = favoriteState0;
        this.e = favoriteToggleType0;
        this.f = v;
    }

    public final FavoriteState component1() {
        return this.d;
    }

    public final FavoriteToggleType component2() {
        return this.e;
    }

    public final long component3() {
        return this.f;
    }

    public final e copy(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, long v) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        return new e(favoriteState0, favoriteToggleType0, v);
    }

    public static e copy$default(e e0, FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            favoriteState0 = e0.d;
        }
        if((v1 & 2) != 0) {
            favoriteToggleType0 = e0.e;
        }
        if((v1 & 4) != 0) {
            v = e0.f;
        }
        return e0.copy(favoriteState0, favoriteToggleType0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.d, ((e)object0).d)) {
            return false;
        }
        return this.e == ((e)object0).e ? this.f == ((e)object0).f : false;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteState getBeforeState() {
        return this.d;
    }

    public final long getTableId() {
        return this.f;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteToggleType getToggleType() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.f) + (this.e.hashCode() + this.d.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Otable(beforeState=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", toggleType=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", tableId=");
        return B.e.n(this.f, ")", stringBuilder0);
    }
}

