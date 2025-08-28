package net.daum.android.cafe.activity.articleview.article;

import W8.b;

public final class v extends b {
    public final boolean a;
    public final ArticleViewFragment b;

    public v(ArticleViewFragment articleViewFragment0, boolean z) {
        this.a = z;
        this.b = articleViewFragment0;
        super();
    }

    @Override  // W8.b
    public boolean isBookmarked() {
        return this.a;
    }

    @Override  // W8.b
    public void setBookmarkArticleStatus(boolean z) {
        this.b.n().handleBookmarkStateResponse(z);
    }

    @Override  // W8.b
    public void setBookmarkExistAfterAddBookmark(int v, boolean z) {
        this.b.n().handleBookmarkStateResponse(z);
    }
}

