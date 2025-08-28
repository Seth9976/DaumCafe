package androidx.compose.foundation.text.handwriting;

import O.i;
import U7.a;
import U7.p;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.input.pointer.T;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.m;
import g0.A;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;

public class StylusHandwritingNode extends m implements f, c1 {
    public static final int $stable = 8;
    public a q;
    public boolean r;
    public final T s;

    public StylusHandwritingNode(a a0) {
        super();
        this.q = a0;
        this.s = (T)this.b(Q.SuspendingPointerInputModifierNode(new p(null) {
            private Object L$0;
            int label;

            {
                StylusHandwritingNode.this = stylusHandwritingNode0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode.suspendingPointerInputModifierNode.1(StylusHandwritingNode.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.foundation.text.handwriting.StylusHandwritingNode.suspendingPointerInputModifierNode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((H)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        H h0 = (H)this.L$0;
                        androidx.compose.foundation.text.handwriting.StylusHandwritingNode.suspendingPointerInputModifierNode.1.1 stylusHandwritingNode$suspendingPointerInputModifierNode$1$10 = new p(null) {
                            private Object L$0;
                            Object L$1;
                            Object L$2;
                            int label;

                            {
                                StylusHandwritingNode.this = stylusHandwritingNode0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode.suspendingPointerInputModifierNode.1.1(StylusHandwritingNode.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.text.handwriting.StylusHandwritingNode.suspendingPointerInputModifierNode.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object6;
                                Object object5;
                                Object object4;
                                c c2;
                                PointerEventPass pointerEventPass0;
                                y y0;
                                Object object2;
                                c c0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                boolean z = true;
                            alab1:
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        this.L$0 = c0;
                                        this.label = 1;
                                        object2 = TapGestureDetectorKt.awaitFirstDown(c0, true, PointerEventPass.Initial, this);
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        goto label_14;
                                    }
                                    case 1: {
                                        c0 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        object2 = object0;
                                    label_14:
                                        y0 = (y)object2;
                                        if(!M.equals-impl0(y0.getType-T8wyACA(), M.Companion.getStylus-T8wyACA()) && !M.equals-impl0(y0.getType-T8wyACA(), M.Companion.getEraser-T8wyACA())) {
                                            return L.INSTANCE;
                                        }
                                        if(i.getX-impl(y0.getPosition-F1C5BW0()) < 0.0f || i.getX-impl(y0.getPosition-F1C5BW0()) >= ((float)A.getWidth-impl(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getSize-YbymL2g())) || i.getY-impl(y0.getPosition-F1C5BW0()) < 0.0f || i.getY-impl(y0.getPosition-F1C5BW0()) >= ((float)A.getHeight-impl(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getSize-YbymL2g()))) {
                                            z = false;
                                        }
                                        pointerEventPass0 = StylusHandwritingNode.access$getFocused$p(StylusHandwritingNode.this) || z ? PointerEventPass.Initial : PointerEventPass.Main;
                                        goto label_50;
                                    }
                                    case 2: {
                                        PointerEventPass pointerEventPass1 = (PointerEventPass)this.L$2;
                                        y y1 = (y)this.L$1;
                                        c c1 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        Object object3 = object0;
                                        pointerEventPass0 = pointerEventPass1;
                                        c2 = c1;
                                        y0 = y1;
                                        while(true) {
                                            List list0 = ((androidx.compose.ui.input.pointer.m)object3).getChanges();
                                            int v = list0.size();
                                            int v1 = 0;
                                            while(true) {
                                                object4 = null;
                                                if(v1 < v) {
                                                    object4 = list0.get(v1);
                                                    y y2 = (y)object4;
                                                    if(y2.isConsumed() || !x.equals-impl0(y2.getId-J3iCeTQ(), y0.getId-J3iCeTQ()) || !y2.getPressed()) {
                                                        ++v1;
                                                        continue;
                                                    }
                                                }
                                                break;
                                            }
                                            y y3 = (y)object4;
                                            if(y3 == null || y3.getUptimeMillis() - y0.getUptimeMillis() >= ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getViewConfiguration().getLongPressTimeoutMillis()) {
                                                y3 = null;
                                                goto label_45;
                                            }
                                            else if(i.getDistance-impl(i.minus-MK-Hz9U(y3.getPosition-F1C5BW0(), y0.getPosition-F1C5BW0())) > ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getViewConfiguration().getHandwritingSlop()) {
                                            label_45:
                                                if(y3 != null && ((Boolean)StylusHandwritingNode.this.getOnHandwritingSlopExceeded().invoke()).booleanValue()) {
                                                    y3.consume();
                                                    goto label_78;
                                                }
                                                return L.INSTANCE;
                                            }
                                            else {
                                                c0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2;
                                            label_50:
                                                this.L$0 = c0;
                                                this.L$1 = y0;
                                                this.L$2 = pointerEventPass0;
                                                this.label = 2;
                                                c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                                object3 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).awaitPointerEvent(pointerEventPass0, this);
                                                if(object3 != object1) {
                                                    continue;
                                                }
                                                break;
                                            }
                                            break alab1;
                                        }
                                        return object1;
                                    }
                                    case 3: {
                                        y y4 = (y)this.L$1;
                                        c c3 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        y0 = y4;
                                        c2 = c3;
                                        object5 = object0;
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                do {
                                    List list1 = ((androidx.compose.ui.input.pointer.m)object5).getChanges();
                                    int v2 = list1.size();
                                    int v3 = 0;
                                    while(true) {
                                        object6 = null;
                                        if(v3 < v2) {
                                            object6 = list1.get(v3);
                                            y y5 = (y)object6;
                                            if(y5.isConsumed() || !x.equals-impl0(y5.getId-J3iCeTQ(), y0.getId-J3iCeTQ()) || !y5.getPressed()) {
                                                ++v3;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    if(((y)object6) == null) {
                                        return L.INSTANCE;
                                    }
                                    ((y)object6).consume();
                                label_78:
                                    this.L$0 = c2;
                                    this.L$1 = y0;
                                    this.L$2 = null;
                                    this.label = 3;
                                    c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2;
                                    object5 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).awaitPointerEvent(PointerEventPass.Initial, this);
                                }
                                while(object5 != object1);
                                return object1;
                            }
                        };
                        this.label = 1;
                        return ForEachGestureKt.awaitEachGesture(h0, stylusHandwritingNode$suspendingPointerInputModifierNode$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        }));
    }

    public static final boolean access$getFocused$p(StylusHandwritingNode stylusHandwritingNode0) {
        return stylusHandwritingNode0.r;
    }

    public final a getOnHandwritingSlopExceeded() {
        return this.q;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean interceptOutOfBoundsChildEvents() {
        return c1.super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onCancelPointerInput() {
        ((SuspendingPointerInputModifierNodeImpl)this.s).onCancelPointerInput();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onDensityChange() {
        c1.super.onDensityChange();
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        this.r = d0.isFocused();
    }

    @Override  // androidx.compose.ui.node.c1
    public void onPointerEvent-H0pRuoY(androidx.compose.ui.input.pointer.m m0, PointerEventPass pointerEventPass0, long v) {
        ((SuspendingPointerInputModifierNodeImpl)this.s).onPointerEvent-H0pRuoY(m0, pointerEventPass0, v);
    }

    @Override  // androidx.compose.ui.node.c1
    public void onViewConfigurationChange() {
        c1.super.onViewConfigurationChange();
    }

    public final void resetPointerInputHandler() {
        ((SuspendingPointerInputModifierNodeImpl)this.s).resetPointerInputHandler();
    }

    public final void setOnHandwritingSlopExceeded(a a0) {
        this.q = a0;
    }

    @Override  // androidx.compose.ui.node.c1
    public boolean sharePointerInputWithSiblings() {
        return c1.super.sharePointerInputWithSiblings();
    }
}

