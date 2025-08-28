package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.adpater;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/adpater/ImageGridArticleListAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Header", "Article", "HeaderBlock", "Block", "MoreLoading", "Holder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageGridArticleListAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final ImageGridArticleListAdapter.ItemType[] $VALUES;
    public static final enum ImageGridArticleListAdapter.ItemType Article;
    public static final enum ImageGridArticleListAdapter.ItemType Block;
    public static final r9.a Companion;
    public static final enum ImageGridArticleListAdapter.ItemType Header;
    public static final enum ImageGridArticleListAdapter.ItemType HeaderBlock;
    public static final enum ImageGridArticleListAdapter.ItemType Holder;
    public static final enum ImageGridArticleListAdapter.ItemType MoreLoading;

    private static final ImageGridArticleListAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        ImageGridArticleListAdapter.ItemType.Header = new ImageGridArticleListAdapter.ItemType("Header", 0);
        ImageGridArticleListAdapter.ItemType.Article = new ImageGridArticleListAdapter.ItemType("Article", 1);
        ImageGridArticleListAdapter.ItemType.HeaderBlock = new ImageGridArticleListAdapter.ItemType("HeaderBlock", 2);
        ImageGridArticleListAdapter.ItemType.Block = new ImageGridArticleListAdapter.ItemType("Block", 3);
        ImageGridArticleListAdapter.ItemType.MoreLoading = new ImageGridArticleListAdapter.ItemType("MoreLoading", 4);
        ImageGridArticleListAdapter.ItemType.Holder = new ImageGridArticleListAdapter.ItemType("Holder", 5);
        ImageGridArticleListAdapter.ItemType[] arr_imageGridArticleListAdapter$ItemType = {ImageGridArticleListAdapter.ItemType.Header, ImageGridArticleListAdapter.ItemType.Article, ImageGridArticleListAdapter.ItemType.HeaderBlock, ImageGridArticleListAdapter.ItemType.Block, ImageGridArticleListAdapter.ItemType.MoreLoading, ImageGridArticleListAdapter.ItemType.Holder};
        ImageGridArticleListAdapter.ItemType.$VALUES = arr_imageGridArticleListAdapter$ItemType;
        A.checkNotNullParameter(arr_imageGridArticleListAdapter$ItemType, "entries");
        ImageGridArticleListAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_imageGridArticleListAdapter$ItemType);
        ImageGridArticleListAdapter.ItemType.Companion = new r9.a(null);
    }

    private ImageGridArticleListAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return ImageGridArticleListAdapter.ItemType.$ENTRIES;
    }

    public static ImageGridArticleListAdapter.ItemType valueOf(String s) {
        return (ImageGridArticleListAdapter.ItemType)Enum.valueOf(ImageGridArticleListAdapter.ItemType.class, s);
    }

    public static ImageGridArticleListAdapter.ItemType[] values() {
        return (ImageGridArticleListAdapter.ItemType[])ImageGridArticleListAdapter.ItemType.$VALUES.clone();
    }
}

