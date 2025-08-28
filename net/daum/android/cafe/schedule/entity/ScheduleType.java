package net.daum.android.cafe.schedule.entity;

import hc.b;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.push.PushType;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000BB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001A\u00020\tJ\u0006\u0010\n\u001A\u00020\tj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/schedule/entity/ScheduleType;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "CREATE", "MODIFY", "DELETE", "isCreate", "", "isModify", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ScheduleType extends Enum {
    private static final a $ENTRIES;
    private static final ScheduleType[] $VALUES;
    public static final enum ScheduleType CREATE;
    public static final b Companion;
    public static final enum ScheduleType DEFAULT;
    public static final enum ScheduleType DELETE;
    public static final enum ScheduleType MODIFY;

    private static final ScheduleType[] $values() [...] // Inlined contents

    static {
        ScheduleType.DEFAULT = new ScheduleType("DEFAULT", 0);
        ScheduleType.CREATE = new ScheduleType("CREATE", 1);
        ScheduleType.MODIFY = new ScheduleType("MODIFY", 2);
        ScheduleType.DELETE = new ScheduleType("DELETE", 3);
        ScheduleType[] arr_scheduleType = {ScheduleType.DEFAULT, ScheduleType.CREATE, ScheduleType.MODIFY, ScheduleType.DELETE};
        ScheduleType.$VALUES = arr_scheduleType;
        A.checkNotNullParameter(arr_scheduleType, "entries");
        ScheduleType.$ENTRIES = new EnumEntriesList(arr_scheduleType);
        ScheduleType.Companion = new b(null);
    }

    private ScheduleType(String s, int v) {
        super(s, v);
    }

    public static final ScheduleType from(PushType pushType0) {
        return ScheduleType.Companion.from(pushType0);
    }

    public static a getEntries() {
        return ScheduleType.$ENTRIES;
    }

    public final boolean isCreate() {
        return this == ScheduleType.CREATE;
    }

    public final boolean isModify() {
        return this == ScheduleType.MODIFY;
    }

    public static ScheduleType valueOf(String s) {
        return (ScheduleType)Enum.valueOf(ScheduleType.class, s);
    }

    public static ScheduleType[] values() {
        return (ScheduleType[])ScheduleType.$VALUES.clone();
    }
}

