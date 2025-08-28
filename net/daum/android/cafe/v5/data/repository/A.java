package net.daum.android.cafe.v5.data.repository;

import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class a implements d {
    public final int a;
    public final i b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public a(i i0, String s, String s1, String s2, String s3, int v) {
        this.a = v;
        this.b = i0;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = s3;
        super();
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        switch(this.a) {
            case 0: {
                return this.b.b.deleteComment(this.c, this.d, this.e, this.f);
            }
            case 1: {
                return this.b.b.deleteComment(this.c, this.d, this.e, this.f);
            }
            case 2: {
                return this.b.b.getPreviousComments(this.c, this.d, this.e, 100, this.f);
            }
            default: {
                return this.b.b.getNextComments(this.c, this.d, this.e, 100, this.f);
            }
        }
    }
}

