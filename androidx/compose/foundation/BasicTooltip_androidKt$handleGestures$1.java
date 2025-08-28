package androidx.compose.foundation;

import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", i = {}, l = {0x98}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.handleGestures.1 extends SuspendLambda implements p {
    final m $state;
    private Object L$0;
    int label;

    public BasicTooltip_androidKt.handleGestures.1(m m0, kotlin.coroutines.d d0) {
        this.$state = m0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new BasicTooltip_androidKt.handleGestures.1(this.$state, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(H h0, kotlin.coroutines.d d0) {
        return ((BasicTooltip_androidKt.handleGestures.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1 basicTooltip_androidKt$handleGestures$1$10 = new p(this.$state, null) {
                    final H $$this$pointerInput;
                    final m $state;
                    private Object L$0;
                    int label;

                    {
                        this.$$this$pointerInput = h0;
                        this.$state = m0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1(this.$$this$pointerInput, this.$state, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1 basicTooltip_androidKt$handleGestures$1$1$10 = new p(this.$state, null) {
                                    final V $$this$coroutineScope;
                                    final m $state;
                                    long J$0;
                                    private Object L$0;
                                    Object L$1;
                                    int label;

                                    {
                                        this.$$this$coroutineScope = v0;
                                        this.$state = m0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1(this.$$this$coroutineScope, this.$state, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        c c0;
                                        PointerEventPass pointerEventPass0;
                                        Object object3;
                                        Object object2;
                                        PointerEventPass pointerEventPass1;
                                        long v;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                    alab1:
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)(((c)this.L$0));
                                                v = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.getViewConfiguration().getLongPressTimeoutMillis();
                                                pointerEventPass1 = PointerEventPass.Initial;
                                                this.L$0 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                                                this.L$1 = pointerEventPass1;
                                                this.J$0 = v;
                                                this.label = 1;
                                                object2 = TapGestureDetectorKt.awaitFirstDown$default(suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0, false, pointerEventPass1, this, 1, null);
                                                if(object2 == object1) {
                                                    return object1;
                                                }
                                                c0 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                                                goto label_28;
                                            }
                                            case 1: {
                                                long v1 = this.J$0;
                                                PointerEventPass pointerEventPass2 = (PointerEventPass)this.L$1;
                                                c c1 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                                v = v1;
                                                pointerEventPass1 = pointerEventPass2;
                                                c0 = c1;
                                                object2 = object0;
                                            label_28:
                                                int v2 = ((y)object2).getType-T8wyACA();
                                                if(M.equals-impl0(v2, M.Companion.getTouch-T8wyACA()) || M.equals-impl0(v2, M.Companion.getStylus-T8wyACA())) {
                                                    try {
                                                        androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.1 basicTooltip_androidKt$handleGestures$1$1$1$10 = new p(null) {
                                                            final PointerEventPass $pass;
                                                            private Object L$0;
                                                            int label;

                                                            {
                                                                this.$pass = pointerEventPass0;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                                kotlin.coroutines.d d1 = new androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.1(this.$pass, d0);
                                                                d1.L$0 = object0;
                                                                return d1;
                                                            }

                                                            public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                                                return ((androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                switch(this.label) {
                                                                    case 0: {
                                                                        r.throwOnFailure(object0);
                                                                        this.label = 1;
                                                                        object0 = TapGestureDetectorKt.waitForUpOrCancellation(((c)this.L$0), this.$pass, this);
                                                                        return object0 == object1 ? object1 : object0;
                                                                    }
                                                                    case 1: {
                                                                        r.throwOnFailure(object0);
                                                                        return object0;
                                                                    }
                                                                    default: {
                                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                    }
                                                                }
                                                            }
                                                        };
                                                        this.L$0 = c0;
                                                        this.L$1 = pointerEventPass1;
                                                        this.label = 2;
                                                        if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).withTimeout(v, basicTooltip_androidKt$handleGestures$1$1$1$10, this) == object1) {
                                                            return object1;
                                                        }
                                                        break;
                                                    }
                                                    catch(PointerEventTimeoutCancellationException unused_ex) {
                                                        pointerEventPass0 = pointerEventPass1;
                                                    }
                                                label_37:
                                                    androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.2 basicTooltip_androidKt$handleGestures$1$1$1$20 = new p(null) {
                                                        final m $state;
                                                        int label;

                                                        {
                                                            this.$state = m0;
                                                            super(2, d0);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                            return new androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.2(this.$state, d0);
                                                        }

                                                        @Override  // U7.p
                                                        public Object invoke(Object object0, Object object1) {
                                                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                                        }

                                                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                            return ((androidx.compose.foundation.BasicTooltip_androidKt.handleGestures.1.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                        }

                                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                        public final Object invokeSuspend(Object object0) {
                                                            Object object1 = a.getCOROUTINE_SUSPENDED();
                                                            switch(this.label) {
                                                                case 0: {
                                                                    r.throwOnFailure(object0);
                                                                    this.label = 1;
                                                                    return ((BasicTooltipStateImpl)this.$state).show(MutatePriority.UserInput, this) == object1 ? object1 : L.INSTANCE;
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
                                                    l.launch$default(this.$$this$coroutineScope, null, null, basicTooltip_androidKt$handleGestures$1$1$1$20, 3, null);
                                                    this.L$0 = null;
                                                    this.L$1 = null;
                                                    this.label = 3;
                                                    object3 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(pointerEventPass0, this);
                                                    if(object3 == object1) {
                                                        return object1;
                                                    }
                                                    goto label_48;
                                                }
                                                break;
                                            }
                                            case 2: {
                                                pointerEventPass0 = (PointerEventPass)this.L$1;
                                                c0 = (c)this.L$0;
                                                try {
                                                    r.throwOnFailure(object0);
                                                    return L.INSTANCE;
                                                }
                                                catch(PointerEventTimeoutCancellationException unused_ex) {
                                                    goto label_37;
                                                }
                                            }
                                            case 3: {
                                                r.throwOnFailure(object0);
                                                object3 = object0;
                                            label_48:
                                                List list0 = ((androidx.compose.ui.input.pointer.m)object3).getChanges();
                                                int v3 = list0.size();
                                                for(int v4 = 0; true; ++v4) {
                                                    if(v4 >= v3) {
                                                        break alab1;
                                                    }
                                                    ((y)list0.get(v4)).consume();
                                                }
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        return L.INSTANCE;
                                    }
                                };
                                this.label = 1;
                                return ForEachGestureKt.awaitEachGesture(this.$$this$pointerInput, basicTooltip_androidKt$handleGestures$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                return W.coroutineScope(basicTooltip_androidKt$handleGestures$1$10, this) == object1 ? object1 : L.INSTANCE;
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

