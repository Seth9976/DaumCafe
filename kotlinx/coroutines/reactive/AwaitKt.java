package kotlinx.coroutines.reactive;

import O7.f;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.P;
import kotlinx.coroutines.s;
import oe.b;

public abstract class AwaitKt {
    public static final Object a(b b0, Mode mode0, Object object0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        h.injectCoroutineContext(b0, s0.getContext()).subscribe(new AwaitKt.awaitOne.2.1(s0, mode0, object0));
        Object object1 = s0.getResult();
        if(object1 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object1;
    }

    public static final Object access$awaitOne(b b0, Mode mode0, Object object0, d d0) {
        return AwaitKt.a(b0, mode0, object0, d0);
    }

    public static final void access$gotSignalInTerminalStateException(m m0, String s) {
        P.handleCoroutineException(m0, new IllegalStateException("\'" + s + "\' was called after the publisher already signalled being in a terminal state"));
    }

    public static final void access$moreThanOneValueProvidedException(m m0, Mode mode0) {
        P.handleCoroutineException(m0, new IllegalStateException("Only a single value was requested in \'" + mode0 + "\', but the publisher provided more"));
    }

    public static final Object awaitFirst(b b0, d d0) {
        return AwaitKt.a(b0, Mode.FIRST, null, d0);
    }

    public static final Object awaitFirstOrDefault(b b0, Object object0, d d0) {
        return AwaitKt.a(b0, Mode.FIRST_OR_DEFAULT, object0, d0);
    }

    public static final Object awaitFirstOrElse(b b0, U7.a a0, d d0) {
        kotlinx.coroutines.reactive.AwaitKt.awaitFirstOrElse.1 awaitKt$awaitFirstOrElse$10;
        if(d0 instanceof kotlinx.coroutines.reactive.AwaitKt.awaitFirstOrElse.1) {
            awaitKt$awaitFirstOrElse$10 = (kotlinx.coroutines.reactive.AwaitKt.awaitFirstOrElse.1)d0;
            int v = awaitKt$awaitFirstOrElse$10.label;
            if((v & 0x80000000) == 0) {
                awaitKt$awaitFirstOrElse$10 = new ContinuationImpl(d0) {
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
                        return AwaitKt.awaitFirstOrElse(null, null, this);
                    }
                };
            }
            else {
                awaitKt$awaitFirstOrElse$10.label = v ^ 0x80000000;
            }
        }
        else {
            awaitKt$awaitFirstOrElse$10 = new ContinuationImpl(d0) {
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
                    return AwaitKt.awaitFirstOrElse(null, null, this);
                }
            };
        }
        Object object0 = awaitKt$awaitFirstOrElse$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(awaitKt$awaitFirstOrElse$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                awaitKt$awaitFirstOrElse$10.L$0 = a0;
                awaitKt$awaitFirstOrElse$10.label = 1;
                object0 = AwaitKt.a(b0, Mode.FIRST_OR_DEFAULT, null, awaitKt$awaitFirstOrElse$10);
                if(object0 == object1) {
                    return object1;
                }
                return object0 == null ? a0.invoke() : object0;
            }
            case 1: {
                a0 = (U7.a)awaitKt$awaitFirstOrElse$10.L$0;
                r.throwOnFailure(object0);
                return object0 == null ? a0.invoke() : object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object awaitFirstOrNull(b b0, d d0) {
        return AwaitKt.a(b0, Mode.FIRST_OR_DEFAULT, null, d0);
    }

    public static final Object awaitLast(b b0, d d0) {
        return AwaitKt.a(b0, Mode.LAST, null, d0);
    }

    public static final Object awaitSingle(b b0, d d0) {
        return AwaitKt.a(b0, Mode.SINGLE, null, d0);
    }

    @kotlin.f
    public static final Object awaitSingleOrDefault(b b0, Object object0, d d0) {
        return AwaitKt.a(b0, Mode.SINGLE_OR_DEFAULT, object0, d0);
    }

    @kotlin.f
    public static final Object awaitSingleOrElse(b b0, U7.a a0, d d0) {
        kotlinx.coroutines.reactive.AwaitKt.awaitSingleOrElse.1 awaitKt$awaitSingleOrElse$10;
        if(d0 instanceof kotlinx.coroutines.reactive.AwaitKt.awaitSingleOrElse.1) {
            awaitKt$awaitSingleOrElse$10 = (kotlinx.coroutines.reactive.AwaitKt.awaitSingleOrElse.1)d0;
            int v = awaitKt$awaitSingleOrElse$10.label;
            if((v & 0x80000000) == 0) {
                awaitKt$awaitSingleOrElse$10 = new ContinuationImpl(d0) {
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
                        return AwaitKt.awaitSingleOrElse(null, null, this);
                    }
                };
            }
            else {
                awaitKt$awaitSingleOrElse$10.label = v ^ 0x80000000;
            }
        }
        else {
            awaitKt$awaitSingleOrElse$10 = new ContinuationImpl(d0) {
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
                    return AwaitKt.awaitSingleOrElse(null, null, this);
                }
            };
        }
        Object object0 = awaitKt$awaitSingleOrElse$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(awaitKt$awaitSingleOrElse$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                awaitKt$awaitSingleOrElse$10.L$0 = a0;
                awaitKt$awaitSingleOrElse$10.label = 1;
                object0 = AwaitKt.a(b0, Mode.SINGLE_OR_DEFAULT, null, awaitKt$awaitSingleOrElse$10);
                if(object0 == object1) {
                    return object1;
                }
                return object0 == null ? a0.invoke() : object0;
            }
            case 1: {
                a0 = (U7.a)awaitKt$awaitSingleOrElse$10.L$0;
                r.throwOnFailure(object0);
                return object0 == null ? a0.invoke() : object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    @kotlin.f
    public static final Object awaitSingleOrNull(b b0, d d0) {
        return AwaitKt.a(b0, Mode.SINGLE_OR_DEFAULT, null, d0);
    }
}

