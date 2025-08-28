package androidx.compose.material3.internal;

import O7.d;
import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.material3.S2;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;

@d(c = "androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1", f = "BasicTooltip.android.kt", i = {}, l = {0xA2}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/H;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/H;)V"}, k = 3, mv = {1, 8, 0})
final class BasicTooltip_androidKt.handleGestures.1 extends SuspendLambda implements p {
    final S2 $state;
    private Object L$0;
    int label;

    public BasicTooltip_androidKt.handleGestures.1(S2 s20, kotlin.coroutines.d d0) {
        this.$state = s20;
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
                androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1 basicTooltip_androidKt$handleGestures$1$10 = new p(this.$state, null) {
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
                        kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1(this.$$this$pointerInput, this.$state, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1 basicTooltip_androidKt$handleGestures$1$1$10 = new p(this.$state, null) {
                                    final V $$this$coroutineScope;
                                    final S2 $state;
                                    long J$0;
                                    private Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    int label;

                                    {
                                        this.$$this$coroutineScope = v0;
                                        this.$state = s20;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                        kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1(this.$$this$coroutineScope, this.$state, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                        return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object3;
                                        P p3;
                                        P p2;
                                        PointerEventPass pointerEventPass1;
                                        c c1;
                                        P p1;
                                        Object object2;
                                        long v;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                c c0 = (c)this.L$0;
                                                P p0 = f0.MutableStateFlow(O7.a.boxBoolean(false));
                                                v = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getLongPressTimeoutMillis();
                                                this.L$0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                                this.L$1 = p0;
                                                this.L$2 = PointerEventPass.Initial;
                                                this.J$0 = v;
                                                this.label = 1;
                                                PointerEventPass pointerEventPass0 = PointerEventPass.Initial;
                                                object2 = TapGestureDetectorKt.awaitFirstDown$default(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0), false, PointerEventPass.Initial, this, 1, null);
                                                if(object2 == object1) {
                                                    return object1;
                                                }
                                                p1 = p0;
                                                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                                pointerEventPass1 = pointerEventPass0;
                                                goto label_27;
                                            }
                                            case 1: {
                                                long v1 = this.J$0;
                                                pointerEventPass1 = (PointerEventPass)this.L$2;
                                                p1 = (P)this.L$1;
                                                c1 = (c)this.L$0;
                                                r.throwOnFailure(object0);
                                                v = v1;
                                                object2 = object0;
                                            label_27:
                                                int v2 = ((y)object2).getType-T8wyACA();
                                                if(M.equals-impl0(v2, M.Companion.getTouch-T8wyACA()) || M.equals-impl0(v2, M.Companion.getStylus-T8wyACA())) {
                                                    try {
                                                        androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.1 basicTooltip_androidKt$handleGestures$1$1$1$10 = new p(null) {
                                                            final PointerEventPass $pass;
                                                            private Object L$0;
                                                            int label;

                                                            {
                                                                this.$pass = pointerEventPass0;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                                kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.1(this.$pass, d0);
                                                                d1.L$0 = object0;
                                                                return d1;
                                                            }

                                                            public final Object invoke(c c0, kotlin.coroutines.d d0) {
                                                                return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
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
                                                        this.L$0 = c1;
                                                        this.L$1 = p1;
                                                        this.L$2 = pointerEventPass1;
                                                        this.label = 2;
                                                        if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).withTimeout(v, basicTooltip_androidKt$handleGestures$1$1$1$10, this) == object1) {
                                                            return object1;
                                                        }
                                                        p3 = p1;
                                                        goto label_64;
                                                    }
                                                    catch(PointerEventTimeoutCancellationException unused_ex) {
                                                        p2 = p1;
                                                        goto label_52;
                                                    }
                                                    catch(Throwable throwable0) {
                                                        p2 = p1;
                                                        ((StateFlowImpl)p2).tryEmit(O7.a.boxBoolean(false));
                                                        throw throwable0;
                                                    }
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 2: {
                                                PointerEventPass pointerEventPass2 = (PointerEventPass)this.L$2;
                                                p3 = (P)this.L$1;
                                                c c2 = (c)this.L$0;
                                                try {
                                                    r.throwOnFailure(object0);
                                                }
                                                catch(PointerEventTimeoutCancellationException unused_ex) {
                                                    c1 = c2;
                                                    pointerEventPass1 = pointerEventPass2;
                                                    p2 = p3;
                                                    try {
                                                    label_52:
                                                        androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2 basicTooltip_androidKt$handleGestures$1$1$1$20 = new p(this.$state, null) {
                                                            final P $isLongPressedFlow;
                                                            final S2 $state;
                                                            Object L$0;
                                                            int label;

                                                            {
                                                                this.$isLongPressedFlow = p0;
                                                                this.$state = s20;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                                return new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2(this.$isLongPressedFlow, this.$state, d0);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                                                            }

                                                            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                                                                return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                Throwable throwable1;
                                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                                switch(this.label) {
                                                                    case 0: {
                                                                        r.throwOnFailure(object0);
                                                                        try {
                                                                            ((StateFlowImpl)this.$isLongPressedFlow).tryEmit(O7.a.boxBoolean(true));
                                                                            this.label = 1;
                                                                            if(this.$state.show(MutatePriority.PreventUserInput, this) == object1) {
                                                                                return object1;
                                                                            label_10:
                                                                                r.throwOnFailure(object0);
                                                                            }
                                                                            goto label_20;
                                                                        }
                                                                        catch(Throwable throwable0) {
                                                                            goto label_13;
                                                                        }
                                                                    }
                                                                    case 1: {
                                                                        goto label_10;
                                                                    label_13:
                                                                        androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1 basicTooltip_androidKt$handleGestures$1$1$1$2$10 = new p(null) {
                                                                            final S2 $state;
                                                                            boolean Z$0;
                                                                            int label;

                                                                            {
                                                                                this.$state = s20;
                                                                                super(2, d0);
                                                                            }

                                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                                                kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1(this.$state, d0);
                                                                                d1.Z$0 = ((Boolean)object0).booleanValue();
                                                                                return d1;
                                                                            }

                                                                            @Override  // U7.p
                                                                            public Object invoke(Object object0, Object object1) {
                                                                                return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
                                                                            }

                                                                            public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                                                                                return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                                                                            }

                                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Object invokeSuspend(Object object0) {
                                                                                if(this.label != 0) {
                                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                                }
                                                                                r.throwOnFailure(object0);
                                                                                if(!this.Z$0) {
                                                                                    this.$state.dismiss();
                                                                                }
                                                                                return L.INSTANCE;
                                                                            }
                                                                        };
                                                                        this.L$0 = throwable0;
                                                                        this.label = 3;
                                                                        if(j.collectLatest(this.$isLongPressedFlow, basicTooltip_androidKt$handleGestures$1$1$1$2$10, this) == object1) {
                                                                            return object1;
                                                                        }
                                                                        throwable1 = throwable0;
                                                                        throw throwable1;
                                                                    label_20:
                                                                        androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1 basicTooltip_androidKt$handleGestures$1$1$1$2$11 = new p(null) {
                                                                            final S2 $state;
                                                                            boolean Z$0;
                                                                            int label;

                                                                            {
                                                                                this.$state = s20;
                                                                                super(2, d0);
                                                                            }

                                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                                                kotlin.coroutines.d d1 = new androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1(this.$state, d0);
                                                                                d1.Z$0 = ((Boolean)object0).booleanValue();
                                                                                return d1;
                                                                            }

                                                                            @Override  // U7.p
                                                                            public Object invoke(Object object0, Object object1) {
                                                                                return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
                                                                            }

                                                                            public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                                                                                return ((androidx.compose.material3.internal.BasicTooltip_androidKt.handleGestures.1.1.1.2.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                                                                            }

                                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                            public final Object invokeSuspend(Object object0) {
                                                                                if(this.label != 0) {
                                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                                }
                                                                                r.throwOnFailure(object0);
                                                                                if(!this.Z$0) {
                                                                                    this.$state.dismiss();
                                                                                }
                                                                                return L.INSTANCE;
                                                                            }
                                                                        };
                                                                        this.label = 2;
                                                                        return j.collectLatest(this.$isLongPressedFlow, basicTooltip_androidKt$handleGestures$1$1$1$2$11, this) == object1 ? object1 : L.INSTANCE;
                                                                    }
                                                                    case 2: {
                                                                        r.throwOnFailure(object0);
                                                                        return L.INSTANCE;
                                                                    }
                                                                    case 3: {
                                                                        break;
                                                                    }
                                                                    default: {
                                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                    }
                                                                }
                                                                throwable1 = (Throwable)this.L$0;
                                                                r.throwOnFailure(object0);
                                                                throw throwable1;
                                                            }
                                                        };
                                                        l.launch$default(this.$$this$coroutineScope, null, CoroutineStart.UNDISPATCHED, basicTooltip_androidKt$handleGestures$1$1$1$20, 1, null);
                                                        this.L$0 = p2;
                                                        this.L$1 = null;
                                                        this.L$2 = null;
                                                        this.label = 3;
                                                        object3 = TapGestureDetectorKt.waitForUpOrCancellation(c1, pointerEventPass1, this);
                                                        if(object3 == object1) {
                                                            return object1;
                                                        }
                                                        goto label_69;
                                                    }
                                                    catch(Throwable throwable0) {
                                                        ((StateFlowImpl)p2).tryEmit(O7.a.boxBoolean(false));
                                                        throw throwable0;
                                                    }
                                                }
                                                catch(Throwable throwable0) {
                                                    p2 = p3;
                                                    ((StateFlowImpl)p2).tryEmit(O7.a.boxBoolean(false));
                                                    throw throwable0;
                                                }
                                            label_64:
                                                ((StateFlowImpl)p3).tryEmit(O7.a.boxBoolean(false));
                                                return L.INSTANCE;
                                            }
                                            case 3: {
                                                p2 = (P)this.L$0;
                                                try {
                                                    r.throwOnFailure(object0);
                                                    object3 = object0;
                                                label_69:
                                                    if(((y)object3) != null) {
                                                        ((y)object3).consume();
                                                    }
                                                }
                                                catch(Throwable throwable0) {
                                                    ((StateFlowImpl)p2).tryEmit(O7.a.boxBoolean(false));
                                                    throw throwable0;
                                                }
                                                ((StateFlowImpl)p2).tryEmit(O7.a.boxBoolean(false));
                                                break;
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

