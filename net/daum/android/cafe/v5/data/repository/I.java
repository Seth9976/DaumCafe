package net.daum.android.cafe.v5.data.repository;

import Dc.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class i implements a {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final R9.a b;

    public i(CafeApiCoroutineConverter cafeApiCoroutineConverter0, R9.a a0) {
        A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        A.checkNotNullParameter(a0, "commentsApi");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = a0;
    }

    @Override  // Dc.a
    public h deleteComment(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "commentId");
        net.daum.android.cafe.v5.data.repository.a a0 = new net.daum.android.cafe.v5.data.repository.a(this, s, s1, s2, s3, 1);
        return new e(this.a.invoke(a0));
    }

    @Override  // Dc.a
    public h getFirstComments(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        b b0 = new b(s, s1, s2, 1, this);
        return this.a.invoke(b0);
    }

    @Override  // Dc.a
    public h getImageComments(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        b b0 = new b(s, s1, s2, 3, this);
        return this.a.invoke(b0);
    }

    @Override  // Dc.a
    public h getIsInterestedArticle(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        b b0 = new b(s, s1, s2, 4, this);
        return new f(this.a.invoke(b0));
    }

    @Override  // Dc.a
    public h getLastComments(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        b b0 = new b(s, s1, s2, 0, this);
        return this.a.invoke(b0);
    }

    @Override  // Dc.a
    public h getMemoComments(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        b b0 = new b(s, s1, s2, 2, this);
        return this.a.invoke(b0);
    }

    @Override  // Dc.a
    public h getNextComments(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "nextKey");
        net.daum.android.cafe.v5.data.repository.a a0 = new net.daum.android.cafe.v5.data.repository.a(this, s, s1, s2, s3, 3);
        return this.a.invoke(a0);
    }

    @Override  // Dc.a
    public h getPreviousComments(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "prevKey");
        net.daum.android.cafe.v5.data.repository.a a0 = new net.daum.android.cafe.v5.data.repository.a(this, s, s1, s2, s3, 2);
        return this.a.invoke(a0);
    }

    @Override  // Dc.a
    public h getTargetClosestComments(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        c c0 = new c(this, s, s1, s2, v, 0);
        return this.a.invoke(c0);
    }

    @Override  // Dc.a
    public h getTargetExactComments(String s, String s1, String s2, int v) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        c c0 = new c(this, s, s1, s2, v, 1);
        return this.a.invoke(c0);
    }

    @Override  // Dc.a
    public h setIsInterestedArticle(String s, String s1, String s2, boolean z) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        d d0 = new d(this, s, s1, s2, z);
        return new g(this.a.invoke(d0));
    }

    @Override  // Dc.a
    public h spamComment(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "dataid");
        A.checkNotNullParameter(s3, "commentId");
        net.daum.android.cafe.v5.data.repository.a a0 = new net.daum.android.cafe.v5.data.repository.a(this, s, s1, s2, s3, 0);
        return new net.daum.android.cafe.v5.data.repository.h(this.a.invoke(a0));
    }
}

