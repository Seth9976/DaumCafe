package kotlinx.coroutines.flow.internal;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.flow.i;

public final class CombineKt.zipImpl.1.1.2.1 implements i {
    public final m b;
    public final Object c;
    public final A d;
    public final i e;
    public final q f;
    public final D g;

    public CombineKt.zipImpl.1.1.2.1(m m0, Object object0, A a0, i i0, q q0, D d0) {
        super();
        this.b = m0;
        this.c = object0;
        this.d = a0;
        this.e = i0;
        this.f = q0;
        this.g = d0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.emit.1 combineKt$zipImpl$1$1$2$1$emit$10;
        if(d0 instanceof kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.emit.1) {
            combineKt$zipImpl$1$1$2$1$emit$10 = (kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.emit.1)d0;
            int v = combineKt$zipImpl$1$1$2$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                combineKt$zipImpl$1$1$2$1$emit$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        CombineKt.zipImpl.1.1.2.1.this = combineKt$zipImpl$1$1$2$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CombineKt.zipImpl.1.1.2.1.this.emit(null, this);
                    }
                };
            }
            else {
                combineKt$zipImpl$1$1$2$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            combineKt$zipImpl$1$1$2$1$emit$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    CombineKt.zipImpl.1.1.2.1.this = combineKt$zipImpl$1$1$2$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CombineKt.zipImpl.1.1.2.1.this.emit(null, this);
                }
            };
        }
        Object object1 = combineKt$zipImpl$1$1$2$1$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(combineKt$zipImpl$1$1$2$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.1 combineKt$zipImpl$1$1$2$1$10 = new p(this.e, this.f, object0, this.g, null) {
                    final D $collectJob;
                    final A $second;
                    final i $this_unsafeFlow;
                    final q $transform;
                    final Object $value;
                    Object L$0;
                    int label;

                    {
                        this.$second = a0;
                        this.$this_unsafeFlow = i0;
                        this.$transform = q0;
                        this.$value = object0;
                        this.$collectJob = d0;
                        super(2, d1);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.1(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, this.$collectJob, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((L)object0), ((d)object1));
                    }

                    public final Object invoke(L l0, d d0) {
                        return ((kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2.1.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        i i0;
                        Object object2;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                object2 = this.$second.receiveCatching-JP2dKIU(this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                goto label_12;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                object2 = ((kotlinx.coroutines.channels.r)object0).unbox-impl();
                            label_12:
                                D d0 = this.$collectJob;
                                if(object2 instanceof kotlinx.coroutines.channels.q) {
                                    Throwable throwable0 = kotlinx.coroutines.channels.r.exceptionOrNull-impl(object2);
                                    if(throwable0 == null) {
                                        throwable0 = new AbortFlowException(d0);
                                    }
                                    throw throwable0;
                                }
                                i0 = this.$this_unsafeFlow;
                                q q0 = this.$transform;
                                Object object3 = this.$value;
                                if(object2 == s.NULL) {
                                    object2 = null;
                                }
                                this.L$0 = i0;
                                this.label = 2;
                                object0 = q0.invoke(object3, object2, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                this.L$0 = null;
                                this.label = 3;
                                return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 2: {
                                break;
                            }
                            case 3: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        i0 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        this.L$0 = null;
                        this.label = 3;
                        return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                combineKt$zipImpl$1$1$2$1$emit$10.label = 1;
                return kotlinx.coroutines.flow.internal.d.withContextUndispatched(this.b, L.INSTANCE, this.c, combineKt$zipImpl$1$1$2$1$10, combineKt$zipImpl$1$1$2$1$emit$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

