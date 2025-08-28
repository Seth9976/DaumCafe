package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class TapGestureDetectorKt {
    public static final q a;

    static {
        TapGestureDetectorKt.a = new TapGestureDetectorKt.NoPressGesture.1(null);
    }

    public static final Object access$awaitSecondDown(c c0, y y0, d d0) {
        return ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).withTimeoutOrNull(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getDoubleTapTimeoutMillis(), new TapGestureDetectorKt.awaitSecondDown.2(y0, null), d0);
    }

    public static final Object access$consumeUntilUp(c c0, d d0) {
        TapGestureDetectorKt.consumeUntilUp.1 tapGestureDetectorKt$consumeUntilUp$10;
        if(d0 instanceof TapGestureDetectorKt.consumeUntilUp.1) {
            tapGestureDetectorKt$consumeUntilUp$10 = (TapGestureDetectorKt.consumeUntilUp.1)d0;
            int v = tapGestureDetectorKt$consumeUntilUp$10.label;
            if((v & 0x80000000) == 0) {
                tapGestureDetectorKt$consumeUntilUp$10 = new TapGestureDetectorKt.consumeUntilUp.1(d0);
            }
            else {
                tapGestureDetectorKt$consumeUntilUp$10.label = v ^ 0x80000000;
            }
        }
        else {
            tapGestureDetectorKt$consumeUntilUp$10 = new TapGestureDetectorKt.consumeUntilUp.1(d0);
        }
        Object object0 = tapGestureDetectorKt$consumeUntilUp$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tapGestureDetectorKt$consumeUntilUp$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_31;
            }
            case 1: {
                c0 = (c)tapGestureDetectorKt$consumeUntilUp$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            List list0 = ((m)object0).getChanges();
            int v1 = list0.size();
            int v2 = 0;
            for(int v3 = 0; v3 < v1; ++v3) {
                ((y)list0.get(v3)).consume();
            }
            List list1 = ((m)object0).getChanges();
            int v4 = list1.size();
            while(true) {
                if(v2 >= v4) {
                    break alab1;
                }
                if(!((y)list1.get(v2)).getPressed()) {
                    ++v2;
                    continue;
                }
            label_31:
                tapGestureDetectorKt$consumeUntilUp$10.L$0 = c0;
                tapGestureDetectorKt$consumeUntilUp$10.label = 1;
                object0 = c.awaitPointerEvent$default(c0, null, tapGestureDetectorKt$consumeUntilUp$10, 1, null);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        return L.INSTANCE;
    }

    public static final Object awaitFirstDown(c c0, boolean z, PointerEventPass pointerEventPass0, d d0) {
        androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown.2 tapGestureDetectorKt$awaitFirstDown$20;
        if(d0 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown.2) {
            tapGestureDetectorKt$awaitFirstDown$20 = (androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown.2)d0;
            int v = tapGestureDetectorKt$awaitFirstDown$20.label;
            if((v & 0x80000000) == 0) {
                tapGestureDetectorKt$awaitFirstDown$20 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TapGestureDetectorKt.awaitFirstDown(null, false, null, this);
                    }
                };
            }
            else {
                tapGestureDetectorKt$awaitFirstDown$20.label = v ^ 0x80000000;
            }
        }
        else {
            tapGestureDetectorKt$awaitFirstDown$20 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                boolean Z$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TapGestureDetectorKt.awaitFirstDown(null, false, null, this);
                }
            };
        }
        Object object0 = tapGestureDetectorKt$awaitFirstDown$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tapGestureDetectorKt$awaitFirstDown$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_36;
            }
            case 1: {
                boolean z1 = tapGestureDetectorKt$awaitFirstDown$20.Z$0;
                PointerEventPass pointerEventPass1 = (PointerEventPass)tapGestureDetectorKt$awaitFirstDown$20.L$1;
                c c1 = (c)tapGestureDetectorKt$awaitFirstDown$20.L$0;
                r.throwOnFailure(object0);
                z = z1;
                c0 = c1;
                pointerEventPass0 = pointerEventPass1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            List list0 = ((m)object0).getChanges();
            int v1 = list0.size();
            int v2 = 0;
            while(true) {
                boolean z2 = true;
                if(v2 < v1) {
                    y y0 = (y)list0.get(v2);
                    if((z ? n.changedToDown(y0) : n.changedToDownIgnoreConsumed(y0))) {
                        ++v2;
                        continue;
                    }
                    else {
                        z2 = false;
                    }
                }
                break;
            }
            if(z2) {
                return ((m)object0).getChanges().get(0);
            }
        label_36:
            tapGestureDetectorKt$awaitFirstDown$20.L$0 = c0;
            tapGestureDetectorKt$awaitFirstDown$20.L$1 = pointerEventPass0;
            tapGestureDetectorKt$awaitFirstDown$20.Z$0 = z;
            tapGestureDetectorKt$awaitFirstDown$20.label = 1;
            c0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
            object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(pointerEventPass0, tapGestureDetectorKt$awaitFirstDown$20);
        }
        while(object0 != object1);
        return object1;
    }

    @f
    public static final Object awaitFirstDown(c c0, boolean z, d d0) {
        return TapGestureDetectorKt.awaitFirstDown(c0, z, PointerEventPass.Main, d0);
    }

    public static Object awaitFirstDown$default(c c0, boolean z, PointerEventPass pointerEventPass0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            pointerEventPass0 = PointerEventPass.Main;
        }
        return TapGestureDetectorKt.awaitFirstDown(c0, z, pointerEventPass0, d0);
    }

    public static Object awaitFirstDown$default(c c0, boolean z, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return TapGestureDetectorKt.awaitFirstDown(c0, z, d0);
    }

    public static final Object detectTapAndPress(H h0, q q0, l l0, d d0) {
        Object object0 = W.coroutineScope(new p(h0, q0, l0, new PressGestureScopeImpl(h0), null) {
            final q $onPress;
            final l $onTap;
            final PressGestureScopeImpl $pressScope;
            final H $this_detectTapAndPress;
            private Object L$0;
            int label;

            {
                this.$this_detectTapAndPress = h0;
                this.$onPress = q0;
                this.$onTap = l0;
                this.$pressScope = pressGestureScopeImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2(this.$this_detectTapAndPress, this.$onPress, this.$onTap, this.$pressScope, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1 tapGestureDetectorKt$detectTapAndPress$2$10 = new p(this.$onPress, this.$onTap, this.$pressScope, null) {
                            final V $$this$coroutineScope;
                            final q $onPress;
                            final l $onTap;
                            final PressGestureScopeImpl $pressScope;
                            private Object L$0;
                            int label;

                            {
                                this.$$this$coroutineScope = v0;
                                this.$onPress = q0;
                                this.$onTap = l0;
                                this.$pressScope = pressGestureScopeImpl0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1(this.$$this$coroutineScope, this.$onPress, this.$onTap, this.$pressScope, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object3;
                                Object object2;
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.1 tapGestureDetectorKt$detectTapAndPress$2$1$10 = new p(null) {
                                            final PressGestureScopeImpl $pressScope;
                                            int label;

                                            {
                                                this.$pressScope = pressGestureScopeImpl0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.1(this.$pressScope, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$pressScope.reset(this) == object1 ? object1 : L.INSTANCE;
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
                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapAndPress$2$1$10, 3, null);
                                        this.L$0 = c0;
                                        this.label = 1;
                                        object2 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 3, null);
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        goto label_16;
                                    }
                                    case 1: {
                                        c c1 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        c0 = c1;
                                        object2 = object0;
                                    label_16:
                                        ((y)object2).consume();
                                        if(this.$onPress != TapGestureDetectorKt.a) {
                                            androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.2 tapGestureDetectorKt$detectTapAndPress$2$1$20 = new p(this.$pressScope, ((y)object2), null) {
                                                final y $down;
                                                final q $onPress;
                                                final PressGestureScopeImpl $pressScope;
                                                int label;

                                                {
                                                    this.$onPress = q0;
                                                    this.$pressScope = pressGestureScopeImpl0;
                                                    this.$down = y0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.2(this.$onPress, this.$pressScope, this.$down, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            i i0 = i.box-impl(this.$down.getPosition-F1C5BW0());
                                                            this.label = 1;
                                                            return this.$onPress.invoke(this.$pressScope, i0, this) == object1 ? object1 : L.INSTANCE;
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
                                            kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapAndPress$2$1$20, 3, null);
                                        }
                                        this.L$0 = null;
                                        this.label = 2;
                                        object3 = TapGestureDetectorKt.waitForUpOrCancellation$default(c0, null, this, 1, null);
                                        if(object3 == object1) {
                                            return object1;
                                        }
                                        goto label_27;
                                    }
                                    case 2: {
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                r.throwOnFailure(object0);
                                object3 = object0;
                            label_27:
                                if(((y)object3) == null) {
                                    androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.3 tapGestureDetectorKt$detectTapAndPress$2$1$30 = new p(null) {
                                        final PressGestureScopeImpl $pressScope;
                                        int label;

                                        {
                                            this.$pressScope = pressGestureScopeImpl0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.3(this.$pressScope, d0);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((V)object0), ((d)object1));
                                        }

                                        public final Object invoke(V v0, d d0) {
                                            return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            r.throwOnFailure(object0);
                                            this.$pressScope.cancel();
                                            return L.INSTANCE;
                                        }
                                    };
                                    kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapAndPress$2$1$30, 3, null);
                                    return L.INSTANCE;
                                }
                                ((y)object3).consume();
                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.4 tapGestureDetectorKt$detectTapAndPress$2$1$40 = new p(null) {
                                    final PressGestureScopeImpl $pressScope;
                                    int label;

                                    {
                                        this.$pressScope = pressGestureScopeImpl0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.4(this.$pressScope, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress.2.1.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        if(this.label != 0) {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                        r.throwOnFailure(object0);
                                        this.$pressScope.release();
                                        return L.INSTANCE;
                                    }
                                };
                                kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapAndPress$2$1$40, 3, null);
                                l l0 = this.$onTap;
                                if(l0 != null) {
                                    l0.invoke(i.box-impl(((y)object3).getPosition-F1C5BW0()));
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return ForEachGestureKt.awaitEachGesture(this.$this_detectTapAndPress, tapGestureDetectorKt$detectTapAndPress$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectTapAndPress$default(H h0, q q0, l l0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            q0 = TapGestureDetectorKt.a;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        return TapGestureDetectorKt.detectTapAndPress(h0, q0, l0, d0);
    }

    public static final Object detectTapGestures(H h0, l l0, l l1, q q0, l l2, d d0) {
        Object object0 = W.coroutineScope(new p(h0, q0, l1, l0, l2, null) {
            final l $onDoubleTap;
            final l $onLongPress;
            final q $onPress;
            final l $onTap;
            final H $this_detectTapGestures;
            private Object L$0;
            int label;

            {
                this.$this_detectTapGestures = h0;
                this.$onPress = q0;
                this.$onLongPress = l0;
                this.$onDoubleTap = l1;
                this.$onTap = l2;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        PressGestureScopeImpl pressGestureScopeImpl0 = new PressGestureScopeImpl(this.$this_detectTapGestures);
                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1 tapGestureDetectorKt$detectTapGestures$2$10 = new p(this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, pressGestureScopeImpl0, null) {
                            final V $$this$coroutineScope;
                            final l $onDoubleTap;
                            final l $onLongPress;
                            final q $onPress;
                            final l $onTap;
                            final PressGestureScopeImpl $pressScope;
                            long J$0;
                            private Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            int label;

                            {
                                this.$$this$coroutineScope = v0;
                                this.$onPress = q0;
                                this.$onLongPress = l0;
                                this.$onDoubleTap = l1;
                                this.$onTap = l2;
                                this.$pressScope = pressGestureScopeImpl0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1(this.$$this$coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, this.$pressScope, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c0;
                                Ref.ObjectRef ref$ObjectRef0;
                                y y0;
                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.10 tapGestureDetectorKt$detectTapGestures$2$1$100;
                                c c5;
                                Object object6;
                                c c4;
                                Ref.ObjectRef ref$ObjectRef2;
                                y y2;
                                Object object3;
                                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                                Ref.ObjectRef ref$ObjectRef1;
                                long v;
                                y y1;
                                Object object2;
                                c c1;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c1 = (c)this.L$0;
                                        this.L$0 = c1;
                                        this.label = 1;
                                        object2 = TapGestureDetectorKt.awaitFirstDown$default(c1, false, null, this, 3, null);
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        goto label_19;
                                    }
                                    case 1: {
                                        c c2 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        c1 = c2;
                                        object2 = object0;
                                    label_19:
                                        y1 = (y)object2;
                                        y1.consume();
                                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.1 tapGestureDetectorKt$detectTapGestures$2$1$10 = new p(null) {
                                            final PressGestureScopeImpl $pressScope;
                                            int label;

                                            {
                                                this.$pressScope = pressGestureScopeImpl0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.1(this.$pressScope, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                                switch(this.label) {
                                                    case 0: {
                                                        r.throwOnFailure(object0);
                                                        this.label = 1;
                                                        return this.$pressScope.reset(this) == object1 ? object1 : L.INSTANCE;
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
                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$10, 3, null);
                                        if(this.$onPress != TapGestureDetectorKt.a) {
                                            androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.2 tapGestureDetectorKt$detectTapGestures$2$1$20 = new p(this.$pressScope, y1, null) {
                                                final y $down;
                                                final q $onPress;
                                                final PressGestureScopeImpl $pressScope;
                                                int label;

                                                {
                                                    this.$onPress = q0;
                                                    this.$pressScope = pressGestureScopeImpl0;
                                                    this.$down = y0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.2(this.$onPress, this.$pressScope, this.$down, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            i i0 = i.box-impl(this.$down.getPosition-F1C5BW0());
                                                            this.label = 1;
                                                            return this.$onPress.invoke(this.$pressScope, i0, this) == object1 ? object1 : L.INSTANCE;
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
                                            kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$20, 3, null);
                                        }
                                        v = this.$onLongPress == null ? 0x3FFFFFFFFFFFFFFFL : ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration().getLongPressTimeoutMillis();
                                        ref$ObjectRef1 = new Ref.ObjectRef();
                                        try {
                                            androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.3 tapGestureDetectorKt$detectTapGestures$2$1$30 = new p() {
                                                private Object L$0;
                                                int label;

                                                {
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.3(d0);
                                                    d1.L$0 = object0;
                                                    return d1;
                                                }

                                                public final Object invoke(c c0, d d0) {
                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.3)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((c)object0), ((d)object1));
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            this.label = 1;
                                                            object0 = TapGestureDetectorKt.waitForUpOrCancellation$default(((c)this.L$0), null, this, 1, null);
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
                                            this.L$1 = y1;
                                            this.L$2 = ref$ObjectRef1;
                                            this.L$3 = ref$ObjectRef1;
                                            this.J$0 = v;
                                            this.label = 2;
                                            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                                            object3 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.withTimeout(v, tapGestureDetectorKt$detectTapGestures$2$1$30, this);
                                            if(object3 == object1) {
                                                return object1;
                                            }
                                        }
                                        catch(PointerEventTimeoutCancellationException unused_ex) {
                                            c4 = c1;
                                            goto label_70;
                                        }
                                        c1 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                                        y2 = y1;
                                        ref$ObjectRef2 = ref$ObjectRef1;
                                        goto label_57;
                                    }
                                    case 2: {
                                        v = this.J$0;
                                        ref$ObjectRef1 = (Ref.ObjectRef)this.L$3;
                                        Ref.ObjectRef ref$ObjectRef3 = (Ref.ObjectRef)this.L$2;
                                        y1 = (y)this.L$1;
                                        c c3 = (c)this.L$0;
                                        try {
                                            r.throwOnFailure(object0);
                                            c1 = c3;
                                            y2 = y1;
                                            ref$ObjectRef2 = ref$ObjectRef3;
                                            object3 = object0;
                                        }
                                        catch(PointerEventTimeoutCancellationException unused_ex) {
                                            ref$ObjectRef1 = ref$ObjectRef3;
                                            c4 = c3;
                                            goto label_70;
                                        }
                                        try {
                                        label_57:
                                            ref$ObjectRef1.element = object3;
                                            Object object4 = ref$ObjectRef2.element;
                                            if(object4 == null) {
                                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.4 tapGestureDetectorKt$detectTapGestures$2$1$40 = new p(null) {
                                                    final PressGestureScopeImpl $pressScope;
                                                    int label;

                                                    {
                                                        this.$pressScope = pressGestureScopeImpl0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.4(this.$pressScope, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(V v0, d d0) {
                                                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        if(this.label != 0) {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                        r.throwOnFailure(object0);
                                                        this.$pressScope.cancel();
                                                        return L.INSTANCE;
                                                    }
                                                };
                                                kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$40, 3, null);
                                            }
                                            else {
                                                ((y)object4).consume();
                                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.5 tapGestureDetectorKt$detectTapGestures$2$1$50 = new p(null) {
                                                    final PressGestureScopeImpl $pressScope;
                                                    int label;

                                                    {
                                                        this.$pressScope = pressGestureScopeImpl0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.5(this.$pressScope, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(V v0, d d0) {
                                                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.5)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        if(this.label != 0) {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                        r.throwOnFailure(object0);
                                                        this.$pressScope.release();
                                                        return L.INSTANCE;
                                                    }
                                                };
                                                kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$50, 3, null);
                                            }
                                            goto label_89;
                                        }
                                        catch(PointerEventTimeoutCancellationException unused_ex) {
                                            ref$ObjectRef1 = ref$ObjectRef2;
                                            y1 = y2;
                                            c4 = c1;
                                        }
                                    label_70:
                                        l l0 = this.$onLongPress;
                                        if(l0 != null) {
                                            l0.invoke(i.box-impl(y1.getPosition-F1C5BW0()));
                                        }
                                        this.L$0 = c4;
                                        this.L$1 = ref$ObjectRef1;
                                        this.L$2 = null;
                                        this.L$3 = null;
                                        this.J$0 = v;
                                        this.label = 3;
                                        if(TapGestureDetectorKt.access$consumeUntilUp(c4, this) == object1) {
                                            return object1;
                                        }
                                        goto label_85;
                                    }
                                    case 3: {
                                        v = this.J$0;
                                        ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                                        c4 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                    label_85:
                                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.6 tapGestureDetectorKt$detectTapGestures$2$1$60 = new p(null) {
                                            final PressGestureScopeImpl $pressScope;
                                            int label;

                                            {
                                                this.$pressScope = pressGestureScopeImpl0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.6(this.$pressScope, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.6)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                this.$pressScope.release();
                                                return L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$60, 3, null);
                                        ref$ObjectRef2 = ref$ObjectRef1;
                                        c1 = c4;
                                    label_89:
                                        Object object5 = ref$ObjectRef2.element;
                                        if(object5 != null) {
                                            if(this.$onDoubleTap == null) {
                                                l l1 = this.$onTap;
                                                if(l1 != null) {
                                                    l1.invoke(i.box-impl(((y)object5).getPosition-F1C5BW0()));
                                                    return L.INSTANCE;
                                                }
                                            }
                                            else {
                                                this.L$0 = c1;
                                                this.L$1 = ref$ObjectRef2;
                                                this.L$2 = null;
                                                this.L$3 = null;
                                                this.J$0 = v;
                                                this.label = 4;
                                                object6 = TapGestureDetectorKt.access$awaitSecondDown(c1, ((y)object5), this);
                                                if(object6 == object1) {
                                                    return object1;
                                                }
                                                c5 = c1;
                                                goto label_113;
                                            }
                                        }
                                        break;
                                    }
                                    case 4: {
                                        v = this.J$0;
                                        Ref.ObjectRef ref$ObjectRef4 = (Ref.ObjectRef)this.L$1;
                                        c5 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        ref$ObjectRef2 = ref$ObjectRef4;
                                        object6 = object0;
                                    label_113:
                                        y y3 = (y)object6;
                                        if(y3 == null) {
                                            l l2 = this.$onTap;
                                            if(l2 != null) {
                                                l2.invoke(i.box-impl(((y)ref$ObjectRef2.element).getPosition-F1C5BW0()));
                                                return L.INSTANCE;
                                            }
                                        }
                                        else {
                                            androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.7 tapGestureDetectorKt$detectTapGestures$2$1$70 = new p(null) {
                                                final PressGestureScopeImpl $pressScope;
                                                int label;

                                                {
                                                    this.$pressScope = pressGestureScopeImpl0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.7(this.$pressScope, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.7)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            this.label = 1;
                                                            return this.$pressScope.reset(this) == object1 ? object1 : L.INSTANCE;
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
                                            kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$70, 3, null);
                                            if(this.$onPress != TapGestureDetectorKt.a) {
                                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.8 tapGestureDetectorKt$detectTapGestures$2$1$80 = new p(this.$pressScope, y3, null) {
                                                    final q $onPress;
                                                    final PressGestureScopeImpl $pressScope;
                                                    final y $secondDown;
                                                    int label;

                                                    {
                                                        this.$onPress = q0;
                                                        this.$pressScope = pressGestureScopeImpl0;
                                                        this.$secondDown = y0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.8(this.$onPress, this.$pressScope, this.$secondDown, d0);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((V)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(V v0, d d0) {
                                                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.8)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                i i0 = i.box-impl(this.$secondDown.getPosition-F1C5BW0());
                                                                this.label = 1;
                                                                return this.$onPress.invoke(this.$pressScope, i0, this) == object1 ? object1 : L.INSTANCE;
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
                                                kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$80, 3, null);
                                            }
                                            try {
                                                androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9 tapGestureDetectorKt$detectTapGestures$2$1$90 = new p(this.$onDoubleTap, this.$onTap, ref$ObjectRef2, this.$pressScope, null) {
                                                    final V $$this$coroutineScope;
                                                    final l $onDoubleTap;
                                                    final l $onTap;
                                                    final PressGestureScopeImpl $pressScope;
                                                    final Ref.ObjectRef $upOrCancel;
                                                    private Object L$0;
                                                    int label;

                                                    {
                                                        this.$$this$coroutineScope = v0;
                                                        this.$onDoubleTap = l0;
                                                        this.$onTap = l1;
                                                        this.$upOrCancel = ref$ObjectRef0;
                                                        this.$pressScope = pressGestureScopeImpl0;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        d d1 = new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9(this.$$this$coroutineScope, this.$onDoubleTap, this.$onTap, this.$upOrCancel, this.$pressScope, d0);
                                                        d1.L$0 = object0;
                                                        return d1;
                                                    }

                                                    public final Object invoke(c c0, d d0) {
                                                        return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((c)object0), ((d)object1));
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                                        switch(this.label) {
                                                            case 0: {
                                                                r.throwOnFailure(object0);
                                                                this.label = 1;
                                                                object0 = TapGestureDetectorKt.waitForUpOrCancellation$default(((c)this.L$0), null, this, 1, null);
                                                                if(object0 == object1) {
                                                                    return object1;
                                                                }
                                                                break;
                                                            }
                                                            case 1: {
                                                                r.throwOnFailure(object0);
                                                                break;
                                                            }
                                                            default: {
                                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                            }
                                                        }
                                                        if(((y)object0) != null) {
                                                            ((y)object0).consume();
                                                            androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.1 tapGestureDetectorKt$detectTapGestures$2$1$9$10 = new p(null) {
                                                                final PressGestureScopeImpl $pressScope;
                                                                int label;

                                                                {
                                                                    this.$pressScope = pressGestureScopeImpl0;
                                                                    super(2, d0);
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final d create(Object object0, d d0) {
                                                                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.1(this.$pressScope, d0);
                                                                }

                                                                @Override  // U7.p
                                                                public Object invoke(Object object0, Object object1) {
                                                                    return this.invoke(((V)object0), ((d)object1));
                                                                }

                                                                public final Object invoke(V v0, d d0) {
                                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                                }

                                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                public final Object invokeSuspend(Object object0) {
                                                                    if(this.label != 0) {
                                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                    }
                                                                    r.throwOnFailure(object0);
                                                                    this.$pressScope.release();
                                                                    return L.INSTANCE;
                                                                }
                                                            };
                                                            kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$9$10, 3, null);
                                                            i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
                                                            this.$onDoubleTap.invoke(i0);
                                                            return L.INSTANCE;
                                                        }
                                                        androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.2 tapGestureDetectorKt$detectTapGestures$2$1$9$20 = new p(null) {
                                                            final PressGestureScopeImpl $pressScope;
                                                            int label;

                                                            {
                                                                this.$pressScope = pressGestureScopeImpl0;
                                                                super(2, d0);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final d create(Object object0, d d0) {
                                                                return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.2(this.$pressScope, d0);
                                                            }

                                                            @Override  // U7.p
                                                            public Object invoke(Object object0, Object object1) {
                                                                return this.invoke(((V)object0), ((d)object1));
                                                            }

                                                            public final Object invoke(V v0, d d0) {
                                                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.9.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                            }

                                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                            public final Object invokeSuspend(Object object0) {
                                                                if(this.label != 0) {
                                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                                }
                                                                r.throwOnFailure(object0);
                                                                this.$pressScope.cancel();
                                                                return L.INSTANCE;
                                                            }
                                                        };
                                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$9$20, 3, null);
                                                        l l0 = this.$onTap;
                                                        if(l0 != null) {
                                                            l0.invoke(i.box-impl(((y)this.$upOrCancel.element).getPosition-F1C5BW0()));
                                                            return L.INSTANCE;
                                                        }
                                                        return null;
                                                    }
                                                };
                                                this.L$0 = c5;
                                                this.L$1 = ref$ObjectRef2;
                                                this.L$2 = y3;
                                                this.label = 5;
                                                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c5).withTimeout(v, tapGestureDetectorKt$detectTapGestures$2$1$90, this) == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            catch(PointerEventTimeoutCancellationException unused_ex) {
                                                y0 = y3;
                                                c0 = c5;
                                                ref$ObjectRef0 = ref$ObjectRef2;
                                            }
                                        label_134:
                                            l l3 = this.$onTap;
                                            if(l3 != null) {
                                                l3.invoke(i.box-impl(((y)ref$ObjectRef0.element).getPosition-F1C5BW0()));
                                            }
                                            l l4 = this.$onLongPress;
                                            if(l4 != null) {
                                                l4.invoke(i.box-impl(y0.getPosition-F1C5BW0()));
                                            }
                                            this.L$0 = null;
                                            this.L$1 = null;
                                            this.L$2 = null;
                                            this.label = 6;
                                            if(TapGestureDetectorKt.access$consumeUntilUp(c0, this) == object1) {
                                                return object1;
                                            }
                                            tapGestureDetectorKt$detectTapGestures$2$1$100 = new p(null) {
                                                final PressGestureScopeImpl $pressScope;
                                                int label;

                                                {
                                                    this.$pressScope = pressGestureScopeImpl0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.10(this.$pressScope, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.10)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    if(this.label != 0) {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                    r.throwOnFailure(object0);
                                                    this.$pressScope.release();
                                                    return L.INSTANCE;
                                                }
                                            };
                                            kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$100, 3, null);
                                            return L.INSTANCE;
                                        }
                                        break;
                                    }
                                    case 5: {
                                        y0 = (y)this.L$2;
                                        ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                        c0 = (c)this.L$0;
                                        try {
                                            r.throwOnFailure(object0);
                                            return L.INSTANCE;
                                        }
                                        catch(PointerEventTimeoutCancellationException unused_ex) {
                                            goto label_134;
                                        }
                                    }
                                    case 6: {
                                        r.throwOnFailure(object0);
                                        tapGestureDetectorKt$detectTapGestures$2$1$100 = new p(null) {
                                            final PressGestureScopeImpl $pressScope;
                                            int label;

                                            {
                                                this.$pressScope = pressGestureScopeImpl0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final d create(Object object0, d d0) {
                                                return new androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.10(this.$pressScope, d0);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((V)object0), ((d)object1));
                                            }

                                            public final Object invoke(V v0, d d0) {
                                                return ((androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures.2.1.10)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                this.$pressScope.release();
                                                return L.INSTANCE;
                                            }
                                        };
                                        kotlinx.coroutines.l.launch$default(this.$$this$coroutineScope, null, null, tapGestureDetectorKt$detectTapGestures$2$1$100, 3, null);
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
                        return ForEachGestureKt.awaitEachGesture(this.$this_detectTapGestures, tapGestureDetectorKt$detectTapGestures$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectTapGestures$default(H h0, l l0, l l1, q q0, l l2, d d0, int v, Object object0) {
        l l3 = (v & 1) == 0 ? l0 : null;
        l l4 = (v & 2) == 0 ? l1 : null;
        if((v & 4) != 0) {
            q0 = TapGestureDetectorKt.a;
        }
        return (v & 8) == 0 ? TapGestureDetectorKt.detectTapGestures(h0, l3, l4, q0, l2, d0) : TapGestureDetectorKt.detectTapGestures(h0, l3, l4, q0, null, d0);
    }

    public static final Object waitForUpOrCancellation(c c0, PointerEventPass pointerEventPass0, d d0) {
        c c3;
        c c2;
        PointerEventPass pointerEventPass2;
        PointerEventPass pointerEventPass1;
        androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation.2 tapGestureDetectorKt$waitForUpOrCancellation$21;
        c c1;
        androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation.2 tapGestureDetectorKt$waitForUpOrCancellation$20;
        if(d0 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation.2) {
            tapGestureDetectorKt$waitForUpOrCancellation$20 = (androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation.2)d0;
            int v = tapGestureDetectorKt$waitForUpOrCancellation$20.label;
            if((v & 0x80000000) == 0) {
                tapGestureDetectorKt$waitForUpOrCancellation$20 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TapGestureDetectorKt.waitForUpOrCancellation(null, null, this);
                    }
                };
            }
            else {
                tapGestureDetectorKt$waitForUpOrCancellation$20.label = v ^ 0x80000000;
            }
        }
        else {
            tapGestureDetectorKt$waitForUpOrCancellation$20 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TapGestureDetectorKt.waitForUpOrCancellation(null, null, this);
                }
            };
        }
        Object object0 = tapGestureDetectorKt$waitForUpOrCancellation$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tapGestureDetectorKt$waitForUpOrCancellation$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                c1 = c0;
                tapGestureDetectorKt$waitForUpOrCancellation$21 = tapGestureDetectorKt$waitForUpOrCancellation$20;
                pointerEventPass1 = pointerEventPass0;
                goto label_36;
            }
            case 1: {
                pointerEventPass2 = (PointerEventPass)tapGestureDetectorKt$waitForUpOrCancellation$20.L$1;
                c2 = (c)tapGestureDetectorKt$waitForUpOrCancellation$20.L$0;
                r.throwOnFailure(object0);
                goto label_45;
            }
            case 2: {
                pointerEventPass2 = (PointerEventPass)tapGestureDetectorKt$waitForUpOrCancellation$20.L$1;
                c3 = (c)tapGestureDetectorKt$waitForUpOrCancellation$20.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            tapGestureDetectorKt$waitForUpOrCancellation$21 = tapGestureDetectorKt$waitForUpOrCancellation$20;
            pointerEventPass1 = pointerEventPass2;
            List list0 = ((m)object0).getChanges();
            int v1 = list0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                if(((y)list0.get(v2)).isConsumed()) {
                    return null;
                }
            }
            c1 = c3;
        label_36:
            tapGestureDetectorKt$waitForUpOrCancellation$21.L$0 = c1;
            tapGestureDetectorKt$waitForUpOrCancellation$21.L$1 = pointerEventPass1;
            tapGestureDetectorKt$waitForUpOrCancellation$21.label = 1;
            c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
            object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).awaitPointerEvent(pointerEventPass1, tapGestureDetectorKt$waitForUpOrCancellation$21);
            if(object0 == object1) {
                return object1;
            }
            pointerEventPass2 = pointerEventPass1;
            tapGestureDetectorKt$waitForUpOrCancellation$20 = tapGestureDetectorKt$waitForUpOrCancellation$21;
        label_45:
            List list1 = ((m)object0).getChanges();
            int v3 = list1.size();
            int v4 = 0;
            while(true) {
                if(v4 >= v3) {
                    break alab1;
                }
                if(n.changedToUp(((y)list1.get(v4)))) {
                    ++v4;
                    continue;
                }
                List list2 = ((m)object0).getChanges();
                int v5 = list2.size();
                int v6 = 0;
                while(v6 < v5) {
                    y y0 = (y)list2.get(v6);
                    if(!y0.isConsumed() && !n.isOutOfBounds-jwHxaWs(y0, ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getSize-YbymL2g(), ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getExtendedTouchPadding-NH-jbRc())) {
                        ++v6;
                        continue;
                    }
                    return null;
                }
                tapGestureDetectorKt$waitForUpOrCancellation$20.L$0 = c2;
                tapGestureDetectorKt$waitForUpOrCancellation$20.L$1 = pointerEventPass2;
                tapGestureDetectorKt$waitForUpOrCancellation$20.label = 2;
                c3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2;
                object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c3).awaitPointerEvent(PointerEventPass.Final, tapGestureDetectorKt$waitForUpOrCancellation$20);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        return ((m)object0).getChanges().get(0);
    }

    @f
    public static final Object waitForUpOrCancellation(c c0, d d0) {
        return TapGestureDetectorKt.waitForUpOrCancellation(c0, PointerEventPass.Main, d0);
    }

    public static Object waitForUpOrCancellation$default(c c0, PointerEventPass pointerEventPass0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            pointerEventPass0 = PointerEventPass.Main;
        }
        return TapGestureDetectorKt.waitForUpOrCancellation(c0, pointerEventPass0, d0);
    }
}

