package net.daum.android.cafe.activity.cafe.articlelist.adapter;

import h9.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000E\b\u0086\u0081\u0002\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/BoardArticleListAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Blind", "Article", "Memo", "Album", "FanMagazine", "Block", "AlbumBlock", "PlaceHolder", "MemoPlaceHolder", "AlbumPlaceHolder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BoardArticleListAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final BoardArticleListAdapter.ItemType[] $VALUES;
    public static final enum BoardArticleListAdapter.ItemType Album;
    public static final enum BoardArticleListAdapter.ItemType AlbumBlock;
    public static final enum BoardArticleListAdapter.ItemType AlbumPlaceHolder;
    public static final enum BoardArticleListAdapter.ItemType Article;
    public static final enum BoardArticleListAdapter.ItemType Blind;
    public static final enum BoardArticleListAdapter.ItemType Block;
    public static final e Companion;
    public static final enum BoardArticleListAdapter.ItemType FanMagazine;
    public static final enum BoardArticleListAdapter.ItemType Memo;
    public static final enum BoardArticleListAdapter.ItemType MemoPlaceHolder;
    public static final enum BoardArticleListAdapter.ItemType PlaceHolder;

    private static final BoardArticleListAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        BoardArticleListAdapter.ItemType.Blind = new BoardArticleListAdapter.ItemType("Blind", 0);
        BoardArticleListAdapter.ItemType.Article = new BoardArticleListAdapter.ItemType("Article", 1);
        BoardArticleListAdapter.ItemType.Memo = new BoardArticleListAdapter.ItemType("Memo", 2);
        BoardArticleListAdapter.ItemType.Album = new BoardArticleListAdapter.ItemType("Album", 3);
        BoardArticleListAdapter.ItemType.FanMagazine = new BoardArticleListAdapter.ItemType("FanMagazine", 4);
        BoardArticleListAdapter.ItemType.Block = new BoardArticleListAdapter.ItemType("Block", 5);
        BoardArticleListAdapter.ItemType.AlbumBlock = new BoardArticleListAdapter.ItemType("AlbumBlock", 6);
        BoardArticleListAdapter.ItemType.PlaceHolder = new BoardArticleListAdapter.ItemType("PlaceHolder", 7);
        BoardArticleListAdapter.ItemType.MemoPlaceHolder = new BoardArticleListAdapter.ItemType("MemoPlaceHolder", 8);
        BoardArticleListAdapter.ItemType.AlbumPlaceHolder = new BoardArticleListAdapter.ItemType("AlbumPlaceHolder", 9);
        BoardArticleListAdapter.ItemType[] arr_boardArticleListAdapter$ItemType = {BoardArticleListAdapter.ItemType.Blind, BoardArticleListAdapter.ItemType.Article, BoardArticleListAdapter.ItemType.Memo, BoardArticleListAdapter.ItemType.Album, BoardArticleListAdapter.ItemType.FanMagazine, BoardArticleListAdapter.ItemType.Block, BoardArticleListAdapter.ItemType.AlbumBlock, BoardArticleListAdapter.ItemType.PlaceHolder, BoardArticleListAdapter.ItemType.MemoPlaceHolder, BoardArticleListAdapter.ItemType.AlbumPlaceHolder};
        BoardArticleListAdapter.ItemType.$VALUES = arr_boardArticleListAdapter$ItemType;
        A.checkNotNullParameter(arr_boardArticleListAdapter$ItemType, "entries");
        BoardArticleListAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_boardArticleListAdapter$ItemType);
        BoardArticleListAdapter.ItemType.Companion = new e(null);
    }

    private BoardArticleListAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return BoardArticleListAdapter.ItemType.$ENTRIES;
    }

    public static BoardArticleListAdapter.ItemType valueOf(String s) {
        return (BoardArticleListAdapter.ItemType)Enum.valueOf(BoardArticleListAdapter.ItemType.class, s);
    }

    public static BoardArticleListAdapter.ItemType[] values() {
        return (BoardArticleListAdapter.ItemType[])BoardArticleListAdapter.ItemType.$VALUES.clone();
    }
}

