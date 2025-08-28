package nb;

import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NotificationState.values().length];
        try {
            arr_v[NotificationState.NO.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NotificationState.YES.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

