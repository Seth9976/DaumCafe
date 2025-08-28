package net.daum.android.cafe.v5.presentation.base;

public abstract class q {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[StatusBarType.values().length];
        try {
            arr_v[StatusBarType.LIGHT_THEME_DARK_ICONS.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[StatusBarType.DARK_THEME_LIGHT_ICONS.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[StatusBarType.DEFAULT.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        q.$EnumSwitchMapping$0 = arr_v;
    }
}

