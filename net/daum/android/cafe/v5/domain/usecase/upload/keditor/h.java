package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import B.e;

public final class h extends l {
    public static final int $stable;
    public final int a;

    public h(int v) {
        super(null);
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final h copy(int v) {
        return new h(v);
    }

    public static h copy$default(h h0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = h0.a;
        }
        return h0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.a == ((h)object0).a : false;
    }

    public final int getMessageId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Error(messageId=");
        return e.l(this.a, ")", stringBuilder0);
    }
}

