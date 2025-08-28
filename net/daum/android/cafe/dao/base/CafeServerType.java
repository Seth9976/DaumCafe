package net.daum.android.cafe.dao.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b*\b\u0086\u0081\u0002\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001,B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010&\u001A\u00020\u0003J\u0006\u0010\'\u001A\u00020\u0003J\u001E\u0010(\u001A\u00020\u00032\u0006\u0010)\u001A\u00020\u00032\u0006\u0010*\u001A\u00020\u00032\u0006\u0010+\u001A\u00020\u0003R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0004\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006-"}, d2 = {"Lnet/daum/android/cafe/dao/base/CafeServerType;", "", "apiUrlPrefix", "", "desktopSiteUrlPrefix", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "PRODUCTION", "SANDBOX", "CBT", "DEV", "SANDBOX1", "CBT1", "CBT2", "CBT3", "CBT4", "CBT5", "CBT6", "CBT7", "CBT8", "CBT9", "CBT10", "CBT11", "CBT12", "CBT13", "CBT14", "CBT15", "CBT16", "CBT17", "CBT18", "CBT19", "CBT20", "DEV1", "DEV2", "DEV3", "DEV4", "DEV5", "CUSTOM", "getHomeApiUrl", "getApiUrl", "getDesktopSiteUrl", "grpCode", "fldId", "dataId", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeServerType extends Enum {
    private static final a $ENTRIES;
    private static final CafeServerType[] $VALUES;
    public static final enum CafeServerType CBT;
    public static final enum CafeServerType CBT1;
    public static final enum CafeServerType CBT10;
    public static final enum CafeServerType CBT11;
    public static final enum CafeServerType CBT12;
    public static final enum CafeServerType CBT13;
    public static final enum CafeServerType CBT14;
    public static final enum CafeServerType CBT15;
    public static final enum CafeServerType CBT16;
    public static final enum CafeServerType CBT17;
    public static final enum CafeServerType CBT18;
    public static final enum CafeServerType CBT19;
    public static final enum CafeServerType CBT2;
    public static final enum CafeServerType CBT20;
    public static final enum CafeServerType CBT3;
    public static final enum CafeServerType CBT4;
    public static final enum CafeServerType CBT5;
    public static final enum CafeServerType CBT6;
    public static final enum CafeServerType CBT7;
    public static final enum CafeServerType CBT8;
    public static final enum CafeServerType CBT9;
    public static final enum CafeServerType CUSTOM;
    public static final d Companion;
    public static final enum CafeServerType DEV;
    public static final enum CafeServerType DEV1;
    public static final enum CafeServerType DEV2;
    public static final enum CafeServerType DEV3;
    public static final enum CafeServerType DEV4;
    public static final enum CafeServerType DEV5;
    public static final enum CafeServerType PRODUCTION;
    public static final enum CafeServerType SANDBOX;
    public static final enum CafeServerType SANDBOX1;
    private final String apiUrlPrefix;
    private final String desktopSiteUrlPrefix;

    private static final CafeServerType[] $values() [...] // Inlined contents

    static {
        CafeServerType.PRODUCTION = new CafeServerType("PRODUCTION", 0, "api.m.cafe", "cafe");
        CafeServerType.SANDBOX = new CafeServerType("SANDBOX", 1, "sandbox-cafe-app-api.dev", "sandbox-cafe.dev");
        CafeServerType.CBT = new CafeServerType("CBT", 2, "cbt-cafe-app-api.dev", "cbt-cafe.dev");
        CafeServerType.DEV = new CafeServerType("DEV", 3, "dev-cafe-app-api.dev", "dev-cafe.dev");
        CafeServerType.SANDBOX1 = new CafeServerType("SANDBOX1", 4, "sandbox1-cafe-app-api.dev", "sandbox1-cafe.dev");
        CafeServerType.CBT1 = new CafeServerType("CBT1", 5, "cbt1-cafe-app-api.dev", "cbt1-cafe.dev");
        CafeServerType.CBT2 = new CafeServerType("CBT2", 6, "cbt2-cafe-app-api.dev", "cbt2-cafe.dev");
        CafeServerType.CBT3 = new CafeServerType("CBT3", 7, "cbt3-cafe-app-api.dev", "cbt3-cafe.dev");
        CafeServerType.CBT4 = new CafeServerType("CBT4", 8, "cbt4-cafe-app-api.dev", "cbt4-cafe.dev");
        CafeServerType.CBT5 = new CafeServerType("CBT5", 9, "cbt5-cafe-app-api.dev", "cbt5-cafe.dev");
        CafeServerType.CBT6 = new CafeServerType("CBT6", 10, "cbt6-cafe-app-api.dev", "cbt6-cafe.dev");
        CafeServerType.CBT7 = new CafeServerType("CBT7", 11, "cbt7-cafe-app-api.dev", "cbt7-cafe.dev");
        CafeServerType.CBT8 = new CafeServerType("CBT8", 12, "cbt8-cafe-app-api.dev", "cbt8-cafe.dev");
        CafeServerType.CBT9 = new CafeServerType("CBT9", 13, "cbt9-cafe-app-api.dev", "cbt9-cafe.dev");
        CafeServerType.CBT10 = new CafeServerType("CBT10", 14, "cbt10-cafe-app-api.dev", "cbt10-cafe.dev");
        CafeServerType.CBT11 = new CafeServerType("CBT11", 15, "cbt11-cafe-app-api.dev", "cbt11-cafe.dev");
        CafeServerType.CBT12 = new CafeServerType("CBT12", 16, "cbt12-cafe-app-api.dev", "cbt12-cafe.dev");
        CafeServerType.CBT13 = new CafeServerType("CBT13", 17, "cbt13-cafe-app-api.dev", "cbt13-cafe.dev");
        CafeServerType.CBT14 = new CafeServerType("CBT14", 18, "cbt14-cafe-app-api.dev", "cbt14-cafe.dev");
        CafeServerType.CBT15 = new CafeServerType("CBT15", 19, "cbt15-cafe-app-api.dev", "cbt15-cafe.dev");
        CafeServerType.CBT16 = new CafeServerType("CBT16", 20, "cbt16-cafe-app-api.dev", "cbt16-cafe.dev");
        CafeServerType.CBT17 = new CafeServerType("CBT17", 21, "cbt17-cafe-app-api.dev", "cbt17-cafe.dev");
        CafeServerType.CBT18 = new CafeServerType("CBT18", 22, "cbt18-cafe-app-api.dev", "cbt18-cafe.dev");
        CafeServerType.CBT19 = new CafeServerType("CBT19", 23, "cbt19-cafe-app-api.dev", "cbt19-cafe.dev");
        CafeServerType.CBT20 = new CafeServerType("CBT20", 24, "cbt20-cafe-app-api.dev", "cbt20-cafe.dev");
        CafeServerType.DEV1 = new CafeServerType("DEV1", 25, "dev1-cafe-app-api.dev", "dev1-cafe.dev");
        CafeServerType.DEV2 = new CafeServerType("DEV2", 26, "dev2-cafe-app-api.dev", "dev2-cafe.dev");
        CafeServerType.DEV3 = new CafeServerType("DEV3", 27, "dev3-cafe-app-api.dev", "dev3-cafe.dev");
        CafeServerType.DEV4 = new CafeServerType("DEV4", 28, "dev4-cafe-app-api.dev", "dev4-cafe.dev");
        CafeServerType.DEV5 = new CafeServerType("DEV5", 29, "dev5-cafe-app-api.dev", "dev5-cafe.dev");
        CafeServerType.CUSTOM = new CafeServerType("CUSTOM", 30, "REF. ApiUrlRepository.customApiUrlPrefix", "cafe");
        CafeServerType[] arr_cafeServerType = {CafeServerType.PRODUCTION, CafeServerType.SANDBOX, CafeServerType.CBT, CafeServerType.DEV, CafeServerType.SANDBOX1, CafeServerType.CBT1, CafeServerType.CBT2, CafeServerType.CBT3, CafeServerType.CBT4, CafeServerType.CBT5, CafeServerType.CBT6, CafeServerType.CBT7, CafeServerType.CBT8, CafeServerType.CBT9, CafeServerType.CBT10, CafeServerType.CBT11, CafeServerType.CBT12, CafeServerType.CBT13, CafeServerType.CBT14, CafeServerType.CBT15, CafeServerType.CBT16, CafeServerType.CBT17, CafeServerType.CBT18, CafeServerType.CBT19, CafeServerType.CBT20, CafeServerType.DEV1, CafeServerType.DEV2, CafeServerType.DEV3, CafeServerType.DEV4, CafeServerType.DEV5, CafeServerType.CUSTOM};
        CafeServerType.$VALUES = arr_cafeServerType;
        A.checkNotNullParameter(arr_cafeServerType, "entries");
        CafeServerType.$ENTRIES = new EnumEntriesList(arr_cafeServerType);
        CafeServerType.Companion = new d(null);
    }

    private CafeServerType(String s, int v, String s1, String s2) {
        super(s, v);
        this.apiUrlPrefix = s1;
        this.desktopSiteUrlPrefix = s2;
    }

    public final String getApiUrl() {
        return this == CafeServerType.CUSTOM ? "https://" + b.INSTANCE.getCustomCafeServerPrefix() + ".daum.net/mcafe/api/" : "https://" + this.apiUrlPrefix + ".daum.net/mcafe/api/";
    }

    public final String getDesktopSiteUrl(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        return androidx.compose.ui.contentcapture.a.s(androidx.compose.ui.contentcapture.a.w("https://", this.desktopSiteUrlPrefix, ".daum.net/", s, "/"), s1, "/", s2);
    }

    public static a getEntries() {
        return CafeServerType.$ENTRIES;
    }

    public final String getHomeApiUrl() {
        return this == CafeServerType.CUSTOM ? "https://" + b.INSTANCE.getCustomCafeServerPrefix() + ".daum.net/api/" : "https://" + this.apiUrlPrefix + ".daum.net/api/";
    }

    public static CafeServerType valueOf(String s) {
        return (CafeServerType)Enum.valueOf(CafeServerType.class, s);
    }

    public static CafeServerType[] values() {
        return (CafeServerType[])CafeServerType.$VALUES.clone();
    }
}

