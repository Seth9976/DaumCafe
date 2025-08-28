package net.daum.android.cafe.activity.notice.cafeaction;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;

public final class h implements K {
    public final NoticeCafeActionSubTabFragment b;

    public h(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        super();
        this.b = noticeCafeActionSubTabFragment0;
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onClick(Object object0) {
        this.onClick(((NoticeCafeItemCompat)object0));
    }

    public void onClick(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        this.b.onClickItem(noticeCafeItemCompat0);
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onEditClick(Object object0) {
        this.onEditClick(((NoticeCafeItemCompat)object0));
    }

    public void onEditClick(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        this.b.onEditClickItem(noticeCafeItemCompat0);
    }
}

