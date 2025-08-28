package kotlinx.coroutines.channels;

import U7.p;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public abstract class ChannelsKt__ChannelsKt {
    @f
    public static final void sendBlocking(C c0, Object object0) {
        if(r.isSuccess-impl(c0.trySend-JP2dKIU(object0))) {
            return;
        }
        j.runBlocking$default(null, new p(c0, object0, null) {
            final Object $element;
            final C $this_sendBlocking;
            int label;

            {
                this.$this_sendBlocking = c0;
                this.$element = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.channels.ChannelsKt__ChannelsKt.sendBlocking.1(this.$this_sendBlocking, this.$element, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__ChannelsKt.sendBlocking.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$this_sendBlocking.send(this.$element, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public static final Object trySendBlocking(C c0, Object object0) {
        Object object1 = c0.trySend-JP2dKIU(object0);
        if(!(object1 instanceof q)) {
            L l0 = (L)object1;
            return r.Companion.success-JP2dKIU(L.INSTANCE);
        }
        return ((r)j.runBlocking$default(null, new p(c0, object0, null) {
            final Object $element;
            final C $this_trySendBlocking;
            private Object L$0;
            int label;

            {
                this.$this_trySendBlocking = c0;
                this.$element = object0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__ChannelsKt.trySendBlocking.2(this.$this_trySendBlocking, this.$element, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__ChannelsKt.trySendBlocking.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        try {
                            this.label = 1;
                            if(this.$this_trySendBlocking.send(this.$element, this) == object1) {
                                return object1;
                            label_8:
                                kotlin.r.throwOnFailure(object0);
                            }
                            object2 = L.INSTANCE;
                            goto label_13;
                        }
                        catch(Throwable throwable0) {
                        }
                        break;
                    }
                    case 1: {
                        goto label_8;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                object2 = Result.constructor-impl(kotlin.r.createFailure(throwable0));
            label_13:
                if(Result.isSuccess-impl(object2)) {
                    return r.box-impl(r.Companion.success-JP2dKIU(L.INSTANCE));
                }
                Throwable throwable1 = Result.exceptionOrNull-impl(object2);
                return r.box-impl(r.Companion.closed-JP2dKIU(throwable1));
            }
        }, 1, null)).unbox-impl();
    }
}

