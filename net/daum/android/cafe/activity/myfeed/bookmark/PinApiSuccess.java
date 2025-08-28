package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/PinApiSuccess;", "", "<init>", "(Ljava/lang/String;I)V", "PinAdded", "PinRemoved", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PinApiSuccess extends Enum {
    private static final a $ENTRIES;
    private static final PinApiSuccess[] $VALUES;
    public static final enum PinApiSuccess PinAdded;
    public static final enum PinApiSuccess PinRemoved;

    private static final PinApiSuccess[] $values() [...] // Inlined contents

    static {
        PinApiSuccess.PinAdded = new PinApiSuccess("PinAdded", 0);
        PinApiSuccess.PinRemoved = new PinApiSuccess("PinRemoved", 1);
        PinApiSuccess[] arr_pinApiSuccess = {PinApiSuccess.PinAdded, PinApiSuccess.PinRemoved};
        PinApiSuccess.$VALUES = arr_pinApiSuccess;
        A.checkNotNullParameter(arr_pinApiSuccess, "entries");
        PinApiSuccess.$ENTRIES = new EnumEntriesList(arr_pinApiSuccess);
    }

    private PinApiSuccess(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return PinApiSuccess.$ENTRIES;
    }

    public static PinApiSuccess valueOf(String s) {
        return (PinApiSuccess)Enum.valueOf(PinApiSuccess.class, s);
    }

    public static PinApiSuccess[] values() {
        return (PinApiSuccess[])PinApiSuccess.$VALUES.clone();
    }
}

