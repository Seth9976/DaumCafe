package app.cash.molecule;

import O7.d;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.j;

@d(c = "app.cash.molecule.MoleculeKt$immediateClockFlow$1", f = "molecule.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/i;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {1, 9, 0})
final class MoleculeKt.immediateClockFlow.1 extends SuspendLambda implements p {
    final p $body;
    private Object L$0;
    int label;

    public MoleculeKt.immediateClockFlow.1(p p0, kotlin.coroutines.d d0) {
        this.$body = p0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MoleculeKt.immediateClockFlow.1(this.$body, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((MoleculeKt.immediateClockFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                app.cash.molecule.MoleculeKt.immediateClockFlow.1.1 moleculeKt$immediateClockFlow$1$10 = new p(this.$body, null) {
                    final i $$this$flow;
                    final p $body;
                    private Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$$this$flow = i0;
                        this.$body = p0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new app.cash.molecule.MoleculeKt.immediateClockFlow.1.1(this.$$this$flow, this.$body, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((app.cash.molecule.MoleculeKt.immediateClockFlow.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        k k1;
                        GatedFrameClock gatedFrameClock1;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                V v0 = (V)this.L$0;
                                GatedFrameClock gatedFrameClock0 = new GatedFrameClock(v0);
                                k k0 = n.Channel$default(1, null, null, 6, null);
                                app.cash.molecule.MoleculeKt.immediateClockFlow.1.1.1 moleculeKt$immediateClockFlow$1$1$10 = new p(gatedFrameClock0, k0, null) {
                                    final p $body;
                                    final GatedFrameClock $clock;
                                    final k $outputBuffer;
                                    private Object L$0;
                                    int label;

                                    {
                                        this.$body = p0;
                                        this.$clock = gatedFrameClock0;
                                        this.$outputBuffer = k0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new app.cash.molecule.MoleculeKt.immediateClockFlow.1.1.1(this.$body, this.$clock, this.$outputBuffer, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                        return ((app.cash.molecule.MoleculeKt.immediateClockFlow.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        V v0 = (V)this.L$0;
                                        app.cash.molecule.MoleculeKt.immediateClockFlow.1.1.1.1 moleculeKt$immediateClockFlow$1$1$1$10 = new l(this.$outputBuffer) {
                                            final GatedFrameClock $clock;
                                            final k $outputBuffer;

                                            {
                                                this.$clock = gatedFrameClock0;
                                                this.$outputBuffer = k0;
                                                super(1);
                                            }

                                            @Override  // U7.l
                                            public Object invoke(Object object0) {
                                                this.invoke(object0);
                                                return L.INSTANCE;
                                            }

                                            public final void invoke(Object object0) {
                                                this.$clock.setRunning(false);
                                                kotlinx.coroutines.channels.r.getOrThrow-impl(this.$outputBuffer.trySend-JP2dKIU(object0));
                                            }
                                        };
                                        MoleculeKt.launchMolecule(v0, RecompositionMode.ContextClock, moleculeKt$immediateClockFlow$1$1$1$10, this.$body);
                                        return L.INSTANCE;
                                    }
                                };
                                j.launch(v0, gatedFrameClock0, CoroutineStart.UNDISPATCHED, moleculeKt$immediateClockFlow$1$1$10);
                                gatedFrameClock1 = gatedFrameClock0;
                                k1 = k0;
                                break;
                            }
                            case 1: {
                                k1 = (k)this.L$1;
                                gatedFrameClock1 = (GatedFrameClock)this.L$0;
                                r.throwOnFailure(object0);
                                goto label_29;
                            }
                            case 2: {
                                k1 = (k)this.L$1;
                                gatedFrameClock1 = (GatedFrameClock)this.L$0;
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        do {
                            Object object2 = k1.tryReceive-PtdJZtk();
                            if(kotlinx.coroutines.channels.r.isFailure-impl(object2)) {
                                gatedFrameClock1.setRunning(true);
                                this.L$0 = gatedFrameClock1;
                                this.L$1 = k1;
                                this.label = 1;
                                object0 = k1.receive(this);
                                if(object0 == object1) {
                                    return object1;
                                }
                            }
                            else {
                                object0 = kotlinx.coroutines.channels.r.getOrThrow-impl(object2);
                            }
                        label_29:
                            this.L$0 = gatedFrameClock1;
                            this.L$1 = k1;
                            this.label = 2;
                        }
                        while(this.$$this$flow.emit(object0, this) != object1);
                        return object1;
                    }
                };
                this.label = 1;
                return W.coroutineScope(moleculeKt$immediateClockFlow$1$10, this) == object1 ? object1 : L.INSTANCE;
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
}

