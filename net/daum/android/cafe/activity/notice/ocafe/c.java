package net.daum.android.cafe.activity.notice.ocafe;

import G1.o;

public final class c implements o {
    public final NoticeOcafeActionFragment b;

    public c(NoticeOcafeActionFragment noticeOcafeActionFragment0) {
        super();
        this.b = noticeOcafeActionFragment0;
    }

    @Override  // G1.o
    public final void onRefresh() {
        this.b.onRefresh();
    }
}

