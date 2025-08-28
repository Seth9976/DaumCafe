package net.daum.android.cafe.favorite;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.CafeDataModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00010B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BB\u0011\b\u0012\u0012\u0006\u0010\f\u001A\u00020\r¢\u0006\u0004\b\n\u0010\u000EB\u0019\b\u0012\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\n\u0010\u0011J\u0006\u0010\u001D\u001A\u00020\u0006J\u0006\u0010\u001E\u001A\u00020\u0006J\t\u0010\u001F\u001A\u00020\u0004HÆ\u0003J\t\u0010 \u001A\u00020\u0006HÆ\u0003J\t\u0010!\u001A\u00020\bHÆ\u0003J\t\u0010\"\u001A\u00020\bHÆ\u0003J1\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\bHÆ\u0001J\u0006\u0010$\u001A\u00020%J\u0013\u0010&\u001A\u00020\u00062\b\u0010\'\u001A\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001A\u00020%HÖ\u0001J\t\u0010*\u001A\u00020\bHÖ\u0001J\u0016\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020%R\u0014\u0010\u0003\u001A\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u001A\u0010\u0005\u001A\u00020\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0005\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001A\u0010\u0007\u001A\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u001A\u0010\t\u001A\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0018\"\u0004\b\u001C\u0010\u001A¨\u00061"}, d2 = {"Lnet/daum/android/cafe/favorite/FavoriteActionInfo$Cafe;", "Landroid/os/Parcelable;", "Lnet/daum/android/cafe/favorite/FavoriteActionInfo;", "beforeState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "isMember", "", "grpCode", "", "grpId", "<init>", "(Lnet/daum/android/cafe/favorite/FavoriteState;ZLjava/lang/String;Ljava/lang/String;)V", "model", "Lnet/daum/android/cafe/model/CafeDataModel;", "(Lnet/daum/android/cafe/model/CafeDataModel;)V", "cafe", "Lnet/daum/android/cafe/model/Cafe;", "(Lnet/daum/android/cafe/model/Cafe;Z)V", "getBeforeState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "()Z", "setMember", "(Z)V", "getGrpCode", "()Ljava/lang/String;", "setGrpCode", "(Ljava/lang/String;)V", "getGrpId", "setGrpId", "shouldRequestInsert", "shouldRequestDelete", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteActionInfo.Cafe extends f implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final b Companion;
    public final FavoriteState d;
    public boolean e;
    public String f;
    public String g;

    static {
        FavoriteActionInfo.Cafe.Companion = new b(null);
        FavoriteActionInfo.Cafe.CREATOR = new c();
        FavoriteActionInfo.Cafe.$stable = 8;
    }

    public FavoriteActionInfo.Cafe(FavoriteState favoriteState0, boolean z, String s, String s1) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        super(favoriteState0, FavoriteToggleType.Favorite, null);
        this.d = favoriteState0;
        this.e = z;
        this.f = s;
        this.g = s1;
    }

    public FavoriteActionInfo.Cafe(Cafe cafe0, boolean z, s s0) {
        UnSubscribed favoriteState$Favorite$UnSubscribed0 = cafe0.isFavorite() ? UnSubscribed.INSTANCE : None.INSTANCE;
        String s1 = cafe0.getGrpcode();
        A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
        String s2 = cafe0.getGrpid();
        A.checkNotNullExpressionValue(s2, "getGrpid(...)");
        this(favoriteState$Favorite$UnSubscribed0, z, s1, s2);
    }

    public FavoriteActionInfo.Cafe(CafeDataModel cafeDataModel0, s s0) {
        UnSubscribed favoriteState$Favorite$UnSubscribed0 = cafeDataModel0.isFavorite() ? UnSubscribed.INSTANCE : None.INSTANCE;
        boolean z = cafeDataModel0.isMember();
        String s1 = cafeDataModel0.getCafeInfo().getGrpcode();
        A.checkNotNullExpressionValue(s1, "getGrpcode(...)");
        this(favoriteState$Favorite$UnSubscribed0, z, s1, cafeDataModel0.getGrpid());
    }

    public final FavoriteState component1() {
        return this.d;
    }

    public final boolean component2() {
        return this.e;
    }

    public final String component3() {
        return this.f;
    }

    public final String component4() {
        return this.g;
    }

    public final FavoriteActionInfo.Cafe copy(FavoriteState favoriteState0, boolean z, String s, String s1) {
        A.checkNotNullParameter(favoriteState0, "beforeState");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpId");
        return new FavoriteActionInfo.Cafe(favoriteState0, z, s, s1);
    }

    public static FavoriteActionInfo.Cafe copy$default(FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0, FavoriteState favoriteState0, boolean z, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            favoriteState0 = favoriteActionInfo$Cafe0.d;
        }
        if((v & 2) != 0) {
            z = favoriteActionInfo$Cafe0.e;
        }
        if((v & 4) != 0) {
            s = favoriteActionInfo$Cafe0.f;
        }
        if((v & 8) != 0) {
            s1 = favoriteActionInfo$Cafe0.g;
        }
        return favoriteActionInfo$Cafe0.copy(favoriteState0, z, s, s1);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FavoriteActionInfo.Cafe)) {
            return false;
        }
        if(!A.areEqual(this.d, ((FavoriteActionInfo.Cafe)object0).d)) {
            return false;
        }
        if(this.e != ((FavoriteActionInfo.Cafe)object0).e) {
            return false;
        }
        return A.areEqual(this.f, ((FavoriteActionInfo.Cafe)object0).f) ? A.areEqual(this.g, ((FavoriteActionInfo.Cafe)object0).g) : false;
    }

    @Override  // net.daum.android.cafe.favorite.f
    public FavoriteState getBeforeState() {
        return this.d;
    }

    public final String getGrpCode() {
        return this.f;
    }

    public final String getGrpId() {
        return this.g;
    }

    @Override
    public int hashCode() {
        return this.g.hashCode() + j0.e(j0.f(this.d.hashCode() * 0x1F, 0x1F, this.e), 0x1F, this.f);
    }

    public final boolean isMember() {
        return this.e;
    }

    public final void setGrpCode(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.f = s;
    }

    public final void setGrpId(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.g = s;
    }

    public final void setMember(boolean z) {
        this.e = z;
    }

    public final boolean shouldRequestDelete() {
        return A.areEqual(this.getAfterState(), None.INSTANCE);
    }

    public final boolean shouldRequestInsert() {
        return A.areEqual(this.getBeforeState(), None.INSTANCE);
    }

    @Override
    public String toString() {
        boolean z = this.e;
        String s = this.f;
        String s1 = this.g;
        StringBuilder stringBuilder0 = new StringBuilder("Cafe(beforeState=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", isMember=");
        stringBuilder0.append(z);
        stringBuilder0.append(", grpCode=");
        return a.t(stringBuilder0, s, ", grpId=", s1, ")");
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeParcelable(this.d, v);
        parcel0.writeInt(((int)this.e));
        parcel0.writeString(this.f);
        parcel0.writeString(this.g);
    }
}

