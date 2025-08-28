package db;

import net.daum.android.cafe.activity.setting.adapter.NightModeAdapter.ViewType;

public abstract class j {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[NightModeAdapter.ViewType.values().length];
        try {
            arr_v[NightModeAdapter.ViewType.NIGHT_MODE_HEADER.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[NightModeAdapter.ViewType.NIGHT_MODE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        j.$EnumSwitchMapping$0 = arr_v;
    }
}

