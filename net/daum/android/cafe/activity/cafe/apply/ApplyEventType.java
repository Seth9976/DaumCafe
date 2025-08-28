package net.daum.android.cafe.activity.cafe.apply;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/apply/ApplyEventType;", "", "<init>", "(Ljava/lang/String;I)V", "ApplyListUpdate", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ApplyEventType extends Enum {
    private static final a $ENTRIES;
    private static final ApplyEventType[] $VALUES;
    public static final enum ApplyEventType ApplyListUpdate;

    private static final ApplyEventType[] $values() [...] // Inlined contents

    static {
        ApplyEventType.ApplyListUpdate = new ApplyEventType("ApplyListUpdate", 0);
        ApplyEventType[] arr_applyEventType = {ApplyEventType.ApplyListUpdate};
        ApplyEventType.$VALUES = arr_applyEventType;
        A.checkNotNullParameter(arr_applyEventType, "entries");
        ApplyEventType.$ENTRIES = new EnumEntriesList(arr_applyEventType);
    }

    private ApplyEventType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ApplyEventType.$ENTRIES;
    }

    public static ApplyEventType valueOf(String s) {
        return (ApplyEventType)Enum.valueOf(ApplyEventType.class, s);
    }

    public static ApplyEventType[] values() {
        return (ApplyEventType[])ApplyEventType.$VALUES.clone();
    }
}

