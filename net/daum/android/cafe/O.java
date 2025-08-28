package net.daum.android.cafe;

import Gb.a;
import dagger.internal.d;
import net.daum.android.cafe.v5.di.w0;
import q7.b;

public final class o {
    public b a;
    public a b;
    public w0 c;

    public o applicationContextModule(b b0) {
        this.a = (b)d.checkNotNull(b0);
        return this;
    }

    public F0 build() {
        d.checkBuilderRequirement(this.a, b.class);
        if(this.b == null) {
            this.b = new a();
        }
        if(this.c == null) {
            this.c = new w0();
        }
        return new F(this.a, this.b, this.c);
    }

    public o cafeScopesModule(a a0) {
        this.b = (a)d.checkNotNull(a0);
        return this;
    }

    public o eventBusModule(w0 w00) {
        this.c = (w0)d.checkNotNull(w00);
        return this;
    }
}

