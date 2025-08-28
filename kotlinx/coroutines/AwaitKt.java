package kotlinx.coroutines;

import java.util.Collection;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class AwaitKt {
    public static final Object awaitAll(Collection collection0, d d0) {
        return collection0.isEmpty() ? h0.emptyList() : new g(((b0[])collection0.toArray(new b0[0]))).await(d0);
    }

    public static final Object awaitAll(b0[] arr_b0, d d0) {
        return arr_b0.length == 0 ? h0.emptyList() : new g(arr_b0).await(d0);
    }

    public static final Object joinAll(Collection collection0, d d0) {
        Iterator iterator0;
        kotlinx.coroutines.AwaitKt.joinAll.3 awaitKt$joinAll$30;
        if(d0 instanceof kotlinx.coroutines.AwaitKt.joinAll.3) {
            awaitKt$joinAll$30 = (kotlinx.coroutines.AwaitKt.joinAll.3)d0;
            int v = awaitKt$joinAll$30.label;
            if((v & 0x80000000) == 0) {
                awaitKt$joinAll$30 = new ContinuationImpl(d0) {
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
                        return AwaitKt.joinAll(null, this);
                    }
                };
            }
            else {
                awaitKt$joinAll$30.label = v ^ 0x80000000;
            }
        }
        else {
            awaitKt$joinAll$30 = new ContinuationImpl(d0) {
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
                    return AwaitKt.joinAll(null, this);
                }
            };
        }
        Object object0 = awaitKt$joinAll$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(awaitKt$joinAll$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                iterator0 = collection0.iterator();
                break;
            }
            case 1: {
                iterator0 = (Iterator)awaitKt$joinAll$30.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            awaitKt$joinAll$30.L$0 = iterator0;
            awaitKt$joinAll$30.label = 1;
            if(((N0)object2).join(awaitKt$joinAll$30) == object1) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return L.INSTANCE;
    }

    public static final Object joinAll(N0[] arr_n0, d d0) {
        int v2;
        N0[] arr_n01;
        int v1;
        kotlinx.coroutines.AwaitKt.joinAll.1 awaitKt$joinAll$10;
        if(d0 instanceof kotlinx.coroutines.AwaitKt.joinAll.1) {
            awaitKt$joinAll$10 = (kotlinx.coroutines.AwaitKt.joinAll.1)d0;
            int v = awaitKt$joinAll$10.label;
            if((v & 0x80000000) == 0) {
                awaitKt$joinAll$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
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
                        return AwaitKt.joinAll(null, this);
                    }
                };
            }
            else {
                awaitKt$joinAll$10.label = v ^ 0x80000000;
            }
        }
        else {
            awaitKt$joinAll$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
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
                    return AwaitKt.joinAll(null, this);
                }
            };
        }
        Object object0 = awaitKt$joinAll$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(awaitKt$joinAll$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                v1 = 0;
                arr_n01 = arr_n0;
                v2 = arr_n0.length;
                goto label_24;
            }
            case 1: {
                v2 = awaitKt$joinAll$10.I$1;
                v1 = awaitKt$joinAll$10.I$0;
                N0[] arr_n02 = (N0[])awaitKt$joinAll$10.L$0;
                r.throwOnFailure(object0);
                arr_n01 = arr_n02;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            ++v1;
        label_24:
            if(v1 >= v2) {
                break;
            }
            awaitKt$joinAll$10.L$0 = arr_n01;
            awaitKt$joinAll$10.I$0 = v1;
            awaitKt$joinAll$10.I$1 = v2;
            awaitKt$joinAll$10.label = 1;
            if(arr_n01[v1].join(awaitKt$joinAll$10) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

