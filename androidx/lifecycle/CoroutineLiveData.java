package androidx.lifecycle;

import U7.a;
import U7.p;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

public final class CoroutineLiveData extends V {
    public BlockRunner b;
    public EmittedSource c;

    public CoroutineLiveData(m m0, long v, p p0) {
        A.checkNotNullParameter(m0, "context");
        A.checkNotNullParameter(p0, "block");
        super();
        D d0 = o1.SupervisorJob(((N0)m0.get(N0.Key)));
        this.b = new BlockRunner(this, p0, v, W.CoroutineScope(j0.getMain().getImmediate().plus(m0).plus(d0)), new a() {
            {
                CoroutineLiveData.this = coroutineLiveData0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                CoroutineLiveData.access$setBlockRunner$p(CoroutineLiveData.this, null);
            }
        });
    }

    public CoroutineLiveData(m m0, long v, p p0, int v1, s s0) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            v = 5000L;
        }
        this(m0, v, p0);
    }

    public static final void access$setBlockRunner$p(CoroutineLiveData coroutineLiveData0, BlockRunner blockRunner0) {
        coroutineLiveData0.b = blockRunner0;
    }

    public final Object clearSource$lifecycle_livedata_release(d d0) {
        CoroutineLiveData coroutineLiveData0;
        androidx.lifecycle.CoroutineLiveData.clearSource.1 coroutineLiveData$clearSource$10;
        if(d0 instanceof androidx.lifecycle.CoroutineLiveData.clearSource.1) {
            coroutineLiveData$clearSource$10 = (androidx.lifecycle.CoroutineLiveData.clearSource.1)d0;
            int v = coroutineLiveData$clearSource$10.label;
            if((v & 0x80000000) == 0) {
                coroutineLiveData$clearSource$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        CoroutineLiveData.this = coroutineLiveData0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CoroutineLiveData.this.clearSource$lifecycle_livedata_release(this);
                    }
                };
            }
            else {
                coroutineLiveData$clearSource$10.label = v ^ 0x80000000;
            }
        }
        else {
            coroutineLiveData$clearSource$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    CoroutineLiveData.this = coroutineLiveData0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CoroutineLiveData.this.clearSource$lifecycle_livedata_release(this);
                }
            };
        }
        Object object0 = coroutineLiveData$clearSource$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(coroutineLiveData$clearSource$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                EmittedSource emittedSource0 = this.c;
                if(emittedSource0 != null) {
                    coroutineLiveData$clearSource$10.L$0 = this;
                    coroutineLiveData$clearSource$10.label = 1;
                    if(emittedSource0.disposeNow(coroutineLiveData$clearSource$10) == object1) {
                        return object1;
                    }
                }
                coroutineLiveData0 = this;
                break;
            }
            case 1: {
                coroutineLiveData0 = (CoroutineLiveData)coroutineLiveData$clearSource$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        coroutineLiveData0.c = null;
        return L.INSTANCE;
    }

    public final Object emitSource$lifecycle_livedata_release(S s0, d d0) {
        CoroutineLiveData coroutineLiveData0;
        S s1;
        androidx.lifecycle.CoroutineLiveData.emitSource.1 coroutineLiveData$emitSource$10;
        if(d0 instanceof androidx.lifecycle.CoroutineLiveData.emitSource.1) {
            coroutineLiveData$emitSource$10 = (androidx.lifecycle.CoroutineLiveData.emitSource.1)d0;
            int v = coroutineLiveData$emitSource$10.label;
            if((v & 0x80000000) == 0) {
                coroutineLiveData$emitSource$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        CoroutineLiveData.this = coroutineLiveData0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CoroutineLiveData.this.emitSource$lifecycle_livedata_release(null, this);
                    }
                };
            }
            else {
                coroutineLiveData$emitSource$10.label = v ^ 0x80000000;
            }
        }
        else {
            coroutineLiveData$emitSource$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    CoroutineLiveData.this = coroutineLiveData0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CoroutineLiveData.this.emitSource$lifecycle_livedata_release(null, this);
                }
            };
        }
        Object object0 = coroutineLiveData$emitSource$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(coroutineLiveData$emitSource$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                coroutineLiveData$emitSource$10.L$0 = this;
                coroutineLiveData$emitSource$10.L$1 = s0;
                coroutineLiveData$emitSource$10.label = 1;
                if(this.clearSource$lifecycle_livedata_release(coroutineLiveData$emitSource$10) == object1) {
                    return object1;
                }
                s1 = s0;
                coroutineLiveData0 = this;
                goto label_27;
            }
            case 1: {
                S s2 = (S)coroutineLiveData$emitSource$10.L$1;
                CoroutineLiveData coroutineLiveData1 = (CoroutineLiveData)coroutineLiveData$emitSource$10.L$0;
                r.throwOnFailure(object0);
                s1 = s2;
                coroutineLiveData0 = coroutineLiveData1;
            label_27:
                coroutineLiveData$emitSource$10.L$0 = coroutineLiveData0;
                coroutineLiveData$emitSource$10.L$1 = null;
                coroutineLiveData$emitSource$10.label = 2;
                object0 = CoroutineLiveDataKt.addDisposableSource(coroutineLiveData0, s1, coroutineLiveData$emitSource$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                coroutineLiveData0 = (CoroutineLiveData)coroutineLiveData$emitSource$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        coroutineLiveData0.c = (EmittedSource)object0;
        return (EmittedSource)object0;
    }

    @Override  // androidx.lifecycle.V
    public final void onActive() {
        super.onActive();
        BlockRunner blockRunner0 = this.b;
        if(blockRunner0 != null) {
            blockRunner0.maybeRun();
        }
    }

    @Override  // androidx.lifecycle.V
    public final void onInactive() {
        super.onInactive();
        BlockRunner blockRunner0 = this.b;
        if(blockRunner0 != null) {
            blockRunner0.cancel();
        }
    }
}

