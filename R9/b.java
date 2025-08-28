package r9;

import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.adpater.ImageGridArticleListAdapter.ItemType;

public abstract class b {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[ImageGridArticleListAdapter.ItemType.values().length];
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.Header.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.Article.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.Holder.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.HeaderBlock.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.Block.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[ImageGridArticleListAdapter.ItemType.MoreLoading.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        b.$EnumSwitchMapping$0 = arr_v;
    }
}

