package androidx.compose.material3.internal;

import O7.d;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.material3.S2;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.o;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2", f = "BasicTooltip.android.kt", i = {}, l = {0xCF}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.handleGestures.2 extends SuspendLambda implements p {
    final S2 $state;
    private Object L$0;
    int label;

    public BasicTooltip_androidKt.handleGestures.2(S2 s20, kotlin.coroutines.d d0) {
        this.$state = s20;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new BasicTooltip_androidKt.handleGestures.2(this.$state, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((BasicTooltip_androidKt.handleGestures.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((H)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1 basicTooltip_androidKt$handleGestures$2$10 = new p(this.$state, null) {
                    final H $$this$pointerInput;
                    final S2 $state;
                    private Object L$0;
                    int label;

                    {
                        this.$$this$pointerInput = h0;
                        this.$state = s20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1(this.$$this$pointerInput, this.$state, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1 basicTooltip_androidKt$handleGestures$2$1$10 = new p(this.$state, null) {
                                    final V $$this$coroutineScope;
                                    final S2 $state;
                                    private Object L$0;
                                    Object L$1;
                                    int label;

                                    {
                                        this.$$this$coroutineScope = v0;
                                        this.$state = s20;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1(this.$$this$coroutineScope, this.$state, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        c c1;
                                        PointerEventPass pointerEventPass0;
                                        c c0;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                c0 = (c)this.L$0;
                                                pointerEventPass0 = PointerEventPass.Main;
                                                goto label_20;
                                            }
                                            case 1: {
                                                pointerEventPass0 = (PointerEventPass)this.L$1;
                                                c1 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        do {
                                            if(M.equals-impl0(((y)((m)object0).getChanges().get(0)).getType-T8wyACA(), M.Companion.getMouse-T8wyACA())) {
                                                int v = ((m)object0).getType-7fucELk();
                                                o o0 = androidx.compose.ui.input.pointer.p.Companion;
                                                if(androidx.compose.ui.input.pointer.p.equals-impl0(v, o0.getEnter-7fucELk())) {
                                                    androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1.1 basicTooltip_androidKt$handleGestures$2$1$1$10 = new p(null) {
                                                        final S2 $state;
                                                        int label;

                                                        {
                                                            this.$state = s20;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                            return new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1.1(this.$state, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                                        }

                                                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                            return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    this.label = 1;
                                                                    return this.$state.show(MutatePriority.UserInput, this) == object1 ? object1 : L.INSTANCE;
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
                                                    l.launch$default(this.$$this$coroutineScope, null, null, basicTooltip_androidKt$handleGestures$2$1$1$10, 3, null);
                                                }
                                                else if(androidx.compose.ui.input.pointer.p.equals-impl0(v, o0.getExit-7fucELk())) {
                                                    this.$state.dismiss();
                                                }
                                            }
                                            c0 = c1;
                                        label_20:
                                            this.L$0 = c0;
                                            this.L$1 = pointerEventPass0;
                                            this.label = 1;
                                            c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                            object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(pointerEventPass0, this);
                                        }
                                        while(object0 != object1);
                                        return object1;
                                    }
                                };
                                this.label = 1;
                                return this.$$this$pointerInput.awaitPointerEventScope(basicTooltip_androidKt$handleGestures$2$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                this.label = 1;
                return W.coroutineScope(basicTooltip_androidKt$handleGestures$2$10, this) == object1 ? object1 : L.INSTANCE;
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

