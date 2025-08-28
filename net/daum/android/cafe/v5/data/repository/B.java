package net.daum.android.cafe.v5.data.repository;

import Gc.e;
import net.daum.android.cafe.v5.domain.usecase.compat.d;
import v7.N;

public final class b implements d {
    public final int a;
    public final Object b;
    public final String c;
    public final String d;
    public final String e;

    public b(String s, String s1, String s2, int v, Object object0) {
        this.a = v;
        this.b = object0;
        this.c = s;
        this.d = s1;
        this.e = s2;
        super();
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.compat.d
    public final N provideApi() {
        switch(this.a) {
            case 0: {
                return ((i)this.b).b.getPreviousComments(this.c, this.d, this.e, 100, "");
            }
            case 1: {
                return ((i)this.b).b.getNextComments(this.c, this.d, this.e, 100, "");
            }
            case 2: {
                return ((i)this.b).b.getMemoComments(this.c, this.d, this.e);
            }
            case 3: {
                return ((i)this.b).b.getImageComments(this.c, this.d, this.e);
            }
            case 4: {
                return ((i)this.b).b.getInterested(this.c, this.d, this.e);
            }
            default: {
                return ((e)this.b).b.getComments(this.c, this.d, this.e);
            }
        }
    }
}

