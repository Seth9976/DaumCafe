package net.daum.android.cafe.v5.data.base;

import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.sequences.t;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

public final class e implements N0 {
    public final N0 b;
    public final Object c;

    public e(N0 n00, Object object0) {
        A.checkNotNullParameter(n00, "job");
        super();
        this.b = n00;
        this.c = object0;
    }

    @Override  // kotlinx.coroutines.N0
    public x attachChild(z z0) {
        A.checkNotNullParameter(z0, "child");
        return this.b.attachChild(z0);
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public void cancel() {
        this.b.cancel();
    }

    @Override  // kotlinx.coroutines.N0
    public void cancel(CancellationException cancellationException0) {
        this.b.cancel(cancellationException0);
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public boolean cancel(Throwable throwable0) {
        return this.b.cancel(throwable0);
    }

    @Override  // kotlinx.coroutines.N0
    public Object fold(Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        return this.b.fold(object0, p0);
    }

    @Override  // kotlinx.coroutines.N0
    public k get(l l0) {
        A.checkNotNullParameter(l0, "key");
        return this.b.get(l0);
    }

    @Override  // kotlinx.coroutines.N0
    public CancellationException getCancellationException() {
        return this.b.getCancellationException();
    }

    @Override  // kotlinx.coroutines.N0
    public t getChildren() {
        return this.b.getChildren();
    }

    public final N0 getJob() {
        return this.b;
    }

    @Override  // kotlinx.coroutines.N0
    public l getKey() {
        return this.b.getKey();
    }

    @Override  // kotlinx.coroutines.N0
    public kotlinx.coroutines.selects.e getOnJoin() {
        return this.b.getOnJoin();
    }

    @Override  // kotlinx.coroutines.N0
    public N0 getParent() {
        return this.b.getParent();
    }

    public final Object getValue() {
        return this.c;
    }

    @Override  // kotlinx.coroutines.N0
    public l0 invokeOnCompletion(U7.l l0) {
        A.checkNotNullParameter(l0, "handler");
        return this.b.invokeOnCompletion(l0);
    }

    @Override  // kotlinx.coroutines.N0
    public l0 invokeOnCompletion(boolean z, boolean z1, U7.l l0) {
        A.checkNotNullParameter(l0, "handler");
        return this.b.invokeOnCompletion(z, z1, l0);
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isActive() {
        return this.b.isActive();
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override  // kotlinx.coroutines.N0
    public boolean isCompleted() {
        return this.b.isCompleted();
    }

    @Override  // kotlinx.coroutines.N0
    public Object join(d d0) {
        return this.b.join(d0);
    }

    @Override  // kotlinx.coroutines.N0
    public m minusKey(l l0) {
        A.checkNotNullParameter(l0, "key");
        return this.b.minusKey(l0);
    }

    @Override  // kotlinx.coroutines.N0
    public m plus(m m0) {
        A.checkNotNullParameter(m0, "context");
        return this.b.plus(m0);
    }

    @Override  // kotlinx.coroutines.N0
    @f
    public N0 plus(N0 n00) {
        A.checkNotNullParameter(n00, "other");
        return this.b.plus(n00);
    }

    @Override  // kotlinx.coroutines.N0
    public boolean start() {
        return this.b.start();
    }
}

