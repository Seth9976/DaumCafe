package kotlin.coroutines.jvm.internal;

import O7.b;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0002\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB\u001B\b\u0016\u0012\u0010\u0010\u0002\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\tJ\u000E\u0010\r\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\u000E\u001A\u00020\u000FH\u0014R\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001A\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000B\u0010\fR\u0018\u0010\r\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", "", "_context", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "(Lkotlin/coroutines/Continuation;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final m _context;
    private transient d intercepted;

    public ContinuationImpl(d d0) {
        this(d0, (d0 == null ? null : d0.getContext()));
    }

    public ContinuationImpl(d d0, m m0) {
        super(d0);
        this._context = m0;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public m getContext() {
        A.checkNotNull(this._context);
        return this._context;
    }

    public final d intercepted() {
        d d0 = this.intercepted;
        if(d0 == null) {
            g g0 = (g)this.getContext().get(g.Key);
            if(g0 == null) {
                d0 = this;
            }
            else {
                d0 = ((L)g0).interceptContinuation(this);
                if(d0 == null) {
                    d0 = this;
                }
            }
            this.intercepted = d0;
        }
        return d0;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        d d0 = this.intercepted;
        if(d0 != null && d0 != this) {
            k k0 = this.getContext().get(g.Key);
            A.checkNotNull(k0);
            ((L)(((g)k0))).releaseInterceptedContinuation(d0);
        }
        this.intercepted = b.INSTANCE;
    }
}

