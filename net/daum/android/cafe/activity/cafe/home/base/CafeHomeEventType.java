package net.daum.android.cafe.activity.cafe.home.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeEventType;", "", "<init>", "(Ljava/lang/String;I)V", "ReachLimitedHeartCount", "Refresh", "RefreshBannerAd", "UnblockFailure", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeHomeEventType extends Enum {
    private static final a $ENTRIES;
    private static final CafeHomeEventType[] $VALUES;
    public static final enum CafeHomeEventType ReachLimitedHeartCount;
    public static final enum CafeHomeEventType Refresh;
    public static final enum CafeHomeEventType RefreshBannerAd;
    public static final enum CafeHomeEventType UnblockFailure;

    private static final CafeHomeEventType[] $values() [...] // Inlined contents

    static {
        CafeHomeEventType.ReachLimitedHeartCount = new CafeHomeEventType("ReachLimitedHeartCount", 0);
        CafeHomeEventType.Refresh = new CafeHomeEventType("Refresh", 1);
        CafeHomeEventType.RefreshBannerAd = new CafeHomeEventType("RefreshBannerAd", 2);
        CafeHomeEventType.UnblockFailure = new CafeHomeEventType("UnblockFailure", 3);
        CafeHomeEventType[] arr_cafeHomeEventType = {CafeHomeEventType.ReachLimitedHeartCount, CafeHomeEventType.Refresh, CafeHomeEventType.RefreshBannerAd, CafeHomeEventType.UnblockFailure};
        CafeHomeEventType.$VALUES = arr_cafeHomeEventType;
        A.checkNotNullParameter(arr_cafeHomeEventType, "entries");
        CafeHomeEventType.$ENTRIES = new EnumEntriesList(arr_cafeHomeEventType);
    }

    private CafeHomeEventType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeHomeEventType.$ENTRIES;
    }

    public static CafeHomeEventType valueOf(String s) {
        return (CafeHomeEventType)Enum.valueOf(CafeHomeEventType.class, s);
    }

    public static CafeHomeEventType[] values() {
        return (CafeHomeEventType[])CafeHomeEventType.$VALUES.clone();
    }
}

