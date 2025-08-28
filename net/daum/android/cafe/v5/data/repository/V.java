package net.daum.android.cafe.v5.data.repository;

import Dc.d;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;
import okhttp3.B0;
import okhttp3.n0;
import ub.c;

public final class v implements d, A {
    public static final int $stable = 8;
    public final CafeApiCoroutineConverter a;
    public final c b;

    public v(CafeApiCoroutineConverter cafeApiCoroutineConverter0, c c0) {
        kotlin.jvm.internal.A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "api");
        super();
        this.a = cafeApiCoroutineConverter0;
        this.b = c0;
    }

    @Override  // Dc.d
    public h getMovieInfo(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "vid");
        s s1 = new s(this, s, 2);
        return new t(this.a.invoke(s1));
    }

    @Override  // Dc.d
    public h getUploadUrlForCafeAttach(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "grpCode");
        s s1 = new s(this, s, 1);
        return this.a.invoke(s1);
    }

    @Override  // Dc.d
    public h getUploadUrlForVideo(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "grpCode");
        return this.toModel(this.b.getVideoUploadUrl(s));
    }

    @Override  // Dc.d
    public h requestVideoEncode(String s) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "vid");
        s s1 = new s(this, s, 0);
        return new u(this.a.invoke(s1));
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toListModel(h h0) {
        return A.super.toListModel(h0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toModel(h h0) {
        return A.super.toModel(h0);
    }

    @Override  // Dc.d
    public h uploadFile(String s, B0 b00, B0 b01, n0 n00) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "targetUrl");
        kotlin.jvm.internal.A.checkNotNullParameter(b00, "type");
        kotlin.jvm.internal.A.checkNotNullParameter(n00, "file");
        return this.toModel(this.b.upload(s, b00, b01, n00));
    }

    @Override  // Dc.d
    public h uploadVideo(String s, B0 b00, n0 n00) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "targetUrl");
        kotlin.jvm.internal.A.checkNotNullParameter(b00, "type");
        kotlin.jvm.internal.A.checkNotNullParameter(n00, "file");
        return this.b.videoUpload(s, b00, n00);
    }
}

