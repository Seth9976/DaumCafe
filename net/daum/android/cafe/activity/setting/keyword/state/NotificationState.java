package net.daum.android.cafe.activity.setting.keyword.state;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import nb.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001A\u00020\u0007J\u0006\u0010\b\u001A\u00020\u0007J\u0006\u0010\t\u001A\u00020\u0000J\u0006\u0010\n\u001A\u00020\u000Bj\u0002\b\u0004j\u0002\b\u0005¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/activity/setting/keyword/state/NotificationState;", "", "<init>", "(Ljava/lang/String;I)V", "NO", "YES", "isNo", "", "isYes", "toggle", "toPushyn", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NotificationState extends Enum {
    private static final a $ENTRIES;
    private static final NotificationState[] $VALUES;
    public static final nb.a Companion;
    public static final enum NotificationState NO;
    public static final enum NotificationState YES;

    private static final NotificationState[] $values() [...] // Inlined contents

    static {
        NotificationState.NO = new NotificationState("NO", 0);
        NotificationState.YES = new NotificationState("YES", 1);
        NotificationState[] arr_notificationState = {NotificationState.NO, NotificationState.YES};
        NotificationState.$VALUES = arr_notificationState;
        A.checkNotNullParameter(arr_notificationState, "entries");
        NotificationState.$ENTRIES = new EnumEntriesList(arr_notificationState);
        NotificationState.Companion = new nb.a(null);
    }

    private NotificationState(String s, int v) {
        super(s, v);
    }

    public static final NotificationState from(String s) {
        return NotificationState.Companion.from(s);
    }

    public static a getEntries() {
        return NotificationState.$ENTRIES;
    }

    public final boolean isNo() {
        return this == NotificationState.NO;
    }

    public final boolean isYes() {
        return this == NotificationState.YES;
    }

    public final String toPushyn() {
        switch(b.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return "N";
            }
            case 2: {
                return "Y";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final NotificationState toggle() {
        switch(b.$EnumSwitchMapping$0[this.ordinal()]) {
            case 1: {
                return NotificationState.YES;
            }
            case 2: {
                return NotificationState.NO;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static NotificationState valueOf(String s) {
        return (NotificationState)Enum.valueOf(NotificationState.class, s);
    }

    public static NotificationState[] values() {
        return (NotificationState[])NotificationState.$VALUES.clone();
    }
}

