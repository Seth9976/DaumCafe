package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserSideMenuModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profile", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "recentVisitTables", "", "Lnet/daum/android/cafe/v5/domain/model/SideMenuTableInfoModel;", "favoriteTables", "createdTables", "favoriteTableMaxCnt", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getProfile", "()Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "getRecentVisitTables", "()Ljava/util/List;", "getFavoriteTables", "getCreatedTables", "getFavoriteTableMaxCnt", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserSideMenuModel implements a {
    public static final int $stable = 8;
    private final List createdTables;
    private final int favoriteTableMaxCnt;
    private final List favoriteTables;
    private final OcafeProfileModel profile;
    private final List recentVisitTables;

    public UserSideMenuModel(OcafeProfileModel ocafeProfileModel0, List list0, List list1, List list2, int v) {
        A.checkNotNullParameter(ocafeProfileModel0, "profile");
        A.checkNotNullParameter(list0, "recentVisitTables");
        A.checkNotNullParameter(list1, "favoriteTables");
        A.checkNotNullParameter(list2, "createdTables");
        super();
        this.profile = ocafeProfileModel0;
        this.recentVisitTables = list0;
        this.favoriteTables = list1;
        this.createdTables = list2;
        this.favoriteTableMaxCnt = v;
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    public final int getFavoriteTableMaxCnt() {
        return this.favoriteTableMaxCnt;
    }

    public final List getFavoriteTables() {
        return this.favoriteTables;
    }

    public final OcafeProfileModel getProfile() {
        return this.profile;
    }

    public final List getRecentVisitTables() {
        return this.recentVisitTables;
    }
}

