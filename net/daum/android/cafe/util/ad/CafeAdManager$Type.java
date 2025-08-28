package net.daum.android.cafe.util.ad;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001D\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0015\u001A\u00020\u00032\u0006\u0010\u0016\u001A\u00020\u0017H\u0007R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0004\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/util/ad/CafeAdManager$Type;", "", "clientIdDev", "", "clientIdProd", "<init>", "(Ljava/lang/String;III)V", "MY_FEED_SUBSCRIBE", "MY_HOME_CAFE", "MY_HOME_BOARD", "MY_HOME_FRIEND", "POPULAR_LIST_REALTIME", "POPULAR_LIST_REALTIME_BA", "POPULAR_LIST_WEEKLY", "POPULAR_LIST_MONTHLY", "OCAFE_MAIN_LATEST", "OTABLE_HOME_LATEST", "CAFE_HOME_ENTRANCE", "OCAFE_LATEST_LIST", "HOME", "TREND", "getClientResId", "isDev", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeAdManager.Type extends Enum {
    private static final a $ENTRIES;
    private static final CafeAdManager.Type[] $VALUES;
    public static final enum CafeAdManager.Type CAFE_HOME_ENTRANCE;
    public static final enum CafeAdManager.Type HOME;
    public static final enum CafeAdManager.Type MY_FEED_SUBSCRIBE;
    public static final enum CafeAdManager.Type MY_HOME_BOARD;
    public static final enum CafeAdManager.Type MY_HOME_CAFE;
    public static final enum CafeAdManager.Type MY_HOME_FRIEND;
    public static final enum CafeAdManager.Type OCAFE_LATEST_LIST;
    public static final enum CafeAdManager.Type OCAFE_MAIN_LATEST;
    public static final enum CafeAdManager.Type OTABLE_HOME_LATEST;
    public static final enum CafeAdManager.Type POPULAR_LIST_MONTHLY;
    public static final enum CafeAdManager.Type POPULAR_LIST_REALTIME;
    public static final enum CafeAdManager.Type POPULAR_LIST_REALTIME_BA;
    public static final enum CafeAdManager.Type POPULAR_LIST_WEEKLY;
    public static final enum CafeAdManager.Type TREND;
    private final int clientIdDev;
    private final int clientIdProd;

    private static final CafeAdManager.Type[] $values() [...] // Inlined contents

    static {
        CafeAdManager.Type.MY_FEED_SUBSCRIBE = new CafeAdManager.Type("MY_FEED_SUBSCRIBE", 0, Z0.ad_id_my_feed_subscribe_dev, Z0.ad_id_my_feed_subscribe_prod);
        CafeAdManager.Type.MY_HOME_CAFE = new CafeAdManager.Type("MY_HOME_CAFE", 1, Z0.ad_id_my_home_cafe_dev, Z0.ad_id_my_home_cafe_prod);
        CafeAdManager.Type.MY_HOME_BOARD = new CafeAdManager.Type("MY_HOME_BOARD", 2, Z0.ad_id_my_home_board_dev, Z0.ad_id_my_home_board_prod);
        CafeAdManager.Type.MY_HOME_FRIEND = new CafeAdManager.Type("MY_HOME_FRIEND", 3, Z0.ad_id_my_home_friend_dev, Z0.ad_id_my_home_friend_prod);
        CafeAdManager.Type.POPULAR_LIST_REALTIME = new CafeAdManager.Type("POPULAR_LIST_REALTIME", 4, Z0.ad_id_popular_list_realtime_dev, Z0.ad_id_popular_list_realtime_prod);
        CafeAdManager.Type.POPULAR_LIST_REALTIME_BA = new CafeAdManager.Type("POPULAR_LIST_REALTIME_BA", 5, Z0.ad_id_popular_list_realtime_ba_dev, Z0.ad_id_popular_list_realtime_ba_prod);
        CafeAdManager.Type.POPULAR_LIST_WEEKLY = new CafeAdManager.Type("POPULAR_LIST_WEEKLY", 6, Z0.ad_id_popular_list_weekly_dev, Z0.ad_id_popular_list_weekly_prod);
        CafeAdManager.Type.POPULAR_LIST_MONTHLY = new CafeAdManager.Type("POPULAR_LIST_MONTHLY", 7, Z0.ad_id_popular_list_monthly_dev, Z0.ad_id_popular_list_monthly_prod);
        CafeAdManager.Type.OCAFE_MAIN_LATEST = new CafeAdManager.Type("OCAFE_MAIN_LATEST", 8, Z0.ad_id_ocafe_main_latest_dev, Z0.ad_id_ocafe_main_latest_prod);
        CafeAdManager.Type.OTABLE_HOME_LATEST = new CafeAdManager.Type("OTABLE_HOME_LATEST", 9, Z0.ad_id_otable_home_latest_dev, Z0.ad_id_otable_home_latest_prod);
        CafeAdManager.Type.CAFE_HOME_ENTRANCE = new CafeAdManager.Type("CAFE_HOME_ENTRANCE", 10, Z0.ad_id_cafe_home_entrance_dev, Z0.ad_id_cafe_home_entrance_prod);
        CafeAdManager.Type.OCAFE_LATEST_LIST = new CafeAdManager.Type("OCAFE_LATEST_LIST", 11, Z0.ad_id_ocafe_latest_dev, Z0.ad_id_ocafe_latest_prod);
        CafeAdManager.Type.HOME = new CafeAdManager.Type("HOME", 12, Z0.ad_id_home_dev, Z0.ad_id_home_prod);
        CafeAdManager.Type.TREND = new CafeAdManager.Type("TREND", 13, Z0.ad_id_trend_dev, Z0.ad_id_trend_prod);
        CafeAdManager.Type[] arr_cafeAdManager$Type = {CafeAdManager.Type.MY_FEED_SUBSCRIBE, CafeAdManager.Type.MY_HOME_CAFE, CafeAdManager.Type.MY_HOME_BOARD, CafeAdManager.Type.MY_HOME_FRIEND, CafeAdManager.Type.POPULAR_LIST_REALTIME, CafeAdManager.Type.POPULAR_LIST_REALTIME_BA, CafeAdManager.Type.POPULAR_LIST_WEEKLY, CafeAdManager.Type.POPULAR_LIST_MONTHLY, CafeAdManager.Type.OCAFE_MAIN_LATEST, CafeAdManager.Type.OTABLE_HOME_LATEST, CafeAdManager.Type.CAFE_HOME_ENTRANCE, CafeAdManager.Type.OCAFE_LATEST_LIST, CafeAdManager.Type.HOME, CafeAdManager.Type.TREND};
        CafeAdManager.Type.$VALUES = arr_cafeAdManager$Type;
        A.checkNotNullParameter(arr_cafeAdManager$Type, "entries");
        CafeAdManager.Type.$ENTRIES = new EnumEntriesList(arr_cafeAdManager$Type);
    }

    private CafeAdManager.Type(String s, int v, int v1, int v2) {
        super(s, v);
        this.clientIdDev = v1;
        this.clientIdProd = v2;
    }

    // 去混淆评级： 低(20)
    public final int getClientResId(boolean z) {
        return z ? this.clientIdDev : this.clientIdProd;
    }

    public static a getEntries() {
        return CafeAdManager.Type.$ENTRIES;
    }

    public static CafeAdManager.Type valueOf(String s) {
        return (CafeAdManager.Type)Enum.valueOf(CafeAdManager.Type.class, s);
    }

    public static CafeAdManager.Type[] values() {
        return (CafeAdManager.Type[])CafeAdManager.Type.$VALUES.clone();
    }
}

