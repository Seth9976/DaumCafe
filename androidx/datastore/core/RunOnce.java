package androidx.datastore.core;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public abstract class RunOnce {
    public final b a;
    public final A b;

    public RunOnce() {
        super();
        this.a = MutexKt.Mutex$default(false, 1, null);
        this.b = C.CompletableDeferred$default(null, 1, null);
    }

    public abstract Object a(ContinuationImpl arg1);

    public final Object awaitComplete(d d0) {
        Object object0 = ((B)this.b).await(d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object runIfNeeded(d d0) {
        RunOnce runOnce1;
        Throwable throwable1;
        b b2;
        RunOnce runOnce0;
        b b0;
        androidx.datastore.core.RunOnce.runIfNeeded.1 runOnce$runIfNeeded$10;
        if(d0 instanceof androidx.datastore.core.RunOnce.runIfNeeded.1) {
            runOnce$runIfNeeded$10 = (androidx.datastore.core.RunOnce.runIfNeeded.1)d0;
            int v = runOnce$runIfNeeded$10.label;
            if((v & 0x80000000) == 0) {
                runOnce$runIfNeeded$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        RunOnce.this = runOnce0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RunOnce.this.runIfNeeded(this);
                    }
                };
            }
            else {
                runOnce$runIfNeeded$10.label = v ^ 0x80000000;
            }
        }
        else {
            runOnce$runIfNeeded$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    RunOnce.this = runOnce0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RunOnce.this.runIfNeeded(this);
                }
            };
        }
        Object object0 = runOnce$runIfNeeded$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(runOnce$runIfNeeded$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(((JobSupport)this.b).isCompleted()) {
                    return L.INSTANCE;
                }
                runOnce$runIfNeeded$10.L$0 = this;
                b0 = this.a;
                runOnce$runIfNeeded$10.L$1 = b0;
                runOnce$runIfNeeded$10.label = 1;
                if(b0.lock(null, runOnce$runIfNeeded$10) == object1) {
                    return object1;
                }
                runOnce0 = this;
                goto label_28;
            }
            case 1: {
                b b1 = (b)runOnce$runIfNeeded$10.L$1;
                runOnce0 = (RunOnce)runOnce$runIfNeeded$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                try {
                label_28:
                    if(!((JobSupport)runOnce0.b).isCompleted()) {
                        runOnce$runIfNeeded$10.L$0 = runOnce0;
                        runOnce$runIfNeeded$10.L$1 = b0;
                        runOnce$runIfNeeded$10.label = 2;
                        if(runOnce0.a(runOnce$runIfNeeded$10) == object1) {
                            return object1;
                        }
                        b2 = b0;
                        runOnce1 = runOnce0;
                        goto label_47;
                    }
                }
                catch(Throwable throwable0) {
                    b2 = b0;
                    throwable1 = throwable0;
                    break;
                }
                b0.unlock(null);
                return L.INSTANCE;
            }
            case 2: {
                b2 = (b)runOnce$runIfNeeded$10.L$1;
                runOnce1 = (RunOnce)runOnce$runIfNeeded$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_47:
                    ((B)runOnce1.b).complete(L.INSTANCE);
                    goto label_52;
                }
                catch(Throwable throwable1) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        throw throwable1;
    label_52:
        b2.unlock(null);
        return L.INSTANCE;
    }
}

