package net.daum.android.cafe.activity.cafe.home.adapter;

public abstract class c {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[CafeHomeArticleListAdapter.ItemType.values().length];
        try {
            arr_v[CafeHomeArticleListAdapter.ItemType.ARTICLE.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeHomeArticleListAdapter.ItemType.BLOCK.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[CafeHomeArticleListAdapter.ItemType.PLACE_HOLDER.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        c.$EnumSwitchMapping$0 = arr_v;
    }
}

