package net.daum.android.cafe.activity.share;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/share/ShareType;", "", "<init>", "(Ljava/lang/String;I)V", "COPY_URL", "KAKAO_LINK", "ETC", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ShareType extends Enum {
    private static final a $ENTRIES;
    private static final ShareType[] $VALUES;
    public static final enum ShareType COPY_URL;
    public static final enum ShareType ETC;
    public static final enum ShareType KAKAO_LINK;

    private static final ShareType[] $values() [...] // Inlined contents

    static {
        ShareType.COPY_URL = new ShareType("COPY_URL", 0);
        ShareType.KAKAO_LINK = new ShareType("KAKAO_LINK", 1);
        ShareType.ETC = new ShareType("ETC", 2);
        ShareType[] arr_shareType = {ShareType.COPY_URL, ShareType.KAKAO_LINK, ShareType.ETC};
        ShareType.$VALUES = arr_shareType;
        A.checkNotNullParameter(arr_shareType, "entries");
        ShareType.$ENTRIES = new EnumEntriesList(arr_shareType);
    }

    private ShareType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ShareType.$ENTRIES;
    }

    public static ShareType valueOf(String s) {
        return (ShareType)Enum.valueOf(ShareType.class, s);
    }

    public static ShareType[] values() {
        return (ShareType[])ShareType.$VALUES.clone();
    }
}

