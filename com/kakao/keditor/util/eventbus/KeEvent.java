package com.kakao.keditor.util.eventbus;

import U7.p;
import com.kakao.keditor.request.KeditorRequest;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001E\u0010\u000B\u001A\b\u0012\u0004\u0012\u00028\u00000\n\"\u0006\b\u0000\u0010\t\u0018\u0001H\u0086\b¢\u0006\u0004\b\u000B\u0010\fR\u001A\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\u001D\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/keditor/util/eventbus/KeEvent;", "", "<init>", "()V", "Lcom/kakao/keditor/request/KeditorRequest;", "event", "Lkotlin/L;", "postInScope", "(Lcom/kakao/keditor/request/KeditorRequest;)V", "T", "Lkotlinx/coroutines/flow/h;", "subscribe", "()Lkotlinx/coroutines/flow/h;", "Lkotlinx/coroutines/flow/O;", "events", "Lkotlinx/coroutines/flow/O;", "Lkotlinx/coroutines/flow/U;", "mutableEvents", "Lkotlinx/coroutines/flow/U;", "getMutableEvents", "()Lkotlinx/coroutines/flow/U;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KeEvent {
    public static final KeEvent INSTANCE;
    private static final O events;
    private static final U mutableEvents;

    static {
        KeEvent.INSTANCE = new KeEvent();
        O o0 = Y.MutableSharedFlow$default(0, 0, null, 7, null);
        KeEvent.events = o0;
        KeEvent.mutableEvents = j.asSharedFlow(o0);
    }

    private KeEvent() {
        super();
    }

    public final U getMutableEvents() {
        return KeEvent.mutableEvents;
    }

    public final void postInScope(KeditorRequest keditorRequest0) {
        A.checkNotNullParameter(keditorRequest0, "event");
        l.launch$default(W.CoroutineScope(j0.getMain()), null, null, new p(null) {
            final KeditorRequest $event;
            int label;

            {
                this.$event = keditorRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.kakao.keditor.util.eventbus.KeEvent.postInScope.1(this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.kakao.keditor.util.eventbus.KeEvent.postInScope.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return KeEvent.events.emit(this.$event, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    public final h subscribe() {
        A.needClassReification();
        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1 keEvent$subscribe$$inlined$filter$10 = new h() {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                A.needClassReification();
                com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2 keEvent$subscribe$$inlined$filter$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.1 keEvent$subscribe$$inlined$filter$1$2$10;
                        if(d0 instanceof com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.1) {
                            keEvent$subscribe$$inlined$filter$1$2$10 = (com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.1)d0;
                            int v = keEvent$subscribe$$inlined$filter$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                keEvent$subscribe$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.this = keEvent$subscribe$$inlined$filter$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                keEvent$subscribe$$inlined$filter$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            keEvent$subscribe$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                Object L$1;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.this = keEvent$subscribe$$inlined$filter$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = keEvent$subscribe$$inlined$filter$1$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(keEvent$subscribe$$inlined$filter$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                i i0 = this.$this_unsafeFlow;
                                A.reifiedOperationMarker(3, "T");
                                if(object0 != null) {
                                    keEvent$subscribe$$inlined$filter$1$2$10.label = 1;
                                    if(i0.emit(object0, keEvent$subscribe$$inlined$filter$1$2$10) == object2) {
                                        return object2;
                                    }
                                }
                                return L.INSTANCE;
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

                    public final Object emit$$forInline(Object object0, d d0) {
                        new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2.1(this, d0);
                        i i0 = this.$this_unsafeFlow;
                        A.reifiedOperationMarker(3, "T");
                        if(object0 != null) {
                            i0.emit(object0, d0);
                        }
                        return L.INSTANCE;
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(keEvent$subscribe$$inlined$filter$1$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
                public final class com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.1 extends ContinuationImpl {
                    int label;
                    Object result;

                    public com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.1(com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1 keEvent$subscribe$$inlined$filter$10, d d0) {
                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.this = keEvent$subscribe$$inlined$filter$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.this.collect(null, this);
                    }
                }

            }

            public Object collect$$forInline(i i0, d d0) {
                new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.1(this, d0);
                A.needClassReification();
                com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2 keEvent$subscribe$$inlined$filter$1$20 = new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.filter.1.2(i0);
                this.$this_unsafeTransform$inlined.collect(keEvent$subscribe$$inlined$filter$1$20, d0);
                return L.INSTANCE;
            }
        };
        A.needClassReification();
        return new h() {
            final h $this_unsafeTransform$inlined;

            {
                this.$this_unsafeTransform$inlined = h0;
                super();
            }

            @Override  // kotlinx.coroutines.flow.h
            public Object collect(i i0, d d0) {
                A.needClassReification();
                com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2 keEvent$subscribe$$inlined$map$1$20 = new i() {
                    final i $this_unsafeFlow;

                    {
                        this.$this_unsafeFlow = i0;
                        super();
                    }

                    @Override  // kotlinx.coroutines.flow.i
                    public final Object emit(Object object0, d d0) {
                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.1 keEvent$subscribe$$inlined$map$1$2$10;
                        if(d0 instanceof com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.1) {
                            keEvent$subscribe$$inlined$map$1$2$10 = (com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.1)d0;
                            int v = keEvent$subscribe$$inlined$map$1$2$10.label;
                            if((v & 0x80000000) == 0) {
                                keEvent$subscribe$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                    Object L$0;
                                    int label;
                                    Object result;

                                    {
                                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.this = keEvent$subscribe$$inlined$map$1$20;
                                        super(d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        this.result = object0;
                                        this.label |= 0x80000000;
                                        return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.this.emit(null, this);
                                    }
                                };
                            }
                            else {
                                keEvent$subscribe$$inlined$map$1$2$10.label = v ^ 0x80000000;
                            }
                        }
                        else {
                            keEvent$subscribe$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                                Object L$0;
                                int label;
                                Object result;

                                {
                                    com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.this = keEvent$subscribe$$inlined$map$1$20;
                                    super(d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    this.result = object0;
                                    this.label |= 0x80000000;
                                    return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.this.emit(null, this);
                                }
                            };
                        }
                        Object object1 = keEvent$subscribe$$inlined$map$1$2$10.result;
                        Object object2 = a.getCOROUTINE_SUSPENDED();
                        switch(keEvent$subscribe$$inlined$map$1$2$10.label) {
                            case 0: {
                                r.throwOnFailure(object1);
                                A.reifiedOperationMarker(1, "T");
                                keEvent$subscribe$$inlined$map$1$2$10.label = 1;
                                return this.$this_unsafeFlow.emit(object0, keEvent$subscribe$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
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

                    public final Object emit$$forInline(Object object0, d d0) {
                        new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2.1(this, d0);
                        A.reifiedOperationMarker(1, "T");
                        this.$this_unsafeFlow.emit(object0, d0);
                        return L.INSTANCE;
                    }
                };
                Object object0 = this.$this_unsafeTransform$inlined.collect(keEvent$subscribe$$inlined$map$1$20, d0);
                return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

                @Metadata(k = 3, mv = {1, 9, 0}, xi = 0xB0)
                public final class com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.1 extends ContinuationImpl {
                    int label;
                    Object result;

                    public com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.1(com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1 keEvent$subscribe$$inlined$map$10, d d0) {
                        com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.this = keEvent$subscribe$$inlined$map$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.this.collect(null, this);
                    }
                }

            }

            public Object collect$$forInline(i i0, d d0) {
                new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.1(this, d0);
                A.needClassReification();
                com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2 keEvent$subscribe$$inlined$map$1$20 = new com.kakao.keditor.util.eventbus.KeEvent.subscribe..inlined.map.1.2(i0);
                this.$this_unsafeTransform$inlined.collect(keEvent$subscribe$$inlined$map$1$20, d0);
                return L.INSTANCE;
            }
        };
    }
}

