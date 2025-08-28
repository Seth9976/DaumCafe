package A9;

import net.daum.android.cafe.model.FolderType;

public abstract class g {
    public static final int[] $EnumSwitchMapping$0;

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
        g.$EnumSwitchMapping$0 = arr_v;
    }
}

