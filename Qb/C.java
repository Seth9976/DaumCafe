package qb;

import net.daum.android.cafe.activity.articleview.article.ArticleViewType;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ArticleViewType.values().length];
        try {
            arr_v[ArticleViewType.NORMAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleViewType.POPULAR.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleViewType.OPEN_SEARCH.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ArticleViewType.CAFE_FAVORITE_ARTICLE.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

