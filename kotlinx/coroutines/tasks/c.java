package kotlinx.coroutines.tasks;

import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.sequences.t;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.selects.e;
import kotlinx.coroutines.selects.g;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

public final class c implements b0 {
    public final A b;

    public c(A a0) {
        super();
        this.b = a0;
    }

    @Override  // kotlinx.coroutines.b0
    public x attachChild(z z0) {
        return ((JobSupport)this.b).attachChild(z0);
    }

    @Override  // kotlinx.coroutines.b0
    public Object await(d d0) {
        return ((B)this.b).await(d0);
    }

    @Override  // kotlinx.coroutines.b0
    @f
    public void cancel() {
        ((JobSupport)this.b).cancel();
    }

    @Override  // kotlinx.coroutines.b0
    public void cancel(CancellationException cancellationException0) {
        ((JobSupport)this.b).cancel(cancellationException0);
    }

    @Override  // kotlinx.coroutines.b0
    @f
    public boolean cancel(Throwable throwable0) {
        return ((JobSupport)this.b).cancel(throwable0);
    }

    @Override  // kotlinx.coroutines.b0
    public Object fold(Object object0, p p0) {
        return ((JobSupport)this.b).fold(object0, p0);
    }

    @Override  // kotlinx.coroutines.b0
    public k get(l l0) {
        return ((JobSupport)this.b).get(l0);
    }

    @Override  // kotlinx.coroutines.b0
    public CancellationException getCancellationException() {
        return ((JobSupport)this.b).getCancellationException();
    }

    @Override  // kotlinx.coroutines.b0
    public t getChildren() {
        return ((JobSupport)this.b).getChildren();
    }

    @Override  // kotlinx.coroutines.b0
    public Object getCompleted() {
        return ((B)this.b).getCompleted();
    }

    @Override  // kotlinx.coroutines.b0
    public Throwable getCompletionExceptionOrNull() {
        return ((JobSupport)this.b).getCompletionExceptionOrNull();
    }

    @Override  // kotlinx.coroutines.b0
    public l getKey() {
        return ((JobSupport)this.b).getKey();
    }

    @Override  // kotlinx.coroutines.b0
    public g getOnAwait() {
        return ((B)this.b).getOnAwait();
    }

    @Override  // kotlinx.coroutines.b0
    public e getOnJoin() {
        return ((JobSupport)this.b).getOnJoin();
    }

    @Override  // kotlinx.coroutines.b0
    public N0 getParent() {
        return ((JobSupport)this.b).getParent();
    }

    @Override  // kotlinx.coroutines.b0
    public l0 invokeOnCompletion(U7.l l0) {
        return ((JobSupport)this.b).invokeOnCompletion(l0);
    }

    @Override  // kotlinx.coroutines.b0
    public l0 invokeOnCompletion(boolean z, boolean z1, U7.l l0) {
        return ((JobSupport)this.b).invokeOnCompletion(z, z1, l0);
    }

    @Override  // kotlinx.coroutines.b0
    public boolean isActive() {
        return ((JobSupport)this.b).isActive();
    }

    @Override  // kotlinx.coroutines.b0
    public boolean isCancelled() {
        return ((JobSupport)this.b).isCancelled();
    }

    @Override  // kotlinx.coroutines.b0
    public boolean isCompleted() {
        return ((JobSupport)this.b).isCompleted();
    }

    @Override  // kotlinx.coroutines.b0
    public Object join(d d0) {
        return ((JobSupport)this.b).join(d0);
    }

    @Override  // kotlinx.coroutines.b0
    public m minusKey(l l0) {
        return ((JobSupport)this.b).minusKey(l0);
    }

    @Override  // kotlinx.coroutines.b0
    public m plus(m m0) {
        return ((JobSupport)this.b).plus(m0);
    }

    @Override  // kotlinx.coroutines.b0
    @f
    public N0 plus(N0 n00) {
        return ((JobSupport)this.b).plus(n00);
    }

    @Override  // kotlinx.coroutines.b0
    public boolean start() {
        return ((JobSupport)this.b).start();
    }
}

