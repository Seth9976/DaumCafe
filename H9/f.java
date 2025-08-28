package h9;

import net.daum.android.cafe.activity.cafe.articlelist.adapter.BoardArticleListAdapter.ItemType;

public abstract class f {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[BoardArticleListAdapter.ItemType.values().length];
        try {
            arr_v[BoardArticleListAdapter.ItemType.FanMagazine.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.Article.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.Memo.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.Album.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.Blind.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.Block.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.AlbumBlock.ordinal()] = 7;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.MemoPlaceHolder.ordinal()] = 8;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.AlbumPlaceHolder.ordinal()] = 9;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[BoardArticleListAdapter.ItemType.PlaceHolder.ordinal()] = 10;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        f.$EnumSwitchMapping$0 = arr_v;
    }
}

