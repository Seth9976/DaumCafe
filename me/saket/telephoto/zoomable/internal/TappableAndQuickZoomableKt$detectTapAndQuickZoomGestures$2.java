package me.saket.telephoto.zoomable.internal;

import O.i;
import O7.d;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;
import kotlin.time.A;
import kotlin.time.DurationUnit;
import kotlin.time.g;
import kotlin.time.z;

@d(c = "me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2", f = "tappableAndQuickZoomable.kt", i = {0, 1, 1, 2, 2, 3, 3, 4, 4, 4}, l = {0x75, 0x7E, 0x85, 0x89, 0x92, 0x97}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "$this$awaitEachGesture", "firstUp", "$this$awaitEachGesture", "firstUp", "$this$awaitEachGesture", "secondDown", "secondDownTime"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "J$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {1, 9, 0})
final class TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2 extends RestrictedSuspendLambda implements p {
    final l $onDoubleTap;
    final l $onLongPress;
    final l $onPress;
    final l $onQuickZoom;
    final l $onTap;
    final H $this_detectTapAndQuickZoomGestures;
    long J$0;
    private Object L$0;
    Object L$1;
    int label;

    public TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2(l l0, l l1, l l2, H h0, l l3, l l4, kotlin.coroutines.d d0) {
        this.$onPress = l0;
        this.$onLongPress = l1;
        this.$onTap = l2;
        this.$this_detectTapAndQuickZoomGestures = h0;
        this.$onQuickZoom = l3;
        this.$onDoubleTap = l4;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2(this.$onPress, this.$onLongPress, this.$onTap, this.$this_detectTapAndQuickZoomGestures, this.$onQuickZoom, this.$onDoubleTap, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(c c0, kotlin.coroutines.d d0) {
        return ((TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((c)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        y y4;
        long v1;
        c c2;
        y y3;
        y y2;
        y y1;
        c c1;
        Object object2;
        SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
        c c0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                c0 = (c)this.L$0;
                this.L$0 = c0;
                this.label = 1;
                object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 3, null);
                if(object0 == object1) {
                    return object1;
                }
                goto label_12;
            }
            case 1: {
                c0 = (c)this.L$0;
                r.throwOnFailure(object0);
            label_12:
                y y0 = (y)object0;
                y0.consume();
                i i0 = i.box-impl(y0.getPosition-F1C5BW0());
                this.$onPress.invoke(i0);
                long v = this.$onLongPress == null ? 0x3FFFFFFFFFFFFFFFL : ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration().getLongPressTimeoutMillis();
                try {
                    me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2.1 tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$10 = new p() {
                        private Object L$0;
                        int label;

                        {
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2.1(d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(c c0, kotlin.coroutines.d d0) {
                            return ((me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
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
                    this.L$0 = c0;
                    this.L$1 = y0;
                    this.label = 2;
                    suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    object2 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.withTimeout(v, tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$10, this);
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                    c1 = c0;
                    y1 = y0;
                    y2 = null;
                    goto label_43;
                }
                if(object2 == object1) {
                    return object1;
                }
                try {
                    c1 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0;
                    y1 = y0;
                    y2 = (y)object2;
                    goto label_40;
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                    y2 = null;
                    goto label_43;
                }
            }
            case 2: {
                y1 = (y)this.L$1;
                c1 = (c)this.L$0;
                try {
                    r.throwOnFailure(object0);
                    y2 = (y)object0;
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                    y2 = null;
                    goto label_43;
                }
            label_40:
                if(y2 != null) {
                    try {
                        y2.consume();
                    }
                    catch(PointerEventTimeoutCancellationException unused_ex) {
                    label_43:
                        l l0 = this.$onLongPress;
                        if(l0 != null) {
                            l0.invoke(i.box-impl(y1.getPosition-F1C5BW0()));
                        }
                        this.L$0 = c1;
                        this.L$1 = y2;
                        this.label = 3;
                        if(TappableAndQuickZoomableKt.access$consumeUntilUp(c1, this) == object1) {
                            return object1;
                        }
                    }
                }
                y3 = y2;
                goto label_56;
            }
            case 3: {
                y3 = (y)this.L$1;
                c1 = (c)this.L$0;
                r.throwOnFailure(object0);
            label_56:
                if(y3 == null) {
                    return L.INSTANCE;
                }
                this.L$0 = c1;
                this.L$1 = y3;
                this.label = 4;
                object0 = TappableAndQuickZoomableKt.access$awaitSecondDown(c1, y3, this);
                if(object0 == object1) {
                    return object1;
                }
                c2 = c1;
                goto label_69;
            }
            case 4: {
                y3 = (y)this.L$1;
                c1 = (c)this.L$0;
                r.throwOnFailure(object0);
                c2 = c1;
            label_69:
                v1 = A.INSTANCE.markNow-z9LOYto();
                if(((y)object0) != null) {
                    ((y)object0).consume();
                }
                if(((y)object0) == null) {
                    l l1 = this.$onTap;
                    if(l1 == null) {
                        return L.INSTANCE;
                    }
                    l1.invoke(i.box-impl(y3.getPosition-F1C5BW0()));
                    return L.INSTANCE;
                }
                if(!TappableAndQuickZoomableKt.access$areWithinTouchTargetSize(this.$this_detectTapAndQuickZoomGestures, y3, ((y)object0))) {
                    return L.INSTANCE;
                }
                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2.dragStart.1 tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$dragStart$10 = new p(((y)object0)) {
                    final l $onQuickZoom;
                    final y $secondDown;

                    {
                        this.$onQuickZoom = l0;
                        this.$secondDown = y0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((y)object0), ((Number)object1).floatValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(y y0, float f) {
                        kotlin.jvm.internal.A.checkNotNullParameter(y0, "change");
                        float f1 = TappableAndQuickZoomableKt.access$calculateQuickZoomDelta(f);
                        j j0 = new j(this.$secondDown.getPosition-F1C5BW0(), f1, null);
                        this.$onQuickZoom.invoke(j0);
                        y0.consume();
                    }
                };
                this.L$0 = c2;
                this.L$1 = (y)object0;
                this.J$0 = v1;
                this.label = 5;
                Object object3 = DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88(c2, ((y)object0).getId-J3iCeTQ(), tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$dragStart$10, this);
                if(object3 == object1) {
                    return object1;
                }
                y4 = (y)object0;
                object0 = object3;
                goto label_93;
            }
            case 5: {
                v1 = this.J$0;
                y4 = (y)this.L$1;
                c2 = (c)this.L$0;
                r.throwOnFailure(object0);
            label_93:
                if(((y)object0) == null) {
                    goto label_100;
                }
                me.saket.telephoto.zoomable.internal.TappableAndQuickZoomableKt.detectTapAndQuickZoomGestures.2.2 tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$20 = new l(y4) {
                    final l $onQuickZoom;
                    final y $secondDown;

                    {
                        this.$onQuickZoom = l0;
                        this.$secondDown = y0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((y)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(y y0) {
                        kotlin.jvm.internal.A.checkNotNullParameter(y0, "drag");
                        float f = TappableAndQuickZoomableKt.access$calculateQuickZoomDelta(y0);
                        j j0 = new j(this.$secondDown.getPosition-F1C5BW0(), f, null);
                        this.$onQuickZoom.invoke(j0);
                        y0.consume();
                    }
                };
                this.L$0 = null;
                this.L$1 = null;
                this.label = 6;
                if(DragGestureDetectorKt.verticalDrag-jO51t88(c2, y4.getId-J3iCeTQ(), tappableAndQuickZoomableKt$detectTapAndQuickZoomGestures$2$20, this) == object1) {
                    return object1;
                label_100:
                    if(g.compareTo-LRDsOJo(z.elapsedNow-UwyO8pc(v1), kotlin.time.i.toDuration(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getViewConfiguration().getDoubleTapTimeoutMillis(), DurationUnit.MILLISECONDS)) < 0) {
                        i i1 = i.box-impl(y4.getPosition-F1C5BW0());
                        this.$onDoubleTap.invoke(i1);
                    }
                    return L.INSTANCE;
                }
                this.$onQuickZoom.invoke(me.saket.telephoto.zoomable.internal.i.INSTANCE);
                return L.INSTANCE;
            }
            case 6: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        r.throwOnFailure(object0);
        this.$onQuickZoom.invoke(me.saket.telephoto.zoomable.internal.i.INSTANCE);
        return L.INSTANCE;
    }
}

