package net.daum.android.cafe.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/image/TenthHost;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DaumCDN", "KakaoCDN", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TenthHost extends Enum {
    private static final a $ENTRIES;
    private static final TenthHost[] $VALUES;
    public static final d Companion;
    public static final enum TenthHost DaumCDN;
    public static final enum TenthHost KakaoCDN;
    private final String key;

    private static final TenthHost[] $values() [...] // Inlined contents

    static {
        TenthHost.DaumCDN = new TenthHost("DaumCDN", 0, "daumcdn");
        TenthHost.KakaoCDN = new TenthHost("KakaoCDN", 1, "kakaocdn");
        TenthHost[] arr_tenthHost = {TenthHost.DaumCDN, TenthHost.KakaoCDN};
        TenthHost.$VALUES = arr_tenthHost;
        A.checkNotNullParameter(arr_tenthHost, "entries");
        TenthHost.$ENTRIES = new EnumEntriesList(arr_tenthHost);
        TenthHost.Companion = new d(null);
    }

    private TenthHost(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public static a getEntries() {
        return TenthHost.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static TenthHost valueOf(String s) {
        return (TenthHost)Enum.valueOf(TenthHost.class, s);
    }

    public static TenthHost[] values() {
        return (TenthHost[])TenthHost.$VALUES.clone();
    }
}

