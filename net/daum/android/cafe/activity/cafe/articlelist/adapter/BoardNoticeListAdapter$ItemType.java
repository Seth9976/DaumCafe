package net.daum.android.cafe.activity.cafe.articlelist.adapter;

import h9.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/BoardNoticeListAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "NoticeHeaderArticle", "NoticeArticle", "NoticeMemo", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BoardNoticeListAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final BoardNoticeListAdapter.ItemType[] $VALUES;
    public static final i Companion;
    public static final enum BoardNoticeListAdapter.ItemType NoticeArticle;
    public static final enum BoardNoticeListAdapter.ItemType NoticeHeaderArticle;
    public static final enum BoardNoticeListAdapter.ItemType NoticeMemo;

    private static final BoardNoticeListAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        BoardNoticeListAdapter.ItemType.NoticeHeaderArticle = new BoardNoticeListAdapter.ItemType("NoticeHeaderArticle", 0);
        BoardNoticeListAdapter.ItemType.NoticeArticle = new BoardNoticeListAdapter.ItemType("NoticeArticle", 1);
        BoardNoticeListAdapter.ItemType.NoticeMemo = new BoardNoticeListAdapter.ItemType("NoticeMemo", 2);
        BoardNoticeListAdapter.ItemType[] arr_boardNoticeListAdapter$ItemType = {BoardNoticeListAdapter.ItemType.NoticeHeaderArticle, BoardNoticeListAdapter.ItemType.NoticeArticle, BoardNoticeListAdapter.ItemType.NoticeMemo};
        BoardNoticeListAdapter.ItemType.$VALUES = arr_boardNoticeListAdapter$ItemType;
        A.checkNotNullParameter(arr_boardNoticeListAdapter$ItemType, "entries");
        BoardNoticeListAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_boardNoticeListAdapter$ItemType);
        BoardNoticeListAdapter.ItemType.Companion = new i(null);
    }

    private BoardNoticeListAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return BoardNoticeListAdapter.ItemType.$ENTRIES;
    }

    public static BoardNoticeListAdapter.ItemType valueOf(String s) {
        return (BoardNoticeListAdapter.ItemType)Enum.valueOf(BoardNoticeListAdapter.ItemType.class, s);
    }

    public static BoardNoticeListAdapter.ItemType[] values() {
        return (BoardNoticeListAdapter.ItemType[])BoardNoticeListAdapter.ItemType.$VALUES.clone();
    }
}

