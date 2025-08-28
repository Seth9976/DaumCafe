package net.daum.android.cafe.activity.notice.ocafe;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.model.mynotice.NoticeOcafeAction;

public final class l implements K {
    public final n b;

    public l(n n0) {
        super();
        this.b = n0;
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onClick(Object object0) {
        this.onClick(((NoticeOcafeAction)object0));
    }

    public void onClick(NoticeOcafeAction noticeOcafeAction0) {
        A.checkNotNullParameter(noticeOcafeAction0, "item");
        K k0 = n.access$getNoticeCafeItemAdapterListener$p(this.b);
        if(k0 != null) {
            k0.onClick(noticeOcafeAction0);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onEditClick(Object object0) {
        this.onEditClick(((NoticeOcafeAction)object0));
    }

    public void onEditClick(NoticeOcafeAction noticeOcafeAction0) {
        A.checkNotNullParameter(noticeOcafeAction0, "item");
        K k0 = n.access$getNoticeCafeItemAdapterListener$p(this.b);
        if(k0 != null) {
            k0.onEditClick(noticeOcafeAction0);
        }
    }
}

