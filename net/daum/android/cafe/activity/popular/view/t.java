package net.daum.android.cafe.activity.popular.view;

import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategoryType;

public abstract class t {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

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
        t.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PopularCardType.values().length];
        try {
            arr_v1[PopularCardType.TYPE_ARTICLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PopularCardType.TYPE_IMAGE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PopularCardType.TYPE_SIMPLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        t.$EnumSwitchMapping$1 = arr_v1;
    }
}

