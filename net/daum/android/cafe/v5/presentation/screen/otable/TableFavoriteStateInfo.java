package net.daum.android.cafe.v5.presentation.screen.otable;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0006\u0010\u000F\u001A\u00020\u0010J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u0010R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/TableFavoriteStateInfo;", "Landroid/os/Parcelable;", "tableId", "", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "<init>", "(JLnet/daum/android/cafe/favorite/FavoriteState;)V", "getTableId", "()J", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableFavoriteStateInfo implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public final long b;
    public final FavoriteState c;

    static {
        TableFavoriteStateInfo.CREATOR = new S();
    }

    public TableFavoriteStateInfo(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        super();
        this.b = v;
        this.c = favoriteState0;
    }

    public final long component1() {
        return this.b;
    }

    public final FavoriteState component2() {
        return this.c;
    }

    public final TableFavoriteStateInfo copy(long v, FavoriteState favoriteState0) {
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        return new TableFavoriteStateInfo(v, favoriteState0);
    }

    public static TableFavoriteStateInfo copy$default(TableFavoriteStateInfo tableFavoriteStateInfo0, long v, FavoriteState favoriteState0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableFavoriteStateInfo0.b;
        }
        if((v1 & 2) != 0) {
            favoriteState0 = tableFavoriteStateInfo0.c;
        }
        return tableFavoriteStateInfo0.copy(v, favoriteState0);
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
        if(!(object0 instanceof TableFavoriteStateInfo)) {
            return false;
        }
        return this.b == ((TableFavoriteStateInfo)object0).b ? A.areEqual(this.c, ((TableFavoriteStateInfo)object0).c) : false;
    }

    public final FavoriteState getFavoriteState() {
        return this.c;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + Long.hashCode(this.b) * 0x1F;
    }

    @Override
    public String toString() {
        return "TableFavoriteStateInfo(tableId=" + this.b + ", favoriteState=" + this.c + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeLong(this.b);
        parcel0.writeParcelable(this.c, v);
    }
}

