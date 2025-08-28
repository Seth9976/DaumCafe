package net.daum.android.cafe.activity.popular.usecase;

import net.daum.android.cafe.model.popular.PopularCategoryType;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[PopularCategoryType.values().length];
        try {
            arr_v[PopularCategoryType.CATEGORY_DAILY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCategoryType.CATEGORY_WEEKLY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCategoryType.CATEGORY_MONTHLY.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

