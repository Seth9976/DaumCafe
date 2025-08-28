package kotlinx.coroutines.rx2;

import O7.f;
import U7.l;
import io.reactivex.disposables.b;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.s;
import v7.F;
import v7.U;
import v7.g;
import v7.q;
import v7.w;

public abstract class RxAwaitKt {
    public static final Object a(F f0, Mode mode0, Object object0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        f0.subscribe(new RxAwaitKt.awaitOne.2.1(s0, mode0, object0));
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    public static final Object access$awaitOne(F f0, Mode mode0, Object object0, d d0) {
        return RxAwaitKt.a(f0, mode0, object0, d0);
    }

    public static final Object await(U u0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        u0.subscribe(new kotlinx.coroutines.rx2.d(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object await(g g0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        g0.subscribe(new c(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @kotlin.f
    public static final Object await(w w0, d d0) {
        return RxAwaitKt.awaitSingleOrNull(w0, d0);
    }

    public static final Object awaitFirst(F f0, d d0) {
        return RxAwaitKt.a(f0, Mode.FIRST, null, d0);
    }

    public static final Object awaitFirstOrDefault(F f0, Object object0, d d0) {
        return RxAwaitKt.a(f0, Mode.FIRST_OR_DEFAULT, object0, d0);
    }

    public static final Object awaitFirstOrElse(F f0, U7.a a0, d d0) {
        kotlinx.coroutines.rx2.RxAwaitKt.awaitFirstOrElse.1 rxAwaitKt$awaitFirstOrElse$10;
        if(d0 instanceof kotlinx.coroutines.rx2.RxAwaitKt.awaitFirstOrElse.1) {
            rxAwaitKt$awaitFirstOrElse$10 = (kotlinx.coroutines.rx2.RxAwaitKt.awaitFirstOrElse.1)d0;
            int v = rxAwaitKt$awaitFirstOrElse$10.label;
            if((v & 0x80000000) == 0) {
                rxAwaitKt$awaitFirstOrElse$10 = new ContinuationImpl(d0) {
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
                        return RxAwaitKt.awaitFirstOrElse(null, null, this);
                    }
                };
            }
            else {
                rxAwaitKt$awaitFirstOrElse$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxAwaitKt$awaitFirstOrElse$10 = new ContinuationImpl(d0) {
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
                    return RxAwaitKt.awaitFirstOrElse(null, null, this);
                }
            };
        }
        Object object0 = rxAwaitKt$awaitFirstOrElse$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(rxAwaitKt$awaitFirstOrElse$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                rxAwaitKt$awaitFirstOrElse$10.L$0 = a0;
                rxAwaitKt$awaitFirstOrElse$10.label = 1;
                object0 = RxAwaitKt.a(f0, Mode.FIRST_OR_DEFAULT, null, rxAwaitKt$awaitFirstOrElse$10);
                if(object0 == object1) {
                    return object1;
                }
                return object0 == null ? a0.invoke() : object0;
            }
            case 1: {
                a0 = (U7.a)rxAwaitKt$awaitFirstOrElse$10.L$0;
                r.throwOnFailure(object0);
                return object0 == null ? a0.invoke() : object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object awaitFirstOrNull(F f0, d d0) {
        return RxAwaitKt.a(f0, Mode.FIRST_OR_DEFAULT, null, d0);
    }

    public static final Object awaitLast(F f0, d d0) {
        return RxAwaitKt.a(f0, Mode.LAST, null, d0);
    }

    @kotlin.f
    public static final Object awaitOrDefault(w w0, Object object0, d d0) {
        kotlinx.coroutines.rx2.RxAwaitKt.awaitOrDefault.1 rxAwaitKt$awaitOrDefault$10;
        if(d0 instanceof kotlinx.coroutines.rx2.RxAwaitKt.awaitOrDefault.1) {
            rxAwaitKt$awaitOrDefault$10 = (kotlinx.coroutines.rx2.RxAwaitKt.awaitOrDefault.1)d0;
            int v = rxAwaitKt$awaitOrDefault$10.label;
            if((v & 0x80000000) == 0) {
                rxAwaitKt$awaitOrDefault$10 = new ContinuationImpl(d0) {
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
                        return RxAwaitKt.awaitOrDefault(null, null, this);
                    }
                };
            }
            else {
                rxAwaitKt$awaitOrDefault$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxAwaitKt$awaitOrDefault$10 = new ContinuationImpl(d0) {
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
                    return RxAwaitKt.awaitOrDefault(null, null, this);
                }
            };
        }
        Object object1 = rxAwaitKt$awaitOrDefault$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(rxAwaitKt$awaitOrDefault$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                rxAwaitKt$awaitOrDefault$10.L$0 = object0;
                rxAwaitKt$awaitOrDefault$10.label = 1;
                object1 = RxAwaitKt.awaitSingleOrNull(w0, rxAwaitKt$awaitOrDefault$10);
                if(object1 == object2) {
                    return object2;
                }
                return object1 == null ? object0 : object1;
            }
            case 1: {
                object0 = rxAwaitKt$awaitOrDefault$10.L$0;
                r.throwOnFailure(object1);
                return object1 == null ? object0 : object1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object awaitSingle(F f0, d d0) {
        return RxAwaitKt.a(f0, Mode.SINGLE, null, d0);
    }

    public static final Object awaitSingle(w w0, d d0) {
        kotlinx.coroutines.rx2.RxAwaitKt.awaitSingle.1 rxAwaitKt$awaitSingle$10;
        if(d0 instanceof kotlinx.coroutines.rx2.RxAwaitKt.awaitSingle.1) {
            rxAwaitKt$awaitSingle$10 = (kotlinx.coroutines.rx2.RxAwaitKt.awaitSingle.1)d0;
            int v = rxAwaitKt$awaitSingle$10.label;
            if((v & 0x80000000) == 0) {
                rxAwaitKt$awaitSingle$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RxAwaitKt.awaitSingle(null, this);
                    }
                };
            }
            else {
                rxAwaitKt$awaitSingle$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxAwaitKt$awaitSingle$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RxAwaitKt.awaitSingle(null, this);
                }
            };
        }
        Object object0 = rxAwaitKt$awaitSingle$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(rxAwaitKt$awaitSingle$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                rxAwaitKt$awaitSingle$10.label = 1;
                object0 = RxAwaitKt.awaitSingleOrNull(w0, rxAwaitKt$awaitSingle$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(object0 == null) {
            throw new NoSuchElementException();
        }
        return object0;
    }

    public static final Object awaitSingleOrNull(w w0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        ((q)w0).subscribe(new kotlinx.coroutines.rx2.f(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final void disposeOnCancellation(kotlinx.coroutines.r r0, b b0) {
        r0.invokeOnCancellation(new l(b0) {
            final b $d;

            {
                this.$d = b0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                this.$d.dispose();
            }
        });
    }
}

