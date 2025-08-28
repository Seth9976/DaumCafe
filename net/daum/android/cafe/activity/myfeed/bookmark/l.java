package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.g;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.x0;

public final class l implements g {
    public final int b;
    public final BookmarkFragment c;

    public l(BookmarkFragment bookmarkFragment0, int v) {
        this.b = v;
        this.c = bookmarkFragment0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        BookmarkFragment bookmarkFragment0 = this.c;
        switch(this.b) {
            case 0: {
                RequestResult requestResult0 = (RequestResult)object0;
                x0.showToast(bookmarkFragment0.getContext(), Z0.ArticleBookmark_toast_released);
                return;
            }
            case 1: {
                Throwable throwable1 = (Throwable)object0;
                x0.showToast(bookmarkFragment0.getContext(), Z0.ArticleBookmark_toast_release_fail);
                return;
            }
            case 2: {
                RequestResult requestResult1 = (RequestResult)object0;
                x0.showToast(bookmarkFragment0.getContext(), Z0.ArticleBookmark_toast_released);
                return;
            }
            default: {
                Throwable throwable0 = (Throwable)object0;
                x0.showToast(bookmarkFragment0.getContext(), Z0.ArticleBookmark_toast_release_fail);
            }
        }
    }
}

