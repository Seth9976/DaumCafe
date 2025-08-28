package net.daum.android.cafe.activity.notice.cafeaction;

import Hb.u;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;

public final class c {
    public static final int $stable = 8;
    public final u a;

    public c(u u0) {
        A.checkNotNullParameter(u0, "noticeApi");
        super();
        this.a = u0;
    }

    public final h deleteNoticeCafeAction(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "noticeCafeAction");
        return this.a.deleteNoticeCafeAction(((NoticeCafeAction)noticeCafeItemCompat0));
    }

    public final h deleteNoticeNewComment(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "noticeNewComment");
        return this.a.deleteNoticeNewComment(((NoticeNewComment)noticeCafeItemCompat0));
    }

    public final h getCafeActionLists() {
        return this.a.getCafeActionLists();
    }

    public final h removeAllNoticeNewComment() {
        return this.a.removeAllNoticeNewComment();
    }

    public final h resetAllNotice(String s) {
        A.checkNotNullParameter(s, "content");
        return this.a.resetAllNotice(s);
    }
}

