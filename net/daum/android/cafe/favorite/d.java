package net.daum.android.cafe.favorite;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class d extends f {
    public static final int $stable;
    public final FavoriteState d;
    public final FavoriteToggleType e;
    public final String f;
    public final String g;

    public d(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        super(favoriteState0, favoriteToggleType0, null);
        this.d = favoriteState0;
        this.e = favoriteToggleType0;
        this.f = s;
        this.g = s1;
    }

    public final FavoriteState component1() {
        return this.d;
    }

    public final FavoriteToggleType component2() {
        return this.e;
    }

    public final String component3() {
        return this.f;
    }

    public final String component4() {
        return this.g;
    }

    public final d copy(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        return new d(favoriteState0, favoriteToggleType0, s, s1);
    }

    public static d copy$default(d d0, FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteState0 = d0.d;
        }
        if((v & 2) != 0) {
            favoriteToggleType0 = d0.e;
        }
        if((v & 4) != 0) {
            s = d0.f;
        }
        if((v & 8) != 0) {
            s1 = d0.g;
        }
        return d0.copy(favoriteState0, favoriteToggleType0, s, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!A.areEqual(this.d, ((d)object0).d)) {
            return false;
        }
        if(this.e != ((d)object0).e) {
            return false;
        }
        return A.areEqual(this.f, ((d)object0).f) ? A.areEqual(this.g, ((d)object0).g) : false;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteState getBeforeState() {
        return this.d;
    }

    public final String getGrpCode() {
        return this.f;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteToggleType getToggleType() {
        return this.e;
    }

    public final String getUserId() {
        return this.g;
    }

    @Override
    public int hashCode() {
        return this.g.hashCode() + j0.e((this.e.hashCode() + this.d.hashCode() * 0x1F) * 0x1F, 0x1F, this.f);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Friend(beforeState=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", toggleType=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", grpCode=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", userId=");
        return j0.r(stringBuilder0, this.g, ")");
    }
}

