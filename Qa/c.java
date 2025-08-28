package qa;

import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FilterType.values().length];
        try {
            arr_v[FilterType.DEFAULT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FilterType.KEYWORD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FilterType.HOTPLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FilterType.BOARD.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FilterType.FRIEND.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

