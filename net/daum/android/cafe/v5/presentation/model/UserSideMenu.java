package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.SideMenuTableInfoModel;
import net.daum.android.cafe.v5.domain.model.UserSideMenuModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B;\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0017\u001A\u00020\u0018R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\u0011\u001A\u00020\u00128F¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000E¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserSideMenu;", "", "profile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "recentVisitTables", "", "Lnet/daum/android/cafe/v5/presentation/model/SideMenuTableInfo;", "favoriteTables", "createdTables", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "getRecentVisitTables", "()Ljava/util/List;", "getFavoriteTables", "getCreatedTables", "isTablesEmpty", "", "()Z", "allTables", "getAllTables", "getSearchResultTables", "keyword", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserSideMenu {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\u0006\u0010\b\u001A\u00020\u0003¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserSideMenu$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/UserSideMenuModel;", "Lnet/daum/android/cafe/v5/presentation/model/UserSideMenu;", "<init>", "()V", "from", "model", "empty", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UserSideMenu empty() {
            return new UserSideMenu(null, h0.emptyList(), h0.emptyList(), h0.emptyList());
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((UserSideMenuModel)a0));
        }

        public UserSideMenu from(UserSideMenuModel userSideMenuModel0) {
            A.checkNotNullParameter(userSideMenuModel0, "model");
            OcafeProfile ocafeProfile0 = OcafeProfile.Companion.from(userSideMenuModel0.getProfile());
            Iterable iterable0 = userSideMenuModel0.getCreatedTables();
            net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo.Companion sideMenuTableInfo$Companion0 = SideMenuTableInfo.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(sideMenuTableInfo$Companion0.from(((SideMenuTableInfoModel)object0)));
            }
            Iterable iterable1 = userSideMenuModel0.getRecentVisitTables();
            net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo.Companion sideMenuTableInfo$Companion1 = SideMenuTableInfo.Companion;
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList1.add(sideMenuTableInfo$Companion1.from(((SideMenuTableInfoModel)object1)));
            }
            Iterable iterable2 = userSideMenuModel0.getFavoriteTables();
            net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo.Companion sideMenuTableInfo$Companion2 = SideMenuTableInfo.Companion;
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(iterable2, 10));
            for(Object object2: iterable2) {
                arrayList2.add(sideMenuTableInfo$Companion2.from(((SideMenuTableInfoModel)object2)));
            }
            return new UserSideMenu(ocafeProfile0, arrayList1, arrayList2, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List allTables;
    private final List createdTables;
    private final List favoriteTables;
    private final OcafeProfile profile;
    private final List recentVisitTables;

    static {
        UserSideMenu.Companion = new Companion(null);
        UserSideMenu.$stable = 8;
    }

    public UserSideMenu(OcafeProfile ocafeProfile0, List list0, List list1, List list2) {
        A.checkNotNullParameter(list0, "recentVisitTables");
        A.checkNotNullParameter(list1, "favoriteTables");
        A.checkNotNullParameter(list2, "createdTables");
        super();
        this.profile = ocafeProfile0;
        this.recentVisitTables = list0;
        this.favoriteTables = list1;
        this.createdTables = list2;
        Iterable iterable0 = s0.plus(s0.plus(list0, list1), list2);
        HashSet hashSet0 = new HashSet();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(hashSet0.add(((SideMenuTableInfo)object0).getTableId())) {
                arrayList0.add(object0);
            }
        }
        this.allTables = arrayList0;
    }

    public static SideMenuTableInfo a(SideMenuTableInfo sideMenuTableInfo0, int v, int v1) {
        return UserSideMenu.getSearchResultTables$lambda$1(sideMenuTableInfo0, v, v1);
    }

    public final List getAllTables() {
        return this.allTables;
    }

    public final List getCreatedTables() {
        return this.createdTables;
    }

    public final List getFavoriteTables() {
        return this.favoriteTables;
    }

    public final OcafeProfile getProfile() {
        return this.profile;
    }

    public final List getRecentVisitTables() {
        return this.recentVisitTables;
    }

    public final List getSearchResultTables(String s) {
        A.checkNotNullParameter(s, "keyword");
        Ca.a a0 = new Ca.a(18);
        return KeywordMatchInfoKt.mapKeywordMatchInfo(this.allTables, s, a0);
    }

    private static final SideMenuTableInfo getSearchResultTables$lambda$1(SideMenuTableInfo sideMenuTableInfo0, int v, int v1) {
        A.checkNotNullParameter(sideMenuTableInfo0, "item");
        return SideMenuTableInfo.copy$default(sideMenuTableInfo0, 0L, null, null, null, null, false, null, v, v1, 0x7F, null);
    }

    public final boolean isTablesEmpty() {
        return this.allTables.isEmpty();
    }
}

