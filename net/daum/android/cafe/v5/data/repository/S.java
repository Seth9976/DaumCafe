package net.daum.android.cafe.v5.data.repository;

import net.daum.android.cafe.model.uploader.ReservedVideoRequest;
import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class s implements d {
    public final int a;
    public final v b;
    public final String c;

    public s(v v0, String s, int v1) {
        this.a = v1;
        this.b = v0;
        this.c = s;
        super();
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        switch(this.a) {
            case 0: {
                ReservedVideoRequest reservedVideoRequest0 = new ReservedVideoRequest(this.c);
                return this.b.b.uploadComplete(reservedVideoRequest0);
            }
            case 1: {
                return this.b.b.getUploadUrlForCafe(this.c);
            }
            default: {
                return this.b.b.getMovieInfo(this.c);
            }
        }
    }
}

