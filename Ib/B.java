package ib;

import D9.q;
import Hb.k;
import Kd.c;
import android.content.Context;
import jb.a;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.interest.InterestArticleList;
import net.daum.android.cafe.model.interest.InterestArticleResult;
import v7.N;

public final class b {
    public final Context a;
    public final c b;
    public final a c;
    public final InterestArticleList d;
    public final RetrofitManager e;
    public final k f;

    public b(Context context0, a a0) {
        super();
        this.d = new InterestArticleList();
        this.e = new RetrofitManager();
        this.f = v.getInterestArticleApi();
        this.a = context0;
        c c0 = c.getInstance(context0);
        this.b = c0;
        c0.afterSetContentView();
        this.c = a0;
    }

    public void deleteInterestArticleList(InterestArticleResult interestArticleResult0) {
        this.b.show();
        N n0 = this.f.switchInterestArticleState(interestArticleResult0.getGrpcode(), interestArticleResult0.getFldid(), interestArticleResult0.getDataid(), interestArticleResult0.getTurn());
        q q0 = new q(12, this, interestArticleResult0);
        ib.a a0 = new ib.a(this, 0);
        this.e.subscribe(n0, q0, a0);
    }

    public void loadCafeList() {
        this.b.show();
        N n0 = this.f.getInterestCafeList();
        ib.a a0 = new ib.a(this, 3);
        ib.a a1 = new ib.a(this, 4);
        this.e.subscribe(n0, a0, a1);
    }

    public void loadInterestArticleList(String s) {
        this.d.clear();
        this.b.show();
        N n0 = this.f.getInterestArticleList(s, null);
        ib.a a0 = new ib.a(this, 5);
        ib.a a1 = new ib.a(this, 6);
        this.e.subscribe(n0, a0, a1);
    }

    public void loadMoreInterestArticleList(String s, long v) {
        this.b.show();
        N n0 = this.f.getInterestArticleList(s, String.valueOf(v));
        ib.a a0 = new ib.a(this, 1);
        ib.a a1 = new ib.a(this, 2);
        this.e.subscribe(n0, a0, a1);
    }

    public void loadRecentInterestArticleList(String s) {
        this.b.show();
        N n0 = this.f.getInterestArticleList(s, null);
        ib.a a0 = new ib.a(this, 5);
        ib.a a1 = new ib.a(this, 6);
        this.e.subscribe(n0, a0, a1);
    }
}

