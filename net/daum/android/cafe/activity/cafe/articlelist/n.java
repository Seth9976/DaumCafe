package net.daum.android.cafe.activity.cafe.articlelist;

import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import y9.a;

public final class n implements a {
    public final ArticleListFragment a;

    public n(ArticleListFragment articleListFragment0) {
        super();
        this.a = articleListFragment0;
    }

    @Override  // y9.a
    public void onClick(View view0, Article article0) {
        if(article0 != null && article0.getDataid() != 0) {
            Board board0 = article0.getBoard();
            Integer integer0 = view0 == null ? null : view0.getId();
            ArticleListFragment articleListFragment0 = this.a;
            if((integer0 == null || ((int)integer0) != T0.item_image_grid_article_comment_count) && (integer0 == null || ((int)integer0) != T0.item_article_commentbutton)) {
                if((integer0 == null || ((int)integer0) != T0.item_memo_article_profile) && (integer0 == null || ((int)integer0) != T0.item_memo_article_text_nickname) && (integer0 == null || ((int)integer0) != T0.item_memo_article_text_extra_info)) {
                    if(integer0 != null && ((int)integer0) == T0.item_memo_article_image) {
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.content);
                        articleListFragment0.m().startImageViewer(article0);
                        return;
                    }
                    if(integer0 != null && ((int)integer0) == T0.item_memo_article_button_comment) {
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.comment_view_btn_4);
                        article0.setMode("C");
                        articleListFragment0.m().onRequestGoComment(article0);
                        return;
                    }
                    if(integer0 != null && ((int)integer0) == T0.item_memo_article) {
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.content);
                        article0.setMode("C");
                        articleListFragment0.m().onRequestGoArticle(article0);
                        return;
                    }
                    if(integer0 != null && ((int)integer0) == T0.item_image_grid_article) {
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.article_title);
                        articleListFragment0.m().onRequestGoAlbumArticle(board0, article0);
                        return;
                    }
                    if(board0.isMemoBoard()) {
                        article0.setMode("C");
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.content);
                    }
                    else {
                        articleListFragment0.n().tiaraClick(Page.article_list, Layer.article_title);
                    }
                    articleListFragment0.m().onRequestGoArticle(article0);
                    return;
                }
                articleListFragment0.n().tiaraClick(Page.article_list, Layer.member_profile);
                articleListFragment0.m().onClickProfile(article0);
                return;
            }
            articleListFragment0.n().tiaraClick(Page.article_list, Layer.comment_view_btn_4);
            articleListFragment0.m().onRequestGoComment(article0);
        }
    }
}

