package net.daum.android.cafe.v5.presentation.screen.otable.post;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u001C2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001CB1\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fJ\u0006\u0010\u001A\u001A\u00020\u001BR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OtablePostViewType;", "", "host", "", "reference", "section", "Lnet/daum/android/cafe/external/tiara/Section;", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "layerShareBtn", "Lnet/daum/android/cafe/external/tiara/Layer;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/external/tiara/Section;Lnet/daum/android/cafe/external/tiara/Page;Lnet/daum/android/cafe/external/tiara/Layer;)V", "getHost", "()Ljava/lang/String;", "getReference", "getSection", "()Lnet/daum/android/cafe/external/tiara/Section;", "getPage", "()Lnet/daum/android/cafe/external/tiara/Page;", "getLayerShareBtn", "()Lnet/daum/android/cafe/external/tiara/Layer;", "NORMAL", "OPEN_SEARCH", "TABLE_FAVORITE_POST", "POPULAR_TABLE_POST", "isNormal", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostViewType extends Enum {
    private static final a $ENTRIES;
    private static final OtablePostViewType[] $VALUES;
    public static final F0 Companion;
    public static final enum OtablePostViewType NORMAL;
    public static final enum OtablePostViewType OPEN_SEARCH;
    public static final enum OtablePostViewType POPULAR_TABLE_POST;
    public static final enum OtablePostViewType TABLE_FAVORITE_POST;
    private final String host;
    private final Layer layerShareBtn;
    private final Page page;
    private final String reference;
    private final Section section;

    private static final OtablePostViewType[] $values() [...] // Inlined contents

    static {
        OtablePostViewType.NORMAL = new OtablePostViewType("NORMAL", 0, "tablepost", "table_app", Section.table, Page.post_view, Layer.article_share_btn);
        OtablePostViewType.OPEN_SEARCH = new OtablePostViewType("OPEN_SEARCH", 1, "tableopensearch", "unified_search", Section.top, Page.search_table_post_view, Layer.post_share_btn);
        OtablePostViewType.TABLE_FAVORITE_POST = new OtablePostViewType("TABLE_FAVORITE_POST", 2, "tablefavoritepost", "category_popular", Section.top, Page.table_category_view, Layer.post_share_btn_2);
        OtablePostViewType.POPULAR_TABLE_POST = new OtablePostViewType("POPULAR_TABLE_POST", 3, "tablepopularpost", "popular", Section.top, Page.table_hot_post_view, Layer.post_share_btn_2);
        OtablePostViewType[] arr_otablePostViewType = {OtablePostViewType.NORMAL, OtablePostViewType.OPEN_SEARCH, OtablePostViewType.TABLE_FAVORITE_POST, OtablePostViewType.POPULAR_TABLE_POST};
        OtablePostViewType.$VALUES = arr_otablePostViewType;
        A.checkNotNullParameter(arr_otablePostViewType, "entries");
        OtablePostViewType.$ENTRIES = new EnumEntriesList(arr_otablePostViewType);
        OtablePostViewType.Companion = new F0(null);
    }

    private OtablePostViewType(String s, int v, String s1, String s2, Section section0, Page page0, Layer layer0) {
        super(s, v);
        this.host = s1;
        this.reference = s2;
        this.section = section0;
        this.page = page0;
        this.layerShareBtn = layer0;
    }

    public static a getEntries() {
        return OtablePostViewType.$ENTRIES;
    }

    public final String getHost() {
        return this.host;
    }

    public final Layer getLayerShareBtn() {
        return this.layerShareBtn;
    }

    public final Page getPage() {
        return this.page;
    }

    public final String getReference() {
        return this.reference;
    }

    public final Section getSection() {
        return this.section;
    }

    public final boolean isNormal() {
        return this == OtablePostViewType.NORMAL;
    }

    public static OtablePostViewType valueOf(String s) {
        return (OtablePostViewType)Enum.valueOf(OtablePostViewType.class, s);
    }

    public static OtablePostViewType[] values() {
        return (OtablePostViewType[])OtablePostViewType.$VALUES.clone();
    }
}

