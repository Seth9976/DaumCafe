package net.daum.android.cafe.activity.notice.ocafe;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.extension.FlowKt;

public final class b implements a {
    public final NoticeOcafeActionFragment b;

    public b(NoticeOcafeActionFragment noticeOcafeActionFragment0) {
        super();
        this.b = noticeOcafeActionFragment0;
    }

    @Override  // U7.a
    public final Object invoke() {
        NoticeOcafeActionFragment noticeOcafeActionFragment0 = this.b;
        if(noticeOcafeActionFragment0.requireActivity() instanceof HomeMainActivity) {
            noticeOcafeActionFragment0.m().observeNoticeEvent();
            FlowKt.launchWithLifecycle$default(noticeOcafeActionFragment0.m().getActionChangedEvent(), noticeOcafeActionFragment0, null, new NoticeOcafeActionFragment.observeNoticeEvent.1(noticeOcafeActionFragment0, null), 2, null);
        }
        return L.INSTANCE;
    }
}

