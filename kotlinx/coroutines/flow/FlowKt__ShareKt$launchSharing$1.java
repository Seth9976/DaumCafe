package kotlinx.coroutines.flow;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", i = {}, l = {210, 0xD6, 0xD7, 0xDD}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class FlowKt__ShareKt.launchSharing.1 extends SuspendLambda implements p {
    final Object $initialValue;
    final O $shared;
    final c0 $started;
    final h $upstream;
    int label;

    public FlowKt__ShareKt.launchSharing.1(c0 c00, h h0, O o0, Object object0, kotlin.coroutines.d d0) {
        this.$started = c00;
        this.$upstream = h0;
        this.$shared = o0;
        this.$initialValue = object0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new FlowKt__ShareKt.launchSharing.1(this.$started, this.$upstream, this.$shared, this.$initialValue, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((FlowKt__ShareKt.launchSharing.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                b0 b00 = c0.Companion;
                if(this.$started == b00.getEagerly()) {
                    this.label = 1;
                    if(this.$upstream.collect(this.$shared, this) == object1) {
                        return object1;
                    }
                }
                else if(this.$started == b00.getLazily()) {
                    e0 e00 = ((kotlinx.coroutines.flow.internal.a)this.$shared).getSubscriptionCount();
                    kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.1 flowKt__ShareKt$launchSharing$1$10 = new p() {
                        int I$0;
                        int label;

                        {
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.1(d0);
                            d1.I$0 = ((Number)object0).intValue();
                            return d1;
                        }

                        public final Object invoke(int v, kotlin.coroutines.d d0) {
                            return ((kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.1)this.create(v, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            return this.I$0 <= 0 ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                        }
                    };
                    this.label = 2;
                    if(j.first(e00, flowKt__ShareKt$launchSharing$1$10, this) == object1) {
                        return object1;
                    }
                label_19:
                    this.label = 3;
                    if(this.$upstream.collect(this.$shared, this) == object1) {
                        return object1;
                    }
                }
                else {
                    e0 e01 = ((kotlinx.coroutines.flow.internal.a)this.$shared).getSubscriptionCount();
                    h h0 = j.distinctUntilChanged(this.$started.command(e01));
                    kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.2 flowKt__ShareKt$launchSharing$1$20 = new p(this.$shared, this.$initialValue, null) {
                        final Object $initialValue;
                        final O $shared;
                        final h $upstream;
                        Object L$0;
                        int label;

                        {
                            this.$upstream = h0;
                            this.$shared = o0;
                            this.$initialValue = object0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.2(this.$upstream, this.$shared, this.$initialValue, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((SharingCommand)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(SharingCommand sharingCommand0, kotlin.coroutines.d d0) {
                            return ((kotlinx.coroutines.flow.FlowKt__ShareKt.launchSharing.1.2)this.create(sharingCommand0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    switch(E.$EnumSwitchMapping$0[((SharingCommand)this.L$0).ordinal()]) {
                                        case 1: {
                                            this.label = 1;
                                            return this.$upstream.collect(this.$shared, this) == object1 ? object1 : L.INSTANCE;
                                        }
                                        case 3: {
                                            Object object2 = this.$initialValue;
                                            if(object2 == Y.NO_VALUE) {
                                                this.$shared.resetReplayCache();
                                                return L.INSTANCE;
                                            }
                                            this.$shared.tryEmit(object2);
                                            return L.INSTANCE;
                                        }
                                        default: {
                                            return L.INSTANCE;
                                        }
                                    }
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
                    this.label = 4;
                    if(j.collectLatest(h0, flowKt__ShareKt$launchSharing$1$20, this) == object1) {
                        return object1;
                    }
                }
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                goto label_19;
            }
            case 1: 
            case 3: 
            case 4: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

