package net.daum.android.cafe.v5.presentation.base;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.e0;

public interface CafeFlow {
    public static final CafeFlow.Companion Companion;

    static {
        CafeFlow.Companion = CafeFlow.Companion.a;
    }

    static Object access$emit$jd(CafeFlow cafeFlow0, r r0, Object object0, d d0) {
        return cafeFlow0.super.emit(r0, object0, d0);
    }

    static Object access$emit$jd(CafeFlow cafeFlow0, t t0, Object object0, d d0) {
        return cafeFlow0.super.emit(t0, object0, d0);
    }

    static Object access$invoke$jd(CafeFlow cafeFlow0, t t0) {
        return cafeFlow0.super.invoke(t0);
    }

    static Object access$lastValue$jd(CafeFlow cafeFlow0, r r0) {
        return cafeFlow0.super.lastValue(r0);
    }

    static Object access$lastValueOrNull$jd(CafeFlow cafeFlow0, r r0) {
        return cafeFlow0.super.lastValueOrNull(r0);
    }

    static boolean access$tryEmit$jd(CafeFlow cafeFlow0, r r0, Object object0) {
        return cafeFlow0.super.tryEmit(r0, object0);
    }

    static boolean access$tryEmit$jd(CafeFlow cafeFlow0, t t0, Object object0) {
        return cafeFlow0.super.tryEmit(t0, object0);
    }

    static Object access$update$jd(CafeFlow cafeFlow0, e0 e00, p p0, d d0) {
        return cafeFlow0.super.update(e00, p0, d0);
    }

    default Object emit(r r0, Object object0, d d0) {
        return CafeFlow.emit$suspendImpl(this, r0, object0, d0);
    }

    default Object emit(t t0, Object object0, d d0) {
        return CafeFlow.emit$suspendImpl(this, t0, object0, d0);
    }

    static Object emit$suspendImpl(CafeFlow cafeFlow0, r r0, Object object0, d d0) {
        h h0 = r0 instanceof h ? ((h)r0) : null;
        if(h0 != null) {
            Object object1 = h0.emit(object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    static Object emit$suspendImpl(CafeFlow cafeFlow0, t t0, Object object0, d d0) {
        i i0 = t0 instanceof i ? ((i)t0) : null;
        if(i0 != null) {
            Object object1 = i0.emit(object0, d0);
            return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    default Object invoke(t t0) {
        A.checkNotNullParameter(t0, "<this>");
        return ((i)t0).getValue();
    }

    default Object lastValue(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        Object object0 = null;
        h h0 = r0 instanceof h ? ((h)r0) : null;
        if(h0 != null) {
            object0 = h0.lastValue();
        }
        A.checkNotNull(object0);
        return object0;
    }

    default Object lastValueOrNull(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        h h0 = r0 instanceof h ? ((h)r0) : null;
        return h0 == null ? null : h0.lastValue();
    }

    default boolean tryEmit(r r0, Object object0) {
        A.checkNotNullParameter(r0, "<this>");
        h h0 = r0 instanceof h ? ((h)r0) : null;
        return h0 == null ? false : h0.tryEmit(object0);
    }

    default boolean tryEmit(t t0, Object object0) {
        A.checkNotNullParameter(t0, "<this>");
        i i0 = t0 instanceof i ? ((i)t0) : null;
        return i0 == null ? false : i0.tryEmit(object0);
    }

    default Object update(e0 e00, p p0, d d0) {
        return CafeFlow.update$suspendImpl(this, e00, p0, d0);
    }

    static Object update$suspendImpl(CafeFlow cafeFlow0, e0 e00, p p0, d d0) {
        X x4;
        int v1;
        X x3;
        net.daum.android.cafe.v5.presentation.base.CafeFlow.update.1 cafeFlow$update$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.base.CafeFlow.update.1) {
            cafeFlow$update$10 = (net.daum.android.cafe.v5.presentation.base.CafeFlow.update.1)d0;
            int v = cafeFlow$update$10.label;
            if((v & 0x80000000) == 0) {
                cafeFlow$update$10 = new ContinuationImpl(cafeFlow0, d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        CafeFlow.this = cafeFlow0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeFlow.update$suspendImpl(CafeFlow.this, null, null, this);
                    }
                };
            }
            else {
                cafeFlow$update$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeFlow$update$10 = new ContinuationImpl(cafeFlow0, d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    CafeFlow.this = cafeFlow0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeFlow.update$suspendImpl(CafeFlow.this, null, null, this);
                }
            };
        }
        Object object0 = cafeFlow$update$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(cafeFlow$update$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                i i0 = e00 instanceof i ? ((i)e00) : null;
                if(i0 != null) {
                    X x2 = (X)i0.getValue();
                    if(x2 != null) {
                        x3 = (X)x2.copyObj();
                        if(x3 != null) {
                            cafeFlow$update$10.L$0 = null;
                            cafeFlow$update$10.L$1 = e00;
                            cafeFlow$update$10.L$2 = null;
                            cafeFlow$update$10.L$3 = x3;
                            cafeFlow$update$10.L$4 = x3;
                            v1 = 0;
                            cafeFlow$update$10.I$0 = 0;
                            cafeFlow$update$10.label = 1;
                            if(p0.invoke(x3, cafeFlow$update$10) == object1) {
                                return object1;
                            }
                            x4 = x3;
                            goto label_50;
                        }
                    }
                }
                break;
            }
            case 1: {
                int v2 = cafeFlow$update$10.I$0;
                X x5 = (X)cafeFlow$update$10.L$4;
                X x6 = (X)cafeFlow$update$10.L$3;
                p p2 = (p)cafeFlow$update$10.L$2;
                e0 e02 = (e0)cafeFlow$update$10.L$1;
                CafeFlow cafeFlow2 = (CafeFlow)cafeFlow$update$10.L$0;
                kotlin.r.throwOnFailure(object0);
                x3 = x5;
                e00 = e02;
                x4 = x6;
                v1 = v2;
            label_50:
                cafeFlow$update$10.L$0 = null;
                cafeFlow$update$10.L$1 = null;
                cafeFlow$update$10.L$2 = null;
                cafeFlow$update$10.L$3 = x4;
                cafeFlow$update$10.L$4 = null;
                cafeFlow$update$10.I$0 = v1;
                cafeFlow$update$10.label = 2;
                if(((i)e00).emit(x3, cafeFlow$update$10) == object1) {
                    return object1;
                }
                break;
            }
            case 2: {
                X x0 = (X)cafeFlow$update$10.L$4;
                X x1 = (X)cafeFlow$update$10.L$3;
                p p1 = (p)cafeFlow$update$10.L$2;
                e0 e01 = (e0)cafeFlow$update$10.L$1;
                CafeFlow cafeFlow1 = (CafeFlow)cafeFlow$update$10.L$0;
                kotlin.r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

