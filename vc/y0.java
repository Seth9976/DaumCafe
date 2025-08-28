package Vc;

import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.FileType;

public abstract class y0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[FileType.values().length];
        try {
            arr_v[FileType.IMAGE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[FileType.ANIMATION.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        y0.$EnumSwitchMapping$0 = arr_v;
    }
}

