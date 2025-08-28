package me.saket.telephoto.zoomable.internal;

import O.i;
import O.r;
import U7.l;
import U7.p;
import U7.q;
import Z7.B;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.w;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.k;

public abstract class TappableAndQuickZoomableKt {
    public static final boolean access$areWithinTouchTargetSize(H h0, y y0, y y1) {
        long v = h0.toSize-XkaWNTQ(h0.getViewConfiguration().getMinimumTouchTargetSize-MYxV2XQ());
        long v1 = i.minus-MK-Hz9U(y1.getPosition-F1C5BW0(), y0.getPosition-F1C5BW0());
        return Math.abs(i.getX-impl(v1)) < r.getWidth-impl(v) && Math.abs(i.getY-impl(v1)) < r.getHeight-impl(v);
    }

    public static final Object access$awaitSecondDown(c c0, y y0, d d0) {
        return ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).withTimeoutOrNull(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getDoubleTapTimeoutMillis(), new TappableAndQuickZoomableKt.awaitSecondDown.2(y0, null), d0);
    }

    public static final float access$calculateQuickZoomDelta(float f) {
        return B.coerceIn(f * 0.004f + 1.0f, 0.1f, 2.0f);
    }

    public static final float access$calculateQuickZoomDelta(y y0) {
        return B.coerceIn(i.getY-impl(n.positionChange(y0)) * 0.004f + 1.0f, 0.1f, 2.0f);
    }

    public static final Object access$consumeUntilUp(c c0, d d0) {
        TappableAndQuickZoomableKt.consumeUntilUp.1 tappableAndQuickZoomableKt$consumeUntilUp$10;
        if(d0 instanceof TappableAndQuickZoomableKt.consumeUntilUp.1) {
            tappableAndQuickZoomableKt$consumeUntilUp$10 = (TappableAndQuickZoomableKt.consumeUntilUp.1)d0;
            int v = tappableAndQuickZoomableKt$consumeUntilUp$10.label;
            if((v & 0x80000000) == 0) {
                tappableAndQuickZoomableKt$consumeUntilUp$10 = new TappableAndQuickZoomableKt.consumeUntilUp.1(d0);
            }
            else {
                tappableAndQuickZoomableKt$consumeUntilUp$10.label = v ^ 0x80000000;
            }
        }
        else {
            tappableAndQuickZoomableKt$consumeUntilUp$10 = new TappableAndQuickZoomableKt.consumeUntilUp.1(d0);
        }
        Object object0 = tappableAndQuickZoomableKt$consumeUntilUp$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(tappableAndQuickZoomableKt$consumeUntilUp$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                goto label_31;
            }
            case 1: {
                c0 = (c)tappableAndQuickZoomableKt$consumeUntilUp$10.L$0;
                kotlin.r.throwOnFailure(object0);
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
                tappableAndQuickZoomableKt$consumeUntilUp$10.L$0 = c0;
                tappableAndQuickZoomableKt$consumeUntilUp$10.label = 1;
                object0 = c.awaitPointerEvent$default(c0, null, tappableAndQuickZoomableKt$consumeUntilUp$10, 1, null);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$detectTapAndQuickZoomGestures(H h0, l l0, l l1, l l2, l l3, l l4, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2(l0, l2, l1, h0, l4, l3, null), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final w tappableAndQuickZoomable(w w0, l l0, l l1, l l2, l l3, U7.a a0, me.saket.telephoto.zoomable.internal.r r0, boolean z) {
        A.checkNotNullParameter(w0, "<this>");
        A.checkNotNullParameter(l0, "onPress");
        A.checkNotNullParameter(l3, "onDoubleTap");
        A.checkNotNullParameter(a0, "onQuickZoomStopped");
        A.checkNotNullParameter(r0, "transformable");
        return androidx.compose.ui.n.composed$default(w0, null, new q(l0, l1, l2, l3, a0, z, r0) {
            final boolean $gesturesEnabled;
            final l $onDoubleTap;
            final l $onLongPress;
            final l $onPress;
            final U7.a $onQuickZoomStopped;
            final l $onTap;
            final me.saket.telephoto.zoomable.internal.r $transformable;

            {
                this.$onPress = l0;
                this.$onTap = l1;
                this.$onLongPress = l2;
                this.$onDoubleTap = l3;
                this.$onQuickZoomStopped = a0;
                this.$gesturesEnabled = z;
                this.$transformable = r0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                A.checkNotNullParameter(w0, "$this$composed");
                ((s)o0).startReplaceableGroup(-736452009);
                a2 a20 = N1.rememberUpdatedState(this.$onPress, ((s)o0), 0);
                a2 a21 = N1.rememberUpdatedState(this.$onTap, ((s)o0), 0);
                a2 a22 = N1.rememberUpdatedState(this.$onLongPress, ((s)o0), 0);
                a2 a23 = N1.rememberUpdatedState(this.$onDoubleTap, ((s)o0), 0);
                a2 a24 = N1.rememberUpdatedState(this.$onQuickZoomStopped, ((s)o0), 0);
                ((s)o0).startReplaceableGroup(0xE2A708A4);
                Object object0 = ((s)o0).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = kotlinx.coroutines.channels.n.Channel$default(0x7FFFFFFF, null, null, 6, null);
                    ((s)o0).updateRememberedValue(object0);
                }
                ((s)o0).endReplaceableGroup();
                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1 tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$10 = new p(this.$transformable, a24, null) {
                    final a2 $onQuickZoomStopped$delegate;
                    final k $quickZoomEvents;
                    final me.saket.telephoto.zoomable.internal.r $transformable;
                    private Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;

                    {
                        this.$quickZoomEvents = k0;
                        this.$transformable = r0;
                        this.$onQuickZoomStopped$delegate = a20;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1(this.$quickZoomEvents, this.$transformable, this.$onQuickZoomStopped$delegate, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Ref.ObjectRef ref$ObjectRef2;
                        V v1;
                        Ref.ObjectRef ref$ObjectRef1;
                        Ref.ObjectRef ref$ObjectRef0;
                        V v0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                    alab1:
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                v0 = (V)this.L$0;
                                break;
                            }
                            case 1: {
                                ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                                ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                                v1 = (V)this.L$0;
                                kotlin.r.throwOnFailure(object0);
                                goto label_30;
                            }
                            case 2: {
                                ref$ObjectRef2 = (Ref.ObjectRef)this.L$1;
                                V v2 = (V)this.L$0;
                                try {
                                    v0 = v2;
                                    kotlin.r.throwOnFailure(object0);
                                    v0 = v2;
                                    while(true) {
                                    label_16:
                                        if((ref$ObjectRef2.element instanceof me.saket.telephoto.zoomable.internal.i ? ((me.saket.telephoto.zoomable.internal.i)ref$ObjectRef2.element) : null) != null) {
                                            me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.invoke$lambda$4(this.$onQuickZoomStopped$delegate).invoke();
                                        }
                                        break alab1;
                                    }
                                }
                                catch(CancellationException unused_ex) {
                                    break;
                                }
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        while(W.isActive(v0)) {
                            ref$ObjectRef0 = new Ref.ObjectRef();
                            this.L$0 = v0;
                            this.L$1 = ref$ObjectRef0;
                            this.L$2 = ref$ObjectRef0;
                            this.label = 1;
                            Object object2 = this.$quickZoomEvents.receive(this);
                            if(object2 == object1) {
                                return object1;
                            }
                            v1 = v0;
                            object0 = object2;
                            ref$ObjectRef1 = ref$ObjectRef0;
                            try {
                            label_30:
                                ref$ObjectRef0.element = object0;
                                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1.1 tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$1$10 = new p(this.$quickZoomEvents, null) {
                                    final Ref.ObjectRef $event;
                                    final k $quickZoomEvents;
                                    private Object L$0;
                                    Object L$1;
                                    int label;

                                    {
                                        this.$event = ref$ObjectRef0;
                                        this.$quickZoomEvents = k0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1.1(this.$event, this.$quickZoomEvents, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((me.saket.telephoto.zoomable.internal.q)object0), ((d)object1));
                                    }

                                    public final Object invoke(me.saket.telephoto.zoomable.internal.q q0, d d0) {
                                        return ((me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.1.1)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        me.saket.telephoto.zoomable.internal.q q1;
                                        Ref.ObjectRef ref$ObjectRef0;
                                        me.saket.telephoto.zoomable.internal.q q0;
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                kotlin.r.throwOnFailure(object0);
                                                q0 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                goto label_11;
                                            }
                                            case 1: {
                                                ref$ObjectRef0 = (Ref.ObjectRef)this.L$1;
                                                q1 = (me.saket.telephoto.zoomable.internal.q)this.L$0;
                                                kotlin.r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        while(true) {
                                            ref$ObjectRef0.element = object0;
                                            q0 = q1;
                                        label_11:
                                            Object object2 = this.$event.element;
                                            if(!(object2 instanceof j)) {
                                                break;
                                            }
                                            if(((j)object2) != null) {
                                                me.saket.telephoto.zoomable.internal.q.transformBy-0DeBYlg$default(q0, ((j)object2).getZoomDelta(), 0L, 0.0f, ((j)object2).getCentroid-F1C5BW0(), 6, null);
                                            }
                                            ref$ObjectRef0 = this.$event;
                                            this.L$0 = q0;
                                            this.L$1 = ref$ObjectRef0;
                                            this.label = 1;
                                            Object object3 = this.$quickZoomEvents.receive(this);
                                            if(object3 == object1) {
                                                return object1;
                                            }
                                            q1 = q0;
                                            object0 = object3;
                                        }
                                        return L.INSTANCE;
                                    }
                                };
                                this.L$0 = v1;
                                this.L$1 = ref$ObjectRef1;
                                this.L$2 = null;
                                this.label = 2;
                                if(((DefaultTransformableState)this.$transformable).transform(MutatePriority.UserInput, tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$1$10, this) != object1) {
                                    ref$ObjectRef2 = ref$ObjectRef1;
                                    v0 = v1;
                                    goto label_16;
                                }
                            }
                            catch(CancellationException unused_ex) {
                                v0 = v1;
                                continue;
                            }
                            return object1;
                        }
                        return L.INSTANCE;
                    }
                };
                EffectsKt.LaunchedEffect(L.INSTANCE, tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$10, ((s)o0), 70);
                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.2 tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$20 = new p(a21, a22, this.$gesturesEnabled, a23, ((k)object0), null) {
                    final boolean $gesturesEnabled;
                    final a2 $onDoubleTap$delegate;
                    final a2 $onLongPress$delegate;
                    final a2 $onPress$delegate;
                    final a2 $onTap$delegate;
                    final k $quickZoomEvents;
                    private Object L$0;
                    int label;

                    {
                        this.$onPress$delegate = a20;
                        this.$onTap$delegate = a21;
                        this.$onLongPress$delegate = a22;
                        this.$gesturesEnabled = z;
                        this.$onDoubleTap$delegate = a23;
                        this.$quickZoomEvents = k0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.2(this.$onPress$delegate, this.$onTap$delegate, this.$onLongPress$delegate, this.$gesturesEnabled, this.$onDoubleTap$delegate, this.$quickZoomEvents, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                H h0 = (H)this.L$0;
                                l l0 = me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.invoke$lambda$0(this.$onPress$delegate);
                                l l1 = me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.invoke$lambda$1(this.$onTap$delegate);
                                l l2 = me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.invoke$lambda$2(this.$onLongPress$delegate);
                                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.2.1 tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$2$10 = new l(this.$onDoubleTap$delegate) {
                                    final boolean $gesturesEnabled;
                                    final a2 $onDoubleTap$delegate;

                                    {
                                        this.$gesturesEnabled = z;
                                        this.$onDoubleTap$delegate = a20;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        if(this.$gesturesEnabled) {
                                            me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.invoke$lambda$3(this.$onDoubleTap$delegate).invoke(i.box-impl(v));
                                        }
                                    }
                                };
                                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.tappableAndQuickZoomable.1.2.2 tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$2$20 = new l(this.$quickZoomEvents) {
                                    final boolean $gesturesEnabled;
                                    final k $quickZoomEvents;

                                    {
                                        this.$gesturesEnabled = z;
                                        this.$quickZoomEvents = k0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((me.saket.telephoto.zoomable.internal.k)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(me.saket.telephoto.zoomable.internal.k k0) {
                                        A.checkNotNullParameter(k0, "it");
                                        if(this.$gesturesEnabled) {
                                            this.$quickZoomEvents.trySend-JP2dKIU(k0);
                                        }
                                    }
                                };
                                this.label = 1;
                                return TappableAndQuickZoomableKt.access$detectTapAndQuickZoomGestures(h0, l0, l1, l2, tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$2$10, tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$2$20, this) == object1 ? object1 : L.INSTANCE;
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
                };
                w w1 = Q.pointerInput(w0, Boolean.valueOf(this.$gesturesEnabled), tappableAndQuickZoomableKt$tappableAndQuickZoomable$1$20);
                ((s)o0).endReplaceableGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final l invoke$lambda$0(a2 a20) {
                return (l)a20.getValue();
            }

            private static final l invoke$lambda$1(a2 a20) {
                return (l)a20.getValue();
            }

            private static final l invoke$lambda$2(a2 a20) {
                return (l)a20.getValue();
            }

            private static final l invoke$lambda$3(a2 a20) {
                return (l)a20.getValue();
            }

            private static final U7.a invoke$lambda$4(a2 a20) {
                return (U7.a)a20.getValue();
            }
        }, 1, null);
    }
}

