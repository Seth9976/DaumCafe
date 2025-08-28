package kotlin.coroutines.jvm.internal;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.w;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0000\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0004B!\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0010\u0010\u0007\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\t\u0010\u000BJ\b\u0010\u000E\u001A\u00020\u000FH\u0016R\u0014\u0010\u0005\u001A\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;", "Lkotlin/coroutines/jvm/internal/RestrictedContinuationImpl;", "Lkotlin/jvm/internal/FunctionBase;", "", "Lkotlin/coroutines/jvm/internal/SuspendFunction;", "arity", "", "completion", "Lkotlin/coroutines/Continuation;", "<init>", "(ILkotlin/coroutines/Continuation;)V", "(I)V", "getArity", "()I", "toString", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements w {
    private final int arity;

    public RestrictedSuspendLambda(int v) {
        this(v, null);
    }

    public RestrictedSuspendLambda(int v, d d0) {
        super(d0);
        this.arity = v;
    }

    @Override  // kotlin.jvm.internal.w
    public int getArity() {
        return this.arity;
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if(this.getCompletion() == null) {
            String s = G.renderLambdaToString(this);
            A.checkNotNullExpressionValue(s, "renderLambdaToString(...)");
            return s;
        }
        return super.toString();
    }
}

