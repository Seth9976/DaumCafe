package net.daum.android.cafe.v5.di;

import I9.e;
import Mc.j;
import net.daum.android.cafe.activity.cafe.apply.event.c;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.activity.notice.r;

public final class w0 {
    public static final int $stable;

    public w0() {
        super();
    }

    public final c provideApplyEventBus() {
        return new c();
    }

    public final d provideBookmarkEventBus() {
        return new d();
    }

    public final e provideChatEventBus() {
        return new e();
    }

    public final net.daum.android.cafe.activity.setting.interest.d provideInterestArticleEventBus() {
        return new net.daum.android.cafe.activity.setting.interest.d();
    }

    public final r provideMyNoticeEventBus() {
        return new r();
    }

    public final Qc.c provideOtableEventBus() {
        return new Qc.c();
    }

    public final Qc.d provideOtableFavoriteStateEventBus() {
        return new Qc.d();
    }

    public final Qc.e provideOtablePostUpdateEventBus() {
        return new Qc.e();
    }

    public final j provideOtableProfileUpdateEventBus() {
        return new j();
    }
}

