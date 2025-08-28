package net.daum.android.cafe.activity.myfeed.bookmark;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001C\u0010\u000B\u001A\u0004\u0018\u00010\fX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/bookmark/ActionFailure;", "", "<init>", "(Ljava/lang/String;I)V", "NotFoundSelectedItem", "MaxPined", "FailureDeleteSelected", "CleaningFailure", "PinAddFailure", "PinRemoveFailure", "SelectedLimitOver", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "setThrowable", "(Ljava/lang/Throwable;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ActionFailure extends Enum {
    private static final a $ENTRIES;
    private static final ActionFailure[] $VALUES;
    public static final enum ActionFailure CleaningFailure;
    public static final enum ActionFailure FailureDeleteSelected;
    public static final enum ActionFailure MaxPined;
    public static final enum ActionFailure NotFoundSelectedItem;
    public static final enum ActionFailure PinAddFailure;
    public static final enum ActionFailure PinRemoveFailure;
    public static final enum ActionFailure SelectedLimitOver;
    private Throwable throwable;

    private static final ActionFailure[] $values() [...] // Inlined contents

    static {
        ActionFailure.NotFoundSelectedItem = new ActionFailure("NotFoundSelectedItem", 0);
        ActionFailure.MaxPined = new ActionFailure("MaxPined", 1);
        ActionFailure.FailureDeleteSelected = new ActionFailure("FailureDeleteSelected", 2);
        ActionFailure.CleaningFailure = new ActionFailure("CleaningFailure", 3);
        ActionFailure.PinAddFailure = new ActionFailure("PinAddFailure", 4);
        ActionFailure.PinRemoveFailure = new ActionFailure("PinRemoveFailure", 5);
        ActionFailure.SelectedLimitOver = new ActionFailure("SelectedLimitOver", 6);
        ActionFailure[] arr_actionFailure = {ActionFailure.NotFoundSelectedItem, ActionFailure.MaxPined, ActionFailure.FailureDeleteSelected, ActionFailure.CleaningFailure, ActionFailure.PinAddFailure, ActionFailure.PinRemoveFailure, ActionFailure.SelectedLimitOver};
        ActionFailure.$VALUES = arr_actionFailure;
        A.checkNotNullParameter(arr_actionFailure, "entries");
        ActionFailure.$ENTRIES = new EnumEntriesList(arr_actionFailure);
    }

    private ActionFailure(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ActionFailure.$ENTRIES;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final void setThrowable(Throwable throwable0) {
        this.throwable = throwable0;
    }

    public static ActionFailure valueOf(String s) {
        return (ActionFailure)Enum.valueOf(ActionFailure.class, s);
    }

    public static ActionFailure[] values() {
        return (ActionFailure[])ActionFailure.$VALUES.clone();
    }
}

