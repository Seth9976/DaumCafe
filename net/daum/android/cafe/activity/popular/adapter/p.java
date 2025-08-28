package net.daum.android.cafe.activity.popular.adapter;

import net.daum.android.cafe.model.popular.PopularCardType;
import net.daum.android.cafe.model.popular.PopularCategoryType;

public abstract class p {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;

    static {
        int[] arr_v = new int[PopularCardType.values().length];
        try {
            arr_v[PopularCardType.TYPE_ARTICLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_ARTICLE_NOIMAGE.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_SIMPLE.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_IMAGE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_TABLE_LIST.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_NATIVE_AD.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_BANNER_AD.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_MORE.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_DAILY_LAST.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[PopularCardType.TYPE_LAST.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[PopularCategoryType.values().length];
        try {
            arr_v1[PopularCategoryType.CATEGORY_DAILY.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PopularCategoryType.CATEGORY_WEEKLY.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[PopularCategoryType.CATEGORY_MONTHLY.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        p.$EnumSwitchMapping$1 = arr_v1;
    }
}

