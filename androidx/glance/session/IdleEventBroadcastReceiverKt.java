package androidx.glance.session;

import U7.l;
import U7.p;
import android.content.Context;
import android.content.IntentFilter;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class IdleEventBroadcastReceiverKt {
    public static final Object observeIdleEvents(Context context0, l l0, l l1, d d0) {
        return W.coroutineScope(new p(context0, l1, l0, null) {
            final l $block;
            final Context $context;
            final l $onIdle;
            private Object L$0;
            int label;

            {
                this.$context = context0;
                this.$block = l0;
                this.$onIdle = l1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.session.IdleEventBroadcastReceiverKt.observeIdleEvents.2(this.$context, this.$block, this.$onIdle, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.IdleEventBroadcastReceiverKt.observeIdleEvents.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                androidx.glance.session.d d1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.glance.session.d d0 = new androidx.glance.session.d(new U7.a(this.$onIdle) {
                            final V $$this$coroutineScope;
                            final l $onIdle;

                            {
                                this.$$this$coroutineScope = v0;
                                this.$onIdle = l0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                androidx.glance.session.IdleEventBroadcastReceiverKt.observeIdleEvents.2.idleReceiver.1.1 idleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$10 = new p(null) {
                                    final l $onIdle;
                                    int label;

                                    {
                                        this.$onIdle = l0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.glance.session.IdleEventBroadcastReceiverKt.observeIdleEvents.2.idleReceiver.1.1(this.$onIdle, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.glance.session.IdleEventBroadcastReceiverKt.observeIdleEvents.2.idleReceiver.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                return this.$onIdle.invoke(this) == object1 ? object1 : L.INSTANCE;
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
                                };
                                kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, idleEventBroadcastReceiverKt$observeIdleEvents$2$idleReceiver$1$10, 3, null);
                            }
                        });
                        IntentFilter intentFilter0 = androidx.glance.session.d.Companion.getFilter();
                        this.$context.registerReceiver(d0, intentFilter0);
                        try {
                            d0.checkIdleStatus$glance_release(this.$context);
                            this.L$0 = d0;
                            this.label = 1;
                            object0 = this.$block.invoke(this);
                        }
                        catch(Throwable throwable0) {
                            d1 = d0;
                            this.$context.unregisterReceiver(d1);
                            throw throwable0;
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                        d1 = d0;
                        break;
                    }
                    case 1: {
                        d1 = (androidx.glance.session.d)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                        this.$context.unregisterReceiver(d1);
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$context.unregisterReceiver(d1);
                return object0;
            }
        }, d0);
    }
}

