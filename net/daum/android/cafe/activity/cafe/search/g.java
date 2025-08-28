package net.daum.android.cafe.activity.cafe.search;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class g {
    public static final int $stable;

    public g() {
        super();
    }

    public final void clickArticleCommentItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.comment_view_btn_5, null, null, null, 56, null);
    }

    public final void clickArticleItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.search_article_title, null, null, null, 56, null);
    }

    public final void clickCommentItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.search_comment, null, null, null, 56, null);
    }

    public final void clickCommentRangeOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.comment_range_option, null, null, null, 56, null);
    }

    public final void clickCommentSortOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.comment_sorting_option_2, null, null, null, 56, null);
    }

    public final void clickDetailSearch() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.detail_search_btn, null, null, null, 56, null);
    }

    public final void clickHistoryItem(String s) {
        A.checkNotNullParameter(s, "searchTerm");
        t.click(Section.cafe, Page.cafe_search, Layer.search_recent, s, SearchType.recent);
    }

    public final void clickKeywordNoti() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.keyword, null, null, null, 56, null);
    }

    public final void clickKeywordNotiEmptyView() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.keyword_btn, null, null, null, 56, null);
    }

    public final void clickMemoArticleCommentItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.search_memo_comment, null, null, null, 56, null);
    }

    public final void clickMemoArticleItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.search_memo, null, null, null, 56, null);
    }

    public final void clickMemoCommentItem() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.search_memo_comment, null, null, null, 56, null);
    }

    public final void clickMemoCommentRangeOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.memo_comment_range_option, null, null, null, 56, null);
    }

    public final void clickMemoRangeOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.memo_range_option, null, null, null, 56, null);
    }

    public final void clickRangeOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.article_range_option, null, null, null, 56, null);
    }

    public final void clickSearchButton(String s) {
        A.checkNotNullParameter(s, "searchTerm");
        t.click(Section.cafe, Page.cafe_search, Layer.search_btn, s, SearchType.btn);
    }

    public final void clickSortOption() {
        t.click$default(Section.cafe, Page.cafe_search, Layer.article_sorting_option_2, null, null, null, 56, null);
    }
}

