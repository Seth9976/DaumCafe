package net.daum.android.cafe.activity.myfeed.subscribe.entity;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/ToastType;", "", "<init>", "(Ljava/lang/String;I)V", "DELETE_ERROR", "UNSUBSCRIBE_SUCCESS", "UNSUBSCRIBE_ERROR", "UNSUBSCRIBE_BLOCKED_FRIEND_ERROR", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ToastType extends Enum {
    private static final a $ENTRIES;
    private static final ToastType[] $VALUES;
    public static final enum ToastType DELETE_ERROR;
    public static final enum ToastType UNSUBSCRIBE_BLOCKED_FRIEND_ERROR;
    public static final enum ToastType UNSUBSCRIBE_ERROR;
    public static final enum ToastType UNSUBSCRIBE_SUCCESS;

    private static final ToastType[] $values() [...] // Inlined contents

    static {
        ToastType.DELETE_ERROR = new ToastType("DELETE_ERROR", 0);
        ToastType.UNSUBSCRIBE_SUCCESS = new ToastType("UNSUBSCRIBE_SUCCESS", 1);
        ToastType.UNSUBSCRIBE_ERROR = new ToastType("UNSUBSCRIBE_ERROR", 2);
        ToastType.UNSUBSCRIBE_BLOCKED_FRIEND_ERROR = new ToastType("UNSUBSCRIBE_BLOCKED_FRIEND_ERROR", 3);
        ToastType[] arr_toastType = {ToastType.DELETE_ERROR, ToastType.UNSUBSCRIBE_SUCCESS, ToastType.UNSUBSCRIBE_ERROR, ToastType.UNSUBSCRIBE_BLOCKED_FRIEND_ERROR};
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

