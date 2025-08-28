package gd;

import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.adapter.OcafeProfileSelectAdapter.ViewType;

public abstract class i {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[OcafeProfileSelectAdapter.ViewType.values().length];
        try {
            arr_v[OcafeProfileSelectAdapter.ViewType.ITEM.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeProfileSelectAdapter.ViewType.NEW.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[OcafeProfileSelectAdapter.ViewType.DISABLED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        i.$EnumSwitchMapping$0 = arr_v;
    }
}

