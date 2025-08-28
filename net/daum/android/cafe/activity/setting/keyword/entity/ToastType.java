package net.daum.android.cafe.activity.setting.keyword.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/setting/keyword/entity/ToastType;", "", "<init>", "(Ljava/lang/String;I)V", "KEYWORD_NOTIFICATION_ON_SUCCEED", "KEYWORD_NOTIFICATION_OFF_SUCCEED", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ToastType extends Enum {
    private static final a $ENTRIES;
    private static final ToastType[] $VALUES;
    public static final enum ToastType KEYWORD_NOTIFICATION_OFF_SUCCEED;
    public static final enum ToastType KEYWORD_NOTIFICATION_ON_SUCCEED;

    private static final ToastType[] $values() [...] // Inlined contents

    static {
        ToastType.KEYWORD_NOTIFICATION_ON_SUCCEED = new ToastType("KEYWORD_NOTIFICATION_ON_SUCCEED", 0);
        ToastType.KEYWORD_NOTIFICATION_OFF_SUCCEED = new ToastType("KEYWORD_NOTIFICATION_OFF_SUCCEED", 1);
        ToastType[] arr_toastType = {ToastType.KEYWORD_NOTIFICATION_ON_SUCCEED, ToastType.KEYWORD_NOTIFICATION_OFF_SUCCEED};
        ToastType.$VALUES = arr_toastType;
        A.checkNotNullParameter(arr_toastType, "entries");
        ToastType.$ENTRIES = new EnumEntriesList(arr_toastType);
    }

    private ToastType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ToastType.$ENTRIES;
    }

    public static ToastType valueOf(String s) {
        return (ToastType)Enum.valueOf(ToastType.class, s);
    }

    public static ToastType[] values() {
        return (ToastType[])ToastType.$VALUES.clone();
    }
}

