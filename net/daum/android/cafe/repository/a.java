package net.daum.android.cafe.repository;

import A7.g;
import Hb.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.block.AddBlockRequestFromArticle;
import net.daum.android.cafe.model.block.AddBlockRequestFromComment;
import v7.N;

public final class a {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final d b;

    public a() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getBlockMemberApi();
    }

    public final void addFromArticle(AddBlockRequestFromArticle addBlockRequestFromArticle0, g g0, g g1) {
        A.checkNotNullParameter(addBlockRequestFromArticle0, "request");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.addFromArticle(addBlockRequestFromArticle0);
        this.a.subscribe(n0, g0, g1);
    }

    public final void addFromComment(AddBlockRequestFromComment addBlockRequestFromComment0, g g0, g g1) {
        A.checkNotNullParameter(addBlockRequestFromComment0, "request");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.addFromComment(addBlockRequestFromComment0);
        this.a.subscribe(n0, g0, g1);
    }

    public final void getList(String s, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.get(s);
        this.a.subscribe(n0, g0, g1);
    }

    public final void remove(String s, String s1, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "blockId");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onFailure");
        N n0 = this.b.remove(s, s1);
        this.a.subscribe(n0, g0, g1);
    }

    public final void unsubscribe() {
        this.a.unsubscribeAll();
    }
}

