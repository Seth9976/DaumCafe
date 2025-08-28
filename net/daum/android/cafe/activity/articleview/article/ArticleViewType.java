package net.daum.android.cafe.activity.articleview.article;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.comment.menu.CommentMenuOpenType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\u0006\u0010\u001E\u001A\u00020\u001FJ\u0006\u0010 \u001A\u00020\u001FJ\u000E\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001D¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/activity/articleview/article/ArticleViewType;", "", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "pageForTab", "boardType", "", "commentMenuOpenType", "Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;", "navigationBarTemplate", "Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "layerShareBtn", "Lnet/daum/android/cafe/external/tiara/Layer;", "<init>", "(Ljava/lang/String;ILnet/daum/android/cafe/external/tiara/Page;Lnet/daum/android/cafe/external/tiara/Page;Ljava/lang/String;Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;Lnet/daum/android/cafe/external/tiara/Layer;)V", "getPage", "()Lnet/daum/android/cafe/external/tiara/Page;", "getPageForTab", "getBoardType", "()Ljava/lang/String;", "getCommentMenuOpenType", "()Lnet/daum/android/cafe/activity/comment/menu/CommentMenuOpenType;", "getNavigationBarTemplate", "()Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationBarTemplate;", "getLayerShareBtn", "()Lnet/daum/android/cafe/external/tiara/Layer;", "NORMAL", "POPULAR", "OPEN_SEARCH", "CAFE_FAVORITE_ARTICLE", "isPopular", "", "isSearch", "section", "Lnet/daum/android/cafe/external/tiara/Section;", "board", "Lnet/daum/android/cafe/model/Board;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleViewType extends Enum {
    private static final a $ENTRIES;
    private static final ArticleViewType[] $VALUES;
    public static final enum ArticleViewType CAFE_FAVORITE_ARTICLE;
    public static final enum ArticleViewType NORMAL;
    public static final enum ArticleViewType OPEN_SEARCH;
    public static final enum ArticleViewType POPULAR;
    private final String boardType;
    private final CommentMenuOpenType commentMenuOpenType;
    private final Layer layerShareBtn;
    private final NavigationBarTemplate navigationBarTemplate;
    private final Page page;
    private final Page pageForTab;

    private static final ArticleViewType[] $values() [...] // Inlined contents

    static {
        ArticleViewType.NORMAL = new ArticleViewType("NORMAL", 0, Page.article_view, Page.article_view_tab, "", CommentMenuOpenType.ARTICLE_VIEW, NavigationBarTemplate.ARTICLE, Layer.article_share_btn);
        ArticleViewType.POPULAR = new ArticleViewType("POPULAR", 1, Page.hot_article_view, null, "POPULAR", CommentMenuOpenType.POPULAR_ARTICLE_VIEW, NavigationBarTemplate.POPULAR_ARTICLE_VIEW, Layer.article_share_btn_2, 2, null);
        ArticleViewType.OPEN_SEARCH = new ArticleViewType("OPEN_SEARCH", 2, Page.search_article_view, null, "OPENSEARCH", CommentMenuOpenType.SEARCH_ARTICLE_VIEW, NavigationBarTemplate.OPEN_SEARCH_ARTICLE, Layer.article_share_btn_3, 2, null);
        ArticleViewType.CAFE_FAVORITE_ARTICLE = new ArticleViewType("CAFE_FAVORITE_ARTICLE", 3, Page.cafe_category_view, null, "CAFEFAVORITEARTICLE", CommentMenuOpenType.SEARCH_ARTICLE_VIEW, NavigationBarTemplate.OPEN_SEARCH_ARTICLE, Layer.article_share_btn_4, 2, null);
        ArticleViewType[] arr_articleViewType = {ArticleViewType.NORMAL, ArticleViewType.POPULAR, ArticleViewType.OPEN_SEARCH, ArticleViewType.CAFE_FAVORITE_ARTICLE};
        ArticleViewType.$VALUES = arr_articleViewType;
        A.checkNotNullParameter(arr_articleViewType, "entries");
        ArticleViewType.$ENTRIES = new EnumEntriesList(arr_articleViewType);
    }

    private ArticleViewType(String s, int v, Page page0, Page page1, String s1, CommentMenuOpenType commentMenuOpenType0, NavigationBarTemplate navigationBarTemplate0, Layer layer0) {
        super(s, v);
        this.page = page0;
        this.pageForTab = page1;
        this.boardType = s1;
        this.commentMenuOpenType = commentMenuOpenType0;
        this.navigationBarTemplate = navigationBarTemplate0;
        this.layerShareBtn = layer0;
    }

    public ArticleViewType(String s, int v, Page page0, Page page1, String s1, CommentMenuOpenType commentMenuOpenType0, NavigationBarTemplate navigationBarTemplate0, Layer layer0, int v1, s s2) {
        this(s, v, page0, ((v1 & 2) == 0 ? page1 : page0), s1, commentMenuOpenType0, navigationBarTemplate0, layer0);
    }

    public final String getBoardType() {
        return this.boardType;
    }

    public final CommentMenuOpenType getCommentMenuOpenType() {
        return this.commentMenuOpenType;
    }

    public static a getEntries() {
        return ArticleViewType.$ENTRIES;
    }

    public final Layer getLayerShareBtn() {
        return this.layerShareBtn;
    }

    public final NavigationBarTemplate getNavigationBarTemplate() {
        return this.navigationBarTemplate;
    }

    public final Page getPage() {
        return this.page;
    }

    public final Page getPageForTab() {
        return this.pageForTab;
    }

    public final boolean isPopular() {
        return this == ArticleViewType.POPULAR;
    }

    public final boolean isSearch() {
        return this == ArticleViewType.OPEN_SEARCH || this == ArticleViewType.CAFE_FAVORITE_ARTICLE;
    }

    public final Section section(Board board0) {
        A.checkNotNullParameter(board0, "board");
        return L.$EnumSwitchMapping$0[this.ordinal()] == 1 ? Section.Companion.getSectionByBoard(board0) : Section.top;
    }

    public static ArticleViewType valueOf(String s) {
        return (ArticleViewType)Enum.valueOf(ArticleViewType.class, s);
    }

    public static ArticleViewType[] values() {
        return (ArticleViewType[])ArticleViewType.$VALUES.clone();
    }
}

