package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;

public abstract class a0 {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[HomeQuickIconType.values().length];
        try {
            arr_v[HomeQuickIconType.ALL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HomeQuickIconType.CAFE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HomeQuickIconType.CAFE_BOARD.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[HomeQuickIconType.TABLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        a0.$EnumSwitchMapping$0 = arr_v;
    }
}

