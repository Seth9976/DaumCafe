package tech.thdev.network.flowcalladapterfactory.internal;

import U7.l;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.r;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.k;

public final class a implements k {
    public final l b;
    public final r c;

    public a(r r0, l l0) {
        super();
        this.b = l0;
        this.c = r0;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(throwable0, "t");
        Object object0 = Result.constructor-impl(kotlin.r.createFailure(throwable0));
        this.c.resumeWith(object0);
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        A.checkNotNullParameter(h0, "call");
        A.checkNotNullParameter(d00, "response");
        this.b.invoke(d00);
    }
}

