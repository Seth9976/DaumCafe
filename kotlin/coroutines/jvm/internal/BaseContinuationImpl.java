package kotlin.coroutines.jvm.internal;

import O7.c;
import O7.e;
import O7.f;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004B\u0019\u0012\u0010\u0010\u0005\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001B\u0010\n\u001A\u00020\u000B2\u000E\u0010\f\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r¢\u0006\u0002\u0010\u000EJ\u001F\u0010\u000F\u001A\u0004\u0018\u00010\u00022\u000E\u0010\f\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\rH$¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001A\u00020\u000BH\u0014J\u001A\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00012\n\u0010\u0005\u001A\u0006\u0012\u0002\b\u00030\u0001H\u0016J$\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00012\b\u0010\u0013\u001A\u0004\u0018\u00010\u00022\n\u0010\u0005\u001A\u0006\u0012\u0002\b\u00030\u0001H\u0016J\b\u0010\u0014\u001A\u00020\u0015H\u0016J\n\u0010\u0019\u001A\u0004\u0018\u00010\u001AH\u0016R\u001B\u0010\u0005\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0016\u0010\u0016\u001A\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018¨\u0006\u001B"}, d2 = {"Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Ljava/io/Serializable;", "completion", "<init>", "(Lkotlin/coroutines/Continuation;)V", "getCompletion", "()Lkotlin/coroutines/Continuation;", "resumeWith", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "create", "value", "toString", "", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class BaseContinuationImpl implements c, Serializable, d {
    private final d completion;

    public BaseContinuationImpl(d d0) {
        super();
        this.completion = d0;
    }

    public d create(Object object0, d d0) {
        A.checkNotNullParameter(d0, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public d create(d d0) {
        A.checkNotNullParameter(d0, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    // 去混淆评级： 低(20)
    @Override  // O7.c
    public c getCallerFrame() {
        return this.completion instanceof c ? ((c)this.completion) : null;
    }

    public final d getCompletion() {
        return this.completion;
    }

    @Override  // kotlin.coroutines.d
    public abstract m getContext();

    @Override  // O7.c
    public StackTraceElement getStackTraceElement() {
        return e.getStackTraceElement(this);
    }

    public abstract Object invokeSuspend(Object arg1);

    public void releaseIntercepted() {
    }

    @Override  // kotlin.coroutines.d
    public final void resumeWith(Object object0) {
        d d1;
        for(d d0 = this; true; d0 = d1) {
            f.probeCoroutineResumed(d0);
            BaseContinuationImpl baseContinuationImpl0 = (BaseContinuationImpl)d0;
            d1 = baseContinuationImpl0.completion;
            A.checkNotNull(d1);
            try {
                Object object1 = baseContinuationImpl0.invokeSuspend(object0);
                if(object1 == a.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                object0 = object1;
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            baseContinuationImpl0.releaseIntercepted();
            if(!(d1 instanceof BaseContinuationImpl)) {
                break;
            }
        }
        d1.resumeWith(object0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Continuation at ");
        StackTraceElement stackTraceElement0 = this.getStackTraceElement();
        if(stackTraceElement0 == null) {
            stackTraceElement0 = this.getClass().getName();
        }
        stringBuilder0.append(stackTraceElement0);
        return stringBuilder0.toString();
    }
}

