package net.daum.android.cafe.favorite;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class a extends f {
    public static final int $stable;
    public final FavoriteState d;
    public final FavoriteToggleType e;
    public final String f;
    public final String g;
    public final String h;

    public a(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1, String s2) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        A.checkNotNullParameter(s2, "fldId");
        super(favoriteState0, favoriteToggleType0, null);
        this.d = favoriteState0;
        this.e = favoriteToggleType0;
        this.f = s;
        this.g = s1;
        this.h = s2;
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

    public final String component5() {
        return this.h;
    }

    public final a copy(FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1, String s2) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(favoriteToggleType0, "toggleType");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        A.checkNotNullParameter(s2, "fldId");
        return new a(favoriteState0, favoriteToggleType0, s, s1, s2);
    }

    public static a copy$default(a a0, FavoriteState favoriteState0, FavoriteToggleType favoriteToggleType0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteState0 = a0.d;
        }
        if((v & 2) != 0) {
            favoriteToggleType0 = a0.e;
        }
        if((v & 4) != 0) {
            s = a0.f;
        }
        if((v & 8) != 0) {
            s1 = a0.g;
        }
        if((v & 16) != 0) {
            s2 = a0.h;
        }
        return a0.copy(favoriteState0, favoriteToggleType0, s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        if(!A.areEqual(this.d, ((a)object0).d)) {
            return false;
        }
        if(this.e != ((a)object0).e) {
            return false;
        }
        if(!A.areEqual(this.f, ((a)object0).f)) {
            return false;
        }
        return A.areEqual(this.g, ((a)object0).g) ? A.areEqual(this.h, ((a)object0).h) : false;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteState getBeforeState() {
        return this.d;
    }

    public final String getFldId() {
        return this.h;
    }

    public final String getGrpCode() {
        return this.f;
    }

    public final String getGrpId() {
        return this.g;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteToggleType getToggleType() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return this.h.hashCode() + j0.e(j0.e((this.e.hashCode() + this.d.hashCode() * 0x1F) * 0x1F, 0x1F, this.f), 0x1F, this.g);
    }

    public final boolean shouldRequestDelete() {
        return A.areEqual(this.getAfterState(), None.INSTANCE);
    }

    public final boolean shouldRequestInsert() {
        return A.areEqual(this.getBeforeState(), None.INSTANCE);
    }

    // 去混淆评级： 低(20)
    public final boolean shouldRequestModify() {
        return this.getBeforeState().isFavorite() && this.getAfterState().isFavorite();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Board(beforeState=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", toggleType=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", grpCode=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", grpId=");
        stringBuilder0.append(this.g);
        stringBuilder0.append(", fldId=");
        return j0.r(stringBuilder0, this.h, ")");
    }
}

