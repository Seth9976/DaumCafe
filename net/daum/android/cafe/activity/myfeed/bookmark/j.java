package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.a;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class j implements a {
    public final int b;
    public final BookmarkFragment c;
    public final ConfirmType d;

    public j(BookmarkFragment bookmarkFragment0, ConfirmType confirmType0, int v) {
        this.b = v;
        this.c = bookmarkFragment0;
        this.d = confirmType0;
        super();
    }

    @Override  // A7.a
    public final void run() {
        BookmarkFragment bookmarkFragment0 = this.c;
        ConfirmType confirmType0 = this.d;
        if(this.b != 0) {
            Bookmark bookmark0 = confirmType0.getTarget();
            if(bookmark0 == null) {
                bookmarkFragment0.getClass();
                return;
            }
            BookmarkViewModel bookmarkViewModel0 = bookmarkFragment0.m();
            Long long0 = bookmark0.getId();
            A.checkNotNullExpressionValue(long0, "getId(...)");
            List list0 = bookmark0.getTags();
            A.checkNotNullExpressionValue(list0, "getTags(...)");
            bookmarkViewModel0.deleteBookmark(long0.longValue(), !list0.isEmpty(), new l(bookmarkFragment0, 2), new l(bookmarkFragment0, 3));
            return;
        }
        Bookmark bookmark1 = confirmType0.getTarget();
        if(bookmark1 == null) {
            bookmarkFragment0.getClass();
            return;
        }
        BookmarkViewModel bookmarkViewModel1 = bookmarkFragment0.m();
        Long long1 = bookmark1.getId();
        A.checkNotNullExpressionValue(long1, "getId(...)");
        List list1 = bookmark1.getTags();
        A.checkNotNullExpressionValue(list1, "getTags(...)");
        bookmarkViewModel1.deleteBookmark(long1.longValue(), !list1.isEmpty(), new l(bookmarkFragment0, 0), new l(bookmarkFragment0, 1));
    }
}

