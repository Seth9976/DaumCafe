package v9;

import net.daum.android.cafe.activity.cafe.home.view.EntrancePagerAdapter.ViewType;

public abstract class l {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[EntrancePagerAdapter.ViewType.values().length];
        try {
            arr_v[EntrancePagerAdapter.ViewType.ENTRANCE_IMAGE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[EntrancePagerAdapter.ViewType.ADVERTISEMENT.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[EntrancePagerAdapter.ViewType.NEW_ADVERTISEMENT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        l.$EnumSwitchMapping$0 = arr_v;
    }
}

