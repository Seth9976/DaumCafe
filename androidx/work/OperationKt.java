package androidx.work;

import O7.f;
import androidx.work.impl.q;
import com.google.common.util.concurrent.l1;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.s;

public abstract class OperationKt {
    public static final Object await(I i0, d d0) {
        Object object2;
        androidx.work.OperationKt.await.1 operationKt$await$10;
        if(d0 instanceof androidx.work.OperationKt.await.1) {
            operationKt$await$10 = (androidx.work.OperationKt.await.1)d0;
            int v = operationKt$await$10.label;
            if((v & 0x80000000) == 0) {
                operationKt$await$10 = new ContinuationImpl(d0) {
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
                        return OperationKt.await(null, this);
                    }
                };
            }
            else {
                operationKt$await$10.label = v ^ 0x80000000;
            }
        }
        else {
            operationKt$await$10 = new ContinuationImpl(d0) {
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
                    return OperationKt.await(null, this);
                }
            };
        }
        Object object0 = operationKt$await$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(operationKt$await$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                l1 l10 = ((q)i0).getResult();
                A.checkNotNullExpressionValue(l10, "result");
                if(l10.isDone()) {
                    try {
                        object2 = l10.get();
                    }
                    catch(ExecutionException executionException0) {
                        Throwable throwable0 = executionException0.getCause();
                        if(throwable0 != null) {
                            executionException0 = throwable0;
                        }
                        throw executionException0;
                    }
                }
                else {
                    operationKt$await$10.L$0 = l10;
                    operationKt$await$10.label = 1;
                    s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(operationKt$await$10), 1);
                    s0.initCancellability();
                    l10.addListener(new androidx.work.s(s0, l10), DirectExecutor.INSTANCE);
                    s0.invokeOnCancellation(new ListenableFutureKt.await.2.2(l10));
                    object0 = s0.getResult();
                    if(object0 == a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(operationKt$await$10);
                    }
                    if(object0 == object1) {
                        return object1;
                    }
                    object2 = object0;
                }
                break;
            }
            case 1: {
                l1 l11 = (l1)operationKt$await$10.L$0;
                r.throwOnFailure(object0);
                object2 = object0;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        A.checkNotNullExpressionValue(object2, "result.await()");
        return object2;
    }
}

