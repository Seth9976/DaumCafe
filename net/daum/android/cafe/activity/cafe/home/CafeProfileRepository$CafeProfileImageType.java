package net.daum.android.cafe.activity.cafe.home;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/CafeProfileRepository$CafeProfileImageType;", "", "<init>", "(Ljava/lang/String;I)V", "Icon", "Home", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeProfileRepository.CafeProfileImageType extends Enum {
    private static final a $ENTRIES;
    private static final CafeProfileRepository.CafeProfileImageType[] $VALUES;
    public static final enum CafeProfileRepository.CafeProfileImageType Home;
    public static final enum CafeProfileRepository.CafeProfileImageType Icon;

    private static final CafeProfileRepository.CafeProfileImageType[] $values() [...] // Inlined contents

    static {
        CafeProfileRepository.CafeProfileImageType.Icon = new CafeProfileRepository.CafeProfileImageType("Icon", 0);
        CafeProfileRepository.CafeProfileImageType.Home = new CafeProfileRepository.CafeProfileImageType("Home", 1);
        CafeProfileRepository.CafeProfileImageType[] arr_cafeProfileRepository$CafeProfileImageType = {CafeProfileRepository.CafeProfileImageType.Icon, CafeProfileRepository.CafeProfileImageType.Home};
        CafeProfileRepository.CafeProfileImageType.$VALUES = arr_cafeProfileRepository$CafeProfileImageType;
        A.checkNotNullParameter(arr_cafeProfileRepository$CafeProfileImageType, "entries");
        CafeProfileRepository.CafeProfileImageType.$ENTRIES = new EnumEntriesList(arr_cafeProfileRepository$CafeProfileImageType);
    }

    private CafeProfileRepository.CafeProfileImageType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeProfileRepository.CafeProfileImageType.$ENTRIES;
    }

    public static CafeProfileRepository.CafeProfileImageType valueOf(String s) {
        return (CafeProfileRepository.CafeProfileImageType)Enum.valueOf(CafeProfileRepository.CafeProfileImageType.class, s);
    }

    public static CafeProfileRepository.CafeProfileImageType[] values() {
        return (CafeProfileRepository.CafeProfileImageType[])CafeProfileRepository.CafeProfileImageType.$VALUES.clone();
    }
}

