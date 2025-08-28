package net.daum.android.cafe.activity.cafe.menu;

import net.daum.android.cafe.model.FolderType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class e {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[FolderType.values().length];
        try {
            arr_v[FolderType.RECENT.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FolderType.FAVORITE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FolderType.ALL.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FolderType.ALL_CHILD.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[ErrorLayoutType.values().length];
        try {
            arr_v1[ErrorLayoutType.BAD_NETWORK.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        e.$EnumSwitchMapping$1 = arr_v1;
    }
}

