package net.daum.android.cafe.repository;

import Hb.m;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import v7.N;

public final class e {
    public static final int $stable = 8;
    public final RetrofitManager a;
    public final m b;

    public e() {
        super();
        this.a = new RetrofitManager();
        this.b = v.INSTANCE.getKeywordAlimAPi();
    }

    public final void delete(String s, String s1, String s2, l l0, l l1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "keywordFldId");
        A.checkNotNullParameter(s2, "keyword");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.delete(s, s1, s2);
        Pa.e e0 = new Pa.e(l0, 25);
        Pa.e e1 = new Pa.e(l1, 26);
        this.a.subscribe(n0, e0, e1);
    }

    public final void getList(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.getList();
        Pa.e e0 = new Pa.e(l0, 27);
        Pa.e e1 = new Pa.e(l1, 28);
        this.a.subscribe(n0, e0, e1);
    }

    public final void getWordList(l l0, l l1) {
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.getWordList();
        Pa.e e0 = new Pa.e(l0, 29);
        d d0 = new d(l1, 0);
        this.a.subscribe(n0, e0, d0);
    }

    public final void insert(String s, String s1, String s2, l l0, l l1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "keyword");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.insert(s, s1, s2);
        Pa.e e0 = new Pa.e(l0, 21);
        Pa.e e1 = new Pa.e(l1, 22);
        this.a.subscribe(n0, e0, e1);
    }

    public final void updatePushSetting(int v, String s, l l0, l l1) {
        A.checkNotNullParameter(s, "pushyn");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N n0 = this.b.updatePushSetting(v, s);
        Pa.e e0 = new Pa.e(l0, 23);
        Pa.e e1 = new Pa.e(l1, 24);
        this.a.subscribe(n0, e0, e1);
    }
}

