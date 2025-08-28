package net.daum.android.cafe.repository;

import A7.g;
import Hb.i;
import Hb.t;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.favorite.d;
import v7.N;

public final class b {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final i b;
    public final t c;

    public b() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getFriendApi();
        this.c = v.getMyHomeApi();
    }

    public final void deleteFollowingFriend(String s, String s1, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.deleteFollowingFriend(s, s1);
        this.a.subscribe(n0, g0, g1);
    }

    public final void insertFriend(d d0, g g0, g g1) {
        A.checkNotNullParameter(d0, "info");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.insertFollowingUser(d0.getGrpCode(), d0.getUserId(), "N");
        this.a.subscribe(n0, g0, g1);
    }

    public final void modifyFriend(String s, String s1, boolean z, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.modifyFollowingUser(s, s1, (z ? "Y" : "N"), "N");
        this.a.subscribe(n0, g0, g1);
    }
}

