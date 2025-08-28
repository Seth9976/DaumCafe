package z9;

import net.daum.android.cafe.activity.cafe.menu.adapter.MenuListAdapter.ViewType;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[MenuListAdapter.ViewType.values().length];
        try {
            arr_v[MenuListAdapter.ViewType.MENU_FOLDER.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MenuListAdapter.ViewType.MENU_BOARD.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[MenuListAdapter.ViewType.MENU_SEPARATOR.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

