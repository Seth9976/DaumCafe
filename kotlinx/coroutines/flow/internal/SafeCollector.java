package kotlinx.coroutines.flow.internal;

import O7.c;
import O7.f;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.G;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.i;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\u00020\u0004B\u001D\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\'\u0010\u000F\u001A\u0004\u0018\u00010\u000E2\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\n2\u0006\u0010\r\u001A\u00028\u0000H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J)\u0010\u0013\u001A\u00020\u000B2\u0006\u0010\u0011\u001A\u00020\u00062\b\u0010\u0012\u001A\u0004\u0018\u00010\u00062\u0006\u0010\r\u001A\u00028\u0000H\u0002\u00A2\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\u0016\u001A\u00020\u00152\b\u0010\r\u001A\u0004\u0018\u00010\u000EH\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001A\u001A\u0004\u0018\u00010\u0019H\u0016\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u001F\u0010\u001E\u001A\u00020\u000E2\u000E\u0010\u001D\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000E0\u001CH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u000F\u0010 \u001A\u00020\u000BH\u0016\u00A2\u0006\u0004\b \u0010!J\u0018\u0010\u000F\u001A\u00020\u000B2\u0006\u0010\r\u001A\u00028\u0000H\u0096@\u00A2\u0006\u0004\b\u000F\u0010\"R\u001A\u0010\u0005\u001A\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001A\u00020\u00068\u0000X\u0081\u0004\u00A2\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010&\u001A\u00020%8\u0000X\u0081\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010\'R\u0018\u0010(\u001A\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b(\u0010$R\u001E\u0010)\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\n8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001A\u0004\u0018\u00010\u00048VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b+\u0010,R\u0014\u00100\u001A\u00020\u00068VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b.\u0010/\u00A8\u00061"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "LO7/c;", "collector", "Lkotlin/coroutines/m;", "collectContext", "<init>", "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/m;)V", "Lkotlin/coroutines/d;", "Lkotlin/L;", "uCont", "value", "", "emit", "(Lkotlin/coroutines/d;Ljava/lang/Object;)Ljava/lang/Object;", "currentContext", "previousContext", "checkContext", "(Lkotlin/coroutines/m;Lkotlin/coroutines/m;Ljava/lang/Object;)V", "Lkotlinx/coroutines/flow/internal/k;", "exception", "exceptionTransparencyViolated", "(Lkotlinx/coroutines/flow/internal/k;Ljava/lang/Object;)V", "Ljava/lang/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "Lkotlin/Result;", "result", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "()V", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/i;", "Lkotlin/coroutines/m;", "", "collectContextSize", "I", "lastEmissionContext", "completion_", "Lkotlin/coroutines/d;", "getCallerFrame", "()LO7/c;", "callerFrame", "getContext", "()Lkotlin/coroutines/m;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SafeCollector extends ContinuationImpl implements i {
    public final m collectContext;
    public final int collectContextSize;
    public final i collector;
    private d completion_;
    private m lastEmissionContext;

    public SafeCollector(i i0, m m0) {
        super(q.INSTANCE, EmptyCoroutineContext.INSTANCE);
        this.collector = i0;
        this.collectContext = m0;
        this.collectContextSize = ((Number)m0.fold(0, kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1.INSTANCE)).intValue();

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", "count", "Lkotlin/coroutines/k;", "<anonymous parameter 1>", "invoke", "(ILkotlin/coroutines/k;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1 extends Lambda implements p {
            public static final kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1 INSTANCE;

            static {
                kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1.INSTANCE = new kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1();
            }

            public kotlinx.coroutines.flow.internal.SafeCollector.collectContextSize.1() {
                super(2);
            }

            public final Integer invoke(int v, k k0) {
                return (int)(v + 1);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((k)object1));
            }
        }

    }

    private final void checkContext(m m0, m m1, Object object0) {
        if(m1 instanceof kotlinx.coroutines.flow.internal.k) {
            this.exceptionTransparencyViolated(((kotlinx.coroutines.flow.internal.k)m1), object0);
        }
        SafeCollector_commonKt.checkContext(this, m0);
    }

    private final Object emit(d d0, Object object0) {
        m m0 = d0.getContext();
        Q0.ensureActive(m0);
        m m1 = this.lastEmissionContext;
        if(m1 != m0) {
            this.checkContext(m0, m1, object0);
            this.lastEmissionContext = m0;
        }
        this.completion_ = d0;
        A.checkNotNull(this.collector, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        A.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object object1 = t.access$getEmitFun$p().invoke(this.collector, object0, this);
        if(!A.areEqual(object1, a.getCOROUTINE_SUSPENDED())) {
            this.completion_ = null;
        }
        return object1;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        Object object1;
        try {
            object1 = this.emit(d0, object0);
        }
        catch(Throwable throwable0) {
            this.lastEmissionContext = new kotlinx.coroutines.flow.internal.k(throwable0, d0.getContext());
            throw throwable0;
        }
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    private final void exceptionTransparencyViolated(kotlinx.coroutines.flow.internal.k k0, Object object0) {
        throw new IllegalStateException(G.trimIndent(("\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception " + k0.e + ", but then emission attempt of value \'" + object0 + "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ")).toString());
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public c getCallerFrame() {
        return this.completion_ instanceof c ? ((c)this.completion_) : null;
    }

    @Override  // kotlin.coroutines.jvm.internal.ContinuationImpl
    public m getContext() {
        m m0 = this.lastEmissionContext;
        return m0 == null ? EmptyCoroutineContext.INSTANCE : m0;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public Object invokeSuspend(Object object0) {
        Throwable throwable0 = Result.exceptionOrNull-impl(object0);
        if(throwable0 != null) {
            this.lastEmissionContext = new kotlinx.coroutines.flow.internal.k(throwable0, this.getContext());
        }
        d d0 = this.completion_;
        if(d0 != null) {
            d0.resumeWith(object0);
        }
        return a.getCOROUTINE_SUSPENDED();
    }

    @Override  // kotlin.coroutines.jvm.internal.ContinuationImpl
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}

