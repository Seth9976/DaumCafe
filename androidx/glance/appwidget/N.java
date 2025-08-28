package androidx.glance.appwidget;

import androidx.glance.Visibility;

public abstract class n {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[Visibility.values().length];
        try {
            arr_v[Visibility.Visible.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Visibility.Invisible.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[Visibility.Gone.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        n.$EnumSwitchMapping$0 = arr_v;
    }
}

