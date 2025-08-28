package net.daum.android.cafe.activity.cafe.home.adapter;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/adapter/CafeHomeArticleListAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "ARTICLE", "BLOCK", "PLACE_HOLDER", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class CafeHomeArticleListAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final CafeHomeArticleListAdapter.ItemType[] $VALUES;
    public static final enum CafeHomeArticleListAdapter.ItemType ARTICLE;
    public static final enum CafeHomeArticleListAdapter.ItemType BLOCK;
    public static final b Companion;
    public static final enum CafeHomeArticleListAdapter.ItemType PLACE_HOLDER;

    private static final CafeHomeArticleListAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        CafeHomeArticleListAdapter.ItemType.ARTICLE = new CafeHomeArticleListAdapter.ItemType("ARTICLE", 0);
        CafeHomeArticleListAdapter.ItemType.BLOCK = new CafeHomeArticleListAdapter.ItemType("BLOCK", 1);
        CafeHomeArticleListAdapter.ItemType.PLACE_HOLDER = new CafeHomeArticleListAdapter.ItemType("PLACE_HOLDER", 2);
        CafeHomeArticleListAdapter.ItemType[] arr_cafeHomeArticleListAdapter$ItemType = {CafeHomeArticleListAdapter.ItemType.ARTICLE, CafeHomeArticleListAdapter.ItemType.BLOCK, CafeHomeArticleListAdapter.ItemType.PLACE_HOLDER};
        CafeHomeArticleListAdapter.ItemType.$VALUES = arr_cafeHomeArticleListAdapter$ItemType;
        A.checkNotNullParameter(arr_cafeHomeArticleListAdapter$ItemType, "entries");
        CafeHomeArticleListAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_cafeHomeArticleListAdapter$ItemType);
        CafeHomeArticleListAdapter.ItemType.Companion = new b(null);
    }

    private CafeHomeArticleListAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return CafeHomeArticleListAdapter.ItemType.$ENTRIES;
    }

    public static CafeHomeArticleListAdapter.ItemType valueOf(String s) {
        return (CafeHomeArticleListAdapter.ItemType)Enum.valueOf(CafeHomeArticleListAdapter.ItemType.class, s);
    }

    public static CafeHomeArticleListAdapter.ItemType[] values() {
        return (CafeHomeArticleListAdapter.ItemType[])CafeHomeArticleListAdapter.ItemType.$VALUES.clone();
    }
}

