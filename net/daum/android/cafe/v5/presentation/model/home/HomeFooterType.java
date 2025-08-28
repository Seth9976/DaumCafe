package net.daum.android.cafe.v5.presentation.model.home;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\'\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000E¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeFooterType;", "", "res1", "", "res2", "imgRes", "<init>", "(Ljava/lang/String;IIII)V", "getRes1", "()I", "getRes2", "getImgRes", "TYPE_1", "TYPE_2", "TYPE_3", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeFooterType extends Enum {
    private static final a $ENTRIES;
    private static final HomeFooterType[] $VALUES;
    public static final enum HomeFooterType TYPE_1;
    public static final enum HomeFooterType TYPE_2;
    public static final enum HomeFooterType TYPE_3;
    private final int imgRes;
    private final int res1;
    private final int res2;

    private static final HomeFooterType[] $values() [...] // Inlined contents

    static {
        HomeFooterType.TYPE_1 = new HomeFooterType("TYPE_1", 0, Z0.HomeFragment_footer_type_1_left, Z0.HomeFragment_footer_type_1_right, S0.home_footer_type_1);
        HomeFooterType.TYPE_2 = new HomeFooterType("TYPE_2", 1, Z0.HomeFragment_footer_type_2_left, Z0.HomeFragment_footer_type_2_right, S0.home_footer_type_2);
        HomeFooterType.TYPE_3 = new HomeFooterType("TYPE_3", 2, Z0.HomeFragment_footer_type_3_left, Z0.HomeFragment_footer_type_3_right, S0.home_footer_type_3);
        HomeFooterType[] arr_homeFooterType = {HomeFooterType.TYPE_1, HomeFooterType.TYPE_2, HomeFooterType.TYPE_3};
        HomeFooterType.$VALUES = arr_homeFooterType;
        A.checkNotNullParameter(arr_homeFooterType, "entries");
        HomeFooterType.$ENTRIES = new EnumEntriesList(arr_homeFooterType);
    }

    private HomeFooterType(String s, int v, int v1, int v2, int v3) {
        super(s, v);
        this.res1 = v1;
        this.res2 = v2;
        this.imgRes = v3;
    }

    public static a getEntries() {
        return HomeFooterType.$ENTRIES;
    }

    public final int getImgRes() {
        return this.imgRes;
    }

    public final int getRes1() {
        return this.res1;
    }

    public final int getRes2() {
        return this.res2;
    }

    public static HomeFooterType valueOf(String s) {
        return (HomeFooterType)Enum.valueOf(HomeFooterType.class, s);
    }

    public static HomeFooterType[] values() {
        return (HomeFooterType[])HomeFooterType.$VALUES.clone();
    }
}

