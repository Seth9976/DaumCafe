package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J1\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00052\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\fR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\f¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SideMenuTableInfoModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/SideMenuTableModel;", "isExistNewPost", "", "isFavorite", "newPostAlimOn", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/SideMenuTableModel;ZZZ)V", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/SideMenuTableModel;", "()Z", "getNewPostAlimOn", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SideMenuTableInfoModel implements a {
    public static final int $stable;
    private final boolean isExistNewPost;
    private final boolean isFavorite;
    private final boolean newPostAlimOn;
    private final SideMenuTableModel table;

    public SideMenuTableInfoModel(SideMenuTableModel sideMenuTableModel0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(sideMenuTableModel0, "table");
        super();
        this.table = sideMenuTableModel0;
        this.isExistNewPost = z;
        this.isFavorite = z1;
        this.newPostAlimOn = z2;
    }

    public final SideMenuTableModel component1() {
        return this.table;
    }

    public final boolean component2() {
        return this.isExistNewPost;
    }

    public final boolean component3() {
        return this.isFavorite;
    }

    public final boolean component4() {
        return this.newPostAlimOn;
    }

    public final SideMenuTableInfoModel copy(SideMenuTableModel sideMenuTableModel0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(sideMenuTableModel0, "table");
        return new SideMenuTableInfoModel(sideMenuTableModel0, z, z1, z2);
    }

    public static SideMenuTableInfoModel copy$default(SideMenuTableInfoModel sideMenuTableInfoModel0, SideMenuTableModel sideMenuTableModel0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            sideMenuTableModel0 = sideMenuTableInfoModel0.table;
        }
        if((v & 2) != 0) {
            z = sideMenuTableInfoModel0.isExistNewPost;
        }
        if((v & 4) != 0) {
            z1 = sideMenuTableInfoModel0.isFavorite;
        }
        if((v & 8) != 0) {
            z2 = sideMenuTableInfoModel0.newPostAlimOn;
        }
        return sideMenuTableInfoModel0.copy(sideMenuTableModel0, z, z1, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SideMenuTableInfoModel)) {
            return false;
        }
        if(!A.areEqual(this.table, ((SideMenuTableInfoModel)object0).table)) {
            return false;
        }
        if(this.isExistNewPost != ((SideMenuTableInfoModel)object0).isExistNewPost) {
            return false;
        }
        return this.isFavorite == ((SideMenuTableInfoModel)object0).isFavorite ? this.newPostAlimOn == ((SideMenuTableInfoModel)object0).newPostAlimOn : false;
    }

    public final boolean getNewPostAlimOn() {
        return this.newPostAlimOn;
    }

    public final SideMenuTableModel getTable() {
        return this.table;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.newPostAlimOn) + j0.f(j0.f(this.table.hashCode() * 0x1F, 0x1F, this.isExistNewPost), 0x1F, this.isFavorite);
    }

    public final boolean isExistNewPost() {
        return this.isExistNewPost;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    @Override
    public String toString() {
        return "SideMenuTableInfoModel(table=" + this.table + ", isExistNewPost=" + this.isExistNewPost + ", isFavorite=" + this.isFavorite + ", newPostAlimOn=" + this.newPostAlimOn + ")";
    }
}

