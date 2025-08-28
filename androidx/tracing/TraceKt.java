package androidx.tracing;

import U7.a;
import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;

public abstract class TraceKt {
    public static final Object trace(String s, a a0) {
        Object object0;
        A.checkNotNullParameter(s, "label");
        A.checkNotNullParameter(a0, "block");
        try {
            androidx.tracing.a.beginSection(s);
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            androidx.tracing.a.endSection();
            throw throwable0;
        }
        androidx.tracing.a.endSection();
        return object0;
    }

    public static final Object traceAsync(String s, int v, l l0, d d0) {
        androidx.tracing.TraceKt.traceAsync.1 traceKt$traceAsync$10;
        if(d0 instanceof androidx.tracing.TraceKt.traceAsync.1) {
            traceKt$traceAsync$10 = (androidx.tracing.TraceKt.traceAsync.1)d0;
            int v1 = traceKt$traceAsync$10.label;
            if((v1 & 0x80000000) == 0) {
                traceKt$traceAsync$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TraceKt.traceAsync(null, 0, null, this);
                    }
                };
            }
            else {
                traceKt$traceAsync$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            traceKt$traceAsync$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TraceKt.traceAsync(null, 0, null, this);
                }
            };
        }
        Object object0 = traceKt$traceAsync$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(traceKt$traceAsync$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    androidx.tracing.a.beginAsyncSection(s, v);
                    traceKt$traceAsync$10.L$0 = s;
                    traceKt$traceAsync$10.I$0 = v;
                    traceKt$traceAsync$10.label = 1;
                    object0 = l0.invoke(traceKt$traceAsync$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    androidx.tracing.a.endAsyncSection(s, v);
                    throw throwable0;
                }
            }
            case 1: {
                v = traceKt$traceAsync$10.I$0;
                s = (String)traceKt$traceAsync$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    androidx.tracing.a.endAsyncSection(s, v);
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidx.tracing.a.endAsyncSection(s, v);
        return object0;
    }
}

