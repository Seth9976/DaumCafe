package net.daum.android.cafe.v5.data.repository;

import A7.g;
import Dc.e;
import Pa.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import okhttp3.B0;
import ub.a;
import ub.b;
import v7.N;

public final class w implements e {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final b b;
    public final a c;

    public w(RetrofitManager retrofitManager0, b b0, a a0) {
        A.checkNotNullParameter(retrofitManager0, "retrofitManager");
        A.checkNotNullParameter(b0, "writeApi");
        A.checkNotNullParameter(a0, "draftApi");
        super();
        this.a = retrofitManager0;
        this.b = b0;
        this.c = a0;
    }

    @Override  // Dc.e
    public void getArticleForModify(String s, String s1, String s2, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.getArticleForModify(s, s1, s2);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void getBoardInfo(String s, String s1, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.getBoardInfo(s, s1);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void getBoardList(String s, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.getBoardsList(s);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void getMemoArticleForUpdate(String s, String s1, String s2, g g0, g g1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.getMemoArticleForUpdate(s, s1, s2);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void loadDraftList(String s, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(g0, "listResultLoad");
        A.checkNotNullParameter(g1, "onError");
        if(s.length() != 0) {
            N n0 = this.c.loadDraftList(s);
            this.a.subscribe(n0, g0, g1);
        }
    }

    @Override  // Dc.e
    public void modify(B0 b00, g g0, g g1) {
        A.checkNotNullParameter(b00, "requestBody");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.modify(b00);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void modifyDraft(String s, long v, B0 b00, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(b00, "requestBody");
        A.checkNotNullParameter(g0, "listResultLoad");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.modifyDraft(s, v, b00);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void post(B0 b00, g g0, g g1) {
        A.checkNotNullParameter(b00, "requestBody");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.b.post(b00);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void postDraft(String s, B0 b00, g g0, g g1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(b00, "requestBody");
        A.checkNotNullParameter(g0, "listResultLoad");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.postDraft(s, b00);
        this.a.subscribe(n0, g0, g1);
    }

    @Override  // Dc.e
    public void reUploadDraft(String s, long v, U7.a a0) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(a0, "callback");
        N n0 = this.c.reUploadDraft(s, v);
        d d0 = new d(a0, 3);
        d d1 = new d(a0, 4);
        this.a.subscribe(n0, d0, d1);
    }
}

