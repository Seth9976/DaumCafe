package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.m1;
import java.util.concurrent.Executor;

public class t0 {
    public final ClosingFuture.CloseableList a;
    public final boolean b;
    public final ImmutableList c;
    public static final W d;

    static {
        t0.d = new W();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public t0(Iterable iterable0, boolean z) {
        super();
        this.a = new ClosingFuture.CloseableList(null);
        this.b = z;
        this.c = ImmutableList.copyOf(iterable0);
        for(Object object0: iterable0) {
            ((x0)object0).a(this.a);
        }
    }

    public x0 call(Y y0, Executor executor0) {
        U u0 = new U(this, y0);
        x0 x00 = new x0((this.b ? b1.whenAllSucceed(m1.from(this.c).transform(t0.d).toList()) : b1.whenAllComplete(m1.from(this.c).transform(t0.d).toList())).call(u0, executor0));
        x00.b.add(this.a, x1.directExecutor());
        return x00;
    }

    public x0 callAsync(X x0, Executor executor0) {
        V v0 = new V(this, x0);
        x0 x00 = new x0((this.b ? b1.whenAllSucceed(m1.from(this.c).transform(t0.d).toList()) : b1.whenAllComplete(m1.from(this.c).transform(t0.d).toList())).callAsync(v0, executor0));
        x00.b.add(this.a, x1.directExecutor());
        return x00;
    }
}

