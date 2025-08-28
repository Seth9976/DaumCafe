package androidx.compose.foundation.gestures;

import O.i;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.x;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.F1;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public abstract class DragGestureDetectorKt {
    public static final float a;

    static {
        DragGestureDetectorKt.a = 0.006944f;
    }

    public static final boolean a(m m0, long v) {
        List list0 = m0.getChanges();
        int v1 = list0.size();
        int v2 = 0;
        for(int v3 = 0; true; ++v3) {
            Object object0 = null;
            if(v3 >= v1) {
                break;
            }
            Object object1 = list0.get(v3);
            if(x.equals-impl0(((y)object1).getId-J3iCeTQ(), v)) {
                object0 = object1;
                break;
            }
        }
        if(((y)object0) != null && ((y)object0).getPressed()) {
            v2 = 1;
        }
        return 1 ^ v2;
    }

    public static final Object awaitDragOrCancellation-rnUCldI(c c0, long v, d d0) {
        Object object4;
        Object object2;
        Ref.LongRef ref$LongRef1;
        c c1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitDragOrCancellation.1 dragGestureDetectorKt$awaitDragOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitDragOrCancellation.1) {
            dragGestureDetectorKt$awaitDragOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitDragOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitDragOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                        return DragGestureDetectorKt.awaitDragOrCancellation-rnUCldI(null, 0L, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitDragOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                    return DragGestureDetectorKt.awaitDragOrCancellation-rnUCldI(null, 0L, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitDragOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitDragOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    return null;
                }
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = v;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                ref$LongRef1 = ref$LongRef0;
                goto label_60;
            }
            case 1: {
                ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitDragOrCancellation$10.L$1;
                c1 = (c)dragGestureDetectorKt$awaitDragOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            List list0 = ((m)object0).getChanges();
            int v2 = list0.size();
            int v3 = 0;
            int v4 = 0;
            while(true) {
                object2 = null;
                if(v4 < v2) {
                    Object object3 = list0.get(v4);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), ref$LongRef1.element)) {
                        object2 = object3;
                    }
                    else {
                        ++v4;
                        continue;
                    }
                }
                break;
            }
            y y0 = (y)object2;
            if(y0 == null) {
                y0 = null;
            }
            else if(n.changedToUpIgnoreConsumed(y0)) {
                List list1 = ((m)object0).getChanges();
                int v5 = list1.size();
                while(true) {
                    object4 = null;
                    if(v3 < v5) {
                        Object object5 = list1.get(v3);
                        if(((y)object5).getPressed()) {
                            object4 = object5;
                        }
                        else {
                            ++v3;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object4) != null) {
                    ref$LongRef1.element = ((y)object4).getId-J3iCeTQ();
                    goto label_60;
                }
            }
            else if(!n.positionChangedIgnoreConsumed(y0)) {
                goto label_60;
            }
            return y0 != null && !y0.isConsumed() ? y0 : null;
        label_60:
            dragGestureDetectorKt$awaitDragOrCancellation$10.L$0 = c1;
            dragGestureDetectorKt$awaitDragOrCancellation$10.L$1 = ref$LongRef1;
            dragGestureDetectorKt$awaitDragOrCancellation$10.label = 1;
            object0 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitDragOrCancellation$10, 1, null);
        }
        while(object0 != object1);
        return object1;
    }

    public static final Object awaitHorizontalDragOrCancellation-rnUCldI(c c0, long v, d d0) {
        Object object4;
        Object object2;
        Ref.LongRef ref$LongRef1;
        c c1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalDragOrCancellation.1 dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalDragOrCancellation.1) {
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalDragOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                        return DragGestureDetectorKt.awaitHorizontalDragOrCancellation-rnUCldI(null, 0L, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                    return DragGestureDetectorKt.awaitHorizontalDragOrCancellation-rnUCldI(null, 0L, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    return null;
                }
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = v;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                ref$LongRef1 = ref$LongRef0;
                goto label_60;
            }
            case 1: {
                ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.L$1;
                c1 = (c)dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            List list0 = ((m)object0).getChanges();
            int v2 = list0.size();
            int v3 = 0;
            int v4 = 0;
            while(true) {
                object2 = null;
                if(v4 < v2) {
                    Object object3 = list0.get(v4);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), ref$LongRef1.element)) {
                        object2 = object3;
                    }
                    else {
                        ++v4;
                        continue;
                    }
                }
                break;
            }
            y y0 = (y)object2;
            if(y0 == null) {
                y0 = null;
            }
            else if(n.changedToUpIgnoreConsumed(y0)) {
                List list1 = ((m)object0).getChanges();
                int v5 = list1.size();
                while(true) {
                    object4 = null;
                    if(v3 < v5) {
                        Object object5 = list1.get(v3);
                        if(((y)object5).getPressed()) {
                            object4 = object5;
                        }
                        else {
                            ++v3;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object4) != null) {
                    ref$LongRef1.element = ((y)object4).getId-J3iCeTQ();
                    goto label_60;
                }
            }
            else if(i.getX-impl(n.positionChangeIgnoreConsumed(y0)) == 0.0f) {
                goto label_60;
            }
            return y0 != null && !y0.isConsumed() ? y0 : null;
        label_60:
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.L$0 = c1;
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.L$1 = ref$LongRef1;
            dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10.label = 1;
            object0 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitHorizontalDragOrCancellation$10, 1, null);
        }
        while(object0 != object1);
        return object1;
    }

    public static final Object awaitHorizontalPointerSlopOrCancellation-gDDlDlE(c c0, long v, int v1, p p0, d d0) {
        Object object5;
        Object object3;
        X x1;
        y y0;
        float f3;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation.1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11;
        c c1;
        p p1;
        float f1;
        X x0;
        Ref.LongRef ref$LongRef0;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation.1 dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation.1) {
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation.1)d0;
            int v2 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.label;
            if((v2 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Orientation orientation0 = Orientation.Horizontal;
                if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    float f = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration(), v1);
                    ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    x0 = new X(orientation0);
                    f1 = f;
                    p1 = p0;
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    goto label_50;
                }
                return null;
            }
            case 1: {
                float f2 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.F$0;
                x0 = (X)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10;
                f3 = f2;
                p1 = p2;
                ref$LongRef0 = ref$LongRef1;
                goto label_63;
            }
            case 2: {
                float f4 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.F$0;
                y0 = (y)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$4;
                x1 = (X)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef2 = (Ref.LongRef)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$2;
                c c2 = (c)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f1 = f4;
                p1 = p3;
                ref$LongRef0 = ref$LongRef2;
                c1 = c2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            if(y0.isConsumed()) {
                return null;
            }
            x0 = x1;
            while(true) {
            label_50:
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$0 = p1;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$1 = c1;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$3 = x0;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.L$4 = null;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.F$0 = f1;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10.label = 1;
                Object object2 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10;
                f3 = f1;
                object0 = object2;
            label_63:
                List list0 = ((m)object0).getChanges();
                int v3 = list0.size();
                int v4 = 0;
                while(true) {
                    object3 = null;
                    if(v4 < v3) {
                        Object object4 = list0.get(v4);
                        if(x.equals-impl0(((y)object4).getId-J3iCeTQ(), ref$LongRef0.element)) {
                            object3 = object4;
                        }
                        else {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object3) == null || ((y)object3).isConsumed()) {
                    break alab1;
                }
                if(n.changedToUpIgnoreConsumed(((y)object3))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        break alab1;
                    }
                    ref$LongRef0.element = ((y)object5).getId-J3iCeTQ();
                }
                else {
                    i i0 = x0.addPointerInputChange-GcwITfU(((y)object3), f3);
                    if(i0 == null) {
                        goto label_101;
                    }
                    else {
                        p1.invoke(((y)object3), O7.a.boxFloat(i.getX-impl(i0.unbox-impl())));
                        if(((y)object3).isConsumed()) {
                            return (y)object3;
                        }
                        x0.reset();
                    }
                }
                f1 = f3;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11;
                continue;
            label_101:
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.L$0 = p1;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.L$1 = c1;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.L$3 = x0;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.L$4 = (y)object3;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.F$0 = f3;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11.label = 2;
                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11) == object1) {
                    return object1;
                }
                f1 = f3;
                dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$10 = dragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$11;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                x1 = x0;
                y0 = (y)object3;
                break;
            }
        }
        return null;
    }

    public static final Object awaitHorizontalTouchSlopOrCancellation-jO51t88(c c0, long v, p p0, d d0) {
        Object object5;
        Object object3;
        X x1;
        y y0;
        float f2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11;
        p p1;
        X x0;
        Ref.LongRef ref$LongRef0;
        float f;
        c c1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation.1) {
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.awaitHorizontalTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v2 = M.Companion.getTouch-T8wyACA();
                Orientation orientation0 = Orientation.Horizontal;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getCurrentEvent(), v)) {
                    f = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration(), v2);
                    ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    x0 = new X(orientation0);
                    p1 = p0;
                    goto label_50;
                }
                return null;
            }
            case 1: {
                float f1 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.F$0;
                x0 = (X)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10;
                f2 = f1;
                p1 = p2;
                ref$LongRef0 = ref$LongRef1;
                goto label_63;
            }
            case 2: {
                float f3 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.F$0;
                y0 = (y)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$4;
                x1 = (X)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef2 = (Ref.LongRef)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$2;
                c c2 = (c)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f = f3;
                p1 = p3;
                ref$LongRef0 = ref$LongRef2;
                c1 = c2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            if(y0.isConsumed()) {
                return null;
            }
            x0 = x1;
            while(true) {
            label_50:
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$0 = p1;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$1 = c1;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$3 = x0;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.L$4 = null;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.F$0 = f;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10.label = 1;
                Object object2 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10;
                f2 = f;
                object0 = object2;
            label_63:
                List list0 = ((m)object0).getChanges();
                int v3 = list0.size();
                int v4 = 0;
                while(true) {
                    object3 = null;
                    if(v4 < v3) {
                        Object object4 = list0.get(v4);
                        if(x.equals-impl0(((y)object4).getId-J3iCeTQ(), ref$LongRef0.element)) {
                            object3 = object4;
                        }
                        else {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object3) == null || ((y)object3).isConsumed()) {
                    break alab1;
                }
                if(n.changedToUpIgnoreConsumed(((y)object3))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        break alab1;
                    }
                    ref$LongRef0.element = ((y)object5).getId-J3iCeTQ();
                }
                else {
                    i i0 = x0.addPointerInputChange-GcwITfU(((y)object3), f2);
                    if(i0 == null) {
                        goto label_101;
                    }
                    else {
                        p1.invoke(((y)object3), O7.a.boxFloat(i.getX-impl(i0.unbox-impl())));
                        if(((y)object3).isConsumed()) {
                            return (y)object3;
                        }
                        x0.reset();
                    }
                }
                f = f2;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11;
                continue;
            label_101:
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.L$0 = p1;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.L$1 = c1;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.L$3 = x0;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.L$4 = (y)object3;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.F$0 = f2;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11.label = 2;
                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11) == object1) {
                    return object1;
                }
                f = f2;
                dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitHorizontalTouchSlopOrCancellation$11;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                x1 = x0;
                y0 = (y)object3;
                break;
            }
        }
        return null;
    }

    public static final Object awaitLongPressOrCancellation-rnUCldI(c c0, long v, d d0) {
        Ref.ObjectRef ref$ObjectRef2;
        y y0;
        Object object2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.1 dragGestureDetectorKt$awaitLongPressOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.1) {
            dragGestureDetectorKt$awaitLongPressOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitLongPressOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitLongPressOrCancellation$10 = new ContinuationImpl(d0) {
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
                        return DragGestureDetectorKt.awaitLongPressOrCancellation-rnUCldI(null, 0L, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitLongPressOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitLongPressOrCancellation$10 = new ContinuationImpl(d0) {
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
                    return DragGestureDetectorKt.awaitLongPressOrCancellation-rnUCldI(null, 0L, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitLongPressOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitLongPressOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                if(DragGestureDetectorKt.a(suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.getCurrentEvent(), v)) {
                    return null;
                }
                List list0 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.getCurrentEvent().getChanges();
                int v2 = list0.size();
                for(int v3 = 0; true; ++v3) {
                    object2 = null;
                    if(v3 >= v2) {
                        break;
                    }
                    Object object3 = list0.get(v3);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), v)) {
                        object2 = object3;
                        break;
                    }
                }
                y0 = (y)object2;
                if(y0 == null) {
                    return null;
                }
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                ref$ObjectRef1.element = y0;
                long v4 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.getViewConfiguration().getLongPressTimeoutMillis();
                try {
                    androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.2 dragGestureDetectorKt$awaitLongPressOrCancellation$20 = new p(ref$ObjectRef1, ref$ObjectRef0, null) {
                        final Ref.ObjectRef $currentDown;
                        final Ref.ObjectRef $longPress;
                        int I$0;
                        private Object L$0;
                        Object L$1;
                        int label;

                        {
                            this.$currentDown = ref$ObjectRef0;
                            this.$longPress = ref$ObjectRef1;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.2(this.$currentDown, this.$longPress, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(c c0, d d0) {
                            return ((androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitLongPressOrCancellation.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((c)object0), ((d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object6;
                            Object object4;
                            c c3;
                            Object object3;
                            m m0;
                            Object object2;
                            c c1;
                            int v;
                            c c0;
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    c0 = (c)this.L$0;
                                    v = 0;
                                    goto label_63;
                                }
                                case 1: {
                                    v = this.I$0;
                                    c1 = (c)this.L$0;
                                    r.throwOnFailure(object0);
                                    object2 = object0;
                                    goto label_72;
                                }
                                case 2: {
                                    v = this.I$0;
                                    m0 = (m)this.L$1;
                                    c c2 = (c)this.L$0;
                                    r.throwOnFailure(object0);
                                    object3 = object0;
                                    c3 = c2;
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            while(true) {
                                List list0 = ((m)object3).getChanges();
                                int v1 = list0.size();
                                for(int v2 = 0; v2 < v1; ++v2) {
                                    if(((y)list0.get(v2)).isConsumed()) {
                                        v = 1;
                                        break;
                                    }
                                }
                                if(DragGestureDetectorKt.a(m0, ((y)this.$currentDown.element).getId-J3iCeTQ())) {
                                    List list1 = m0.getChanges();
                                    int v3 = list1.size();
                                    int v4 = 0;
                                    while(true) {
                                        object4 = null;
                                        if(v4 < v3) {
                                            Object object5 = list1.get(v4);
                                            if(((y)object5).getPressed()) {
                                                object4 = object5;
                                            }
                                            else {
                                                ++v4;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    if(((y)object4) == null) {
                                        c0 = c3;
                                        v = 1;
                                        goto label_63;
                                    }
                                    else {
                                        this.$currentDown.element = (y)object4;
                                        this.$longPress.element = (y)object4;
                                        goto label_62;
                                    }
                                    goto label_47;
                                }
                                else {
                                label_47:
                                    Ref.ObjectRef ref$ObjectRef0 = this.$longPress;
                                    List list2 = m0.getChanges();
                                    Ref.ObjectRef ref$ObjectRef1 = this.$currentDown;
                                    int v5 = list2.size();
                                    int v6 = 0;
                                    while(true) {
                                        object6 = null;
                                        if(v6 < v5) {
                                            Object object7 = list2.get(v6);
                                            if(x.equals-impl0(((y)object7).getId-J3iCeTQ(), ((y)ref$ObjectRef1.element).getId-J3iCeTQ())) {
                                                object6 = object7;
                                            }
                                            else {
                                                ++v6;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    ref$ObjectRef0.element = object6;
                                }
                            label_62:
                                c0 = c3;
                            label_63:
                                if(v != 0) {
                                    break;
                                }
                                this.L$0 = c0;
                                this.L$1 = null;
                                this.I$0 = 0;
                                this.label = 1;
                                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Main, this);
                                if(object2 == object1) {
                                    return object1;
                                }
                            label_72:
                                List list3 = ((m)object2).getChanges();
                                int v7 = list3.size();
                                int v8 = 0;
                                while(true) {
                                    if(v8 < v7) {
                                        if(n.changedToUpIgnoreConsumed(((y)list3.get(v8)))) {
                                            ++v8;
                                            continue;
                                        }
                                        else {
                                            break;
                                        }
                                    }
                                    v = 1;
                                    break;
                                }
                                List list4 = ((m)object2).getChanges();
                                int v9 = list4.size();
                                int v10 = 0;
                                while(v10 < v9) {
                                    y y0 = (y)list4.get(v10);
                                    if(!y0.isConsumed() && !n.isOutOfBounds-jwHxaWs(y0, ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getSize-YbymL2g(), ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getExtendedTouchPadding-NH-jbRc())) {
                                        ++v10;
                                    }
                                    else {
                                        v = 1;
                                        if(true) {
                                            break;
                                        }
                                    }
                                }
                                this.L$0 = c1;
                                this.L$1 = (m)object2;
                                this.I$0 = v;
                                this.label = 2;
                                c3 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                                object3 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c3).awaitPointerEvent(PointerEventPass.Final, this);
                                if(object3 == object1) {
                                    return object1;
                                }
                                m0 = (m)object2;
                            }
                            return L.INSTANCE;
                        }
                    };
                    dragGestureDetectorKt$awaitLongPressOrCancellation$10.L$0 = y0;
                    dragGestureDetectorKt$awaitLongPressOrCancellation$10.L$1 = ref$ObjectRef0;
                    dragGestureDetectorKt$awaitLongPressOrCancellation$10.label = 1;
                    return suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine0.withTimeout(v4, dragGestureDetectorKt$awaitLongPressOrCancellation$20, dragGestureDetectorKt$awaitLongPressOrCancellation$10) == object1 ? object1 : null;
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                    ref$ObjectRef2 = ref$ObjectRef0;
                    goto label_50;
                }
                return object1;
            }
            case 1: {
                ref$ObjectRef2 = (Ref.ObjectRef)dragGestureDetectorKt$awaitLongPressOrCancellation$10.L$1;
                y0 = (y)dragGestureDetectorKt$awaitLongPressOrCancellation$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return null;
                }
                catch(PointerEventTimeoutCancellationException unused_ex) {
                }
            label_50:
                y y1 = (y)ref$ObjectRef2.element;
                return y1 == null ? y0 : y1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object awaitTouchSlopOrCancellation-jO51t88(c c0, long v, p p0, d d0) {
        Object object5;
        Object object3;
        c c2;
        Ref.LongRef ref$LongRef2;
        X x1;
        y y0;
        float f2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$11;
        Ref.LongRef ref$LongRef1;
        c c1;
        p p1;
        X x0;
        float f;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitTouchSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitTouchSlopOrCancellation.1) {
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitTouchSlopOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.awaitTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.awaitTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v2 = M.Companion.getTouch-T8wyACA();
                if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    f = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration(), v2);
                    Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    x0 = new X(null);
                    p1 = p0;
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    ref$LongRef1 = ref$LongRef0;
                    goto label_49;
                }
                return null;
            }
            case 1: {
                float f1 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.F$0;
                x0 = (X)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$3;
                ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10;
                f2 = f1;
                p1 = p2;
                goto label_62;
            }
            case 2: {
                float f3 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.F$0;
                y0 = (y)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$4;
                x1 = (X)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$3;
                ref$LongRef2 = (Ref.LongRef)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$2;
                c2 = (c)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f = f3;
                p1 = p3;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            if(y0.isConsumed()) {
                return null;
            }
            x0 = x1;
            while(true) {
                ref$LongRef1 = ref$LongRef2;
                c1 = c2;
            label_49:
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$0 = p1;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$1 = c1;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$2 = ref$LongRef1;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$3 = x0;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.L$4 = null;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.F$0 = f;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10.label = 1;
                Object object2 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitTouchSlopOrCancellation$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$10;
                f2 = f;
                object0 = object2;
            label_62:
                c2 = c1;
                ref$LongRef2 = ref$LongRef1;
                List list0 = ((m)object0).getChanges();
                int v3 = list0.size();
                int v4 = 0;
                while(true) {
                    object3 = null;
                    if(v4 < v3) {
                        Object object4 = list0.get(v4);
                        if(x.equals-impl0(((y)object4).getId-J3iCeTQ(), ref$LongRef2.element)) {
                            object3 = object4;
                        }
                        else {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object3) == null || ((y)object3).isConsumed()) {
                    break alab1;
                }
                if(n.changedToUpIgnoreConsumed(((y)object3))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        break alab1;
                    }
                    ref$LongRef2.element = ((y)object5).getId-J3iCeTQ();
                }
                else {
                    i i0 = x0.addPointerInputChange-GcwITfU(((y)object3), f2);
                    if(i0 == null) {
                        goto label_102;
                    }
                    else {
                        p1.invoke(((y)object3), i0);
                        if(((y)object3).isConsumed()) {
                            return (y)object3;
                        }
                        x0.reset();
                    }
                }
                f = f2;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$11;
                continue;
            label_102:
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.L$0 = p1;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.L$1 = c2;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.L$2 = ref$LongRef2;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.L$3 = x0;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.L$4 = (y)object3;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.F$0 = f2;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$11.label = 2;
                c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2;
                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitTouchSlopOrCancellation$11) == object1) {
                    return object1;
                }
                f = f2;
                dragGestureDetectorKt$awaitTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitTouchSlopOrCancellation$11;
                x1 = x0;
                y0 = (y)object3;
                break;
            }
        }
        return null;
    }

    public static final Object awaitVerticalDragOrCancellation-rnUCldI(c c0, long v, d d0) {
        Object object4;
        Object object2;
        Ref.LongRef ref$LongRef1;
        c c1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalDragOrCancellation.1 dragGestureDetectorKt$awaitVerticalDragOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalDragOrCancellation.1) {
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalDragOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                        return DragGestureDetectorKt.awaitVerticalDragOrCancellation-rnUCldI(null, 0L, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$10 = new ContinuationImpl(d0) {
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
                    return DragGestureDetectorKt.awaitVerticalDragOrCancellation-rnUCldI(null, 0L, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    return null;
                }
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = v;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                ref$LongRef1 = ref$LongRef0;
                goto label_60;
            }
            case 1: {
                ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.L$1;
                c1 = (c)dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            List list0 = ((m)object0).getChanges();
            int v2 = list0.size();
            int v3 = 0;
            int v4 = 0;
            while(true) {
                object2 = null;
                if(v4 < v2) {
                    Object object3 = list0.get(v4);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), ref$LongRef1.element)) {
                        object2 = object3;
                    }
                    else {
                        ++v4;
                        continue;
                    }
                }
                break;
            }
            y y0 = (y)object2;
            if(y0 == null) {
                y0 = null;
            }
            else if(n.changedToUpIgnoreConsumed(y0)) {
                List list1 = ((m)object0).getChanges();
                int v5 = list1.size();
                while(true) {
                    object4 = null;
                    if(v3 < v5) {
                        Object object5 = list1.get(v3);
                        if(((y)object5).getPressed()) {
                            object4 = object5;
                        }
                        else {
                            ++v3;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object4) != null) {
                    ref$LongRef1.element = ((y)object4).getId-J3iCeTQ();
                    goto label_60;
                }
            }
            else if(i.getY-impl(n.positionChangeIgnoreConsumed(y0)) == 0.0f) {
                goto label_60;
            }
            return y0 != null && !y0.isConsumed() ? y0 : null;
        label_60:
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.L$0 = c1;
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.L$1 = ref$LongRef1;
            dragGestureDetectorKt$awaitVerticalDragOrCancellation$10.label = 1;
            object0 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitVerticalDragOrCancellation$10, 1, null);
        }
        while(object0 != object1);
        return object1;
    }

    public static final Object awaitVerticalPointerSlopOrCancellation-gDDlDlE(c c0, long v, int v1, p p0, d d0) {
        Object object5;
        Object object3;
        X x1;
        y y0;
        float f3;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation.1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11;
        c c1;
        p p1;
        float f1;
        X x0;
        Ref.LongRef ref$LongRef0;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation.1 dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation.1) {
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation.1)d0;
            int v2 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.label;
            if((v2 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation-gDDlDlE(null, 0L, 0, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Orientation orientation0 = Orientation.Vertical;
                if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v)) {
                    float f = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getViewConfiguration(), v1);
                    ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    x0 = new X(orientation0);
                    f1 = f;
                    p1 = p0;
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    goto label_50;
                }
                return null;
            }
            case 1: {
                float f2 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.F$0;
                x0 = (X)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10;
                f3 = f2;
                p1 = p2;
                ref$LongRef0 = ref$LongRef1;
                goto label_63;
            }
            case 2: {
                float f4 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.F$0;
                y0 = (y)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$4;
                x1 = (X)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef2 = (Ref.LongRef)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$2;
                c c2 = (c)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f1 = f4;
                p1 = p3;
                ref$LongRef0 = ref$LongRef2;
                c1 = c2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            if(y0.isConsumed()) {
                return null;
            }
            x0 = x1;
            while(true) {
            label_50:
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$0 = p1;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$1 = c1;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$3 = x0;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.L$4 = null;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.F$0 = f1;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10.label = 1;
                Object object2 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10;
                f3 = f1;
                object0 = object2;
            label_63:
                List list0 = ((m)object0).getChanges();
                int v3 = list0.size();
                int v4 = 0;
                while(true) {
                    object3 = null;
                    if(v4 < v3) {
                        Object object4 = list0.get(v4);
                        if(x.equals-impl0(((y)object4).getId-J3iCeTQ(), ref$LongRef0.element)) {
                            object3 = object4;
                        }
                        else {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object3) == null || ((y)object3).isConsumed()) {
                    break alab1;
                }
                if(n.changedToUpIgnoreConsumed(((y)object3))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        break alab1;
                    }
                    ref$LongRef0.element = ((y)object5).getId-J3iCeTQ();
                }
                else {
                    i i0 = x0.addPointerInputChange-GcwITfU(((y)object3), f3);
                    if(i0 == null) {
                        goto label_101;
                    }
                    else {
                        p1.invoke(((y)object3), O7.a.boxFloat(i.getY-impl(i0.unbox-impl())));
                        if(((y)object3).isConsumed()) {
                            return (y)object3;
                        }
                        x0.reset();
                    }
                }
                f1 = f3;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11;
                continue;
            label_101:
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.L$0 = p1;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.L$1 = c1;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.L$3 = x0;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.L$4 = (y)object3;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.F$0 = f3;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11.label = 2;
                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11) == object1) {
                    return object1;
                }
                f1 = f3;
                dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$10 = dragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$11;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                x1 = x0;
                y0 = (y)object3;
                break;
            }
        }
        return null;
    }

    public static final Object awaitVerticalTouchSlopOrCancellation-jO51t88(c c0, long v, p p0, d d0) {
        Object object5;
        Object object3;
        X x1;
        y y0;
        float f2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11;
        p p1;
        X x0;
        Ref.LongRef ref$LongRef0;
        float f;
        c c1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation.1 dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation.1) {
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation.1)d0;
            int v1 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.awaitVerticalTouchSlopOrCancellation-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v2 = M.Companion.getTouch-T8wyACA();
                Orientation orientation0 = Orientation.Vertical;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getCurrentEvent(), v)) {
                    f = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration(), v2);
                    ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = v;
                    x0 = new X(orientation0);
                    p1 = p0;
                    goto label_50;
                }
                return null;
            }
            case 1: {
                float f1 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.F$0;
                x0 = (X)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$2;
                c1 = (c)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$1;
                p p2 = (p)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10;
                f2 = f1;
                p1 = p2;
                ref$LongRef0 = ref$LongRef1;
                goto label_63;
            }
            case 2: {
                float f3 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.F$0;
                y0 = (y)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$4;
                x1 = (X)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$3;
                Ref.LongRef ref$LongRef2 = (Ref.LongRef)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$2;
                c c2 = (c)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$1;
                p p3 = (p)dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$0;
                r.throwOnFailure(object0);
                f = f3;
                p1 = p3;
                ref$LongRef0 = ref$LongRef2;
                c1 = c2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            if(y0.isConsumed()) {
                return null;
            }
            x0 = x1;
            while(true) {
            label_50:
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$0 = p1;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$1 = c1;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$3 = x0;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.L$4 = null;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.F$0 = f;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10.label = 1;
                Object object2 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10, 1, null);
                if(object2 == object1) {
                    return object1;
                }
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10;
                f2 = f;
                object0 = object2;
            label_63:
                List list0 = ((m)object0).getChanges();
                int v3 = list0.size();
                int v4 = 0;
                while(true) {
                    object3 = null;
                    if(v4 < v3) {
                        Object object4 = list0.get(v4);
                        if(x.equals-impl0(((y)object4).getId-J3iCeTQ(), ref$LongRef0.element)) {
                            object3 = object4;
                        }
                        else {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
                if(((y)object3) == null || ((y)object3).isConsumed()) {
                    break alab1;
                }
                if(n.changedToUpIgnoreConsumed(((y)object3))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        break alab1;
                    }
                    ref$LongRef0.element = ((y)object5).getId-J3iCeTQ();
                }
                else {
                    i i0 = x0.addPointerInputChange-GcwITfU(((y)object3), f2);
                    if(i0 == null) {
                        goto label_101;
                    }
                    else {
                        p1.invoke(((y)object3), O7.a.boxFloat(i.getY-impl(i0.unbox-impl())));
                        if(((y)object3).isConsumed()) {
                            return (y)object3;
                        }
                        x0.reset();
                    }
                }
                f = f2;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11;
                continue;
            label_101:
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.L$0 = p1;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.L$1 = c1;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.L$2 = ref$LongRef0;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.L$3 = x0;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.L$4 = (y)object3;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.F$0 = f2;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11.label = 2;
                if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).awaitPointerEvent(PointerEventPass.Final, dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11) == object1) {
                    return object1;
                }
                f = f2;
                dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$10 = dragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$11;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1;
                x1 = x0;
                y0 = (y)object3;
                break;
            }
        }
        return null;
    }

    public static final Object detectDragGestures(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0) {
        Object object0 = DragGestureDetectorKt.detectDragGestures(h0, new q(l0) {
            final l $onDragStart;

            {
                this.$onDragStart = l0;
                super(3);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke-0AR0LA0(((y)object0), ((y)object1), ((i)object2).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-0AR0LA0(y y0, y y1, long v) {
                i i0 = i.box-impl(y1.getPosition-F1C5BW0());
                this.$onDragStart.invoke(i0);
            }
        }, new l(a0) {
            final U7.a $onDragEnd;

            {
                this.$onDragEnd = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((y)object0));
                return L.INSTANCE;
            }

            public final void invoke(y y0) {
                this.$onDragEnd.invoke();
            }
        }, a1, androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7.INSTANCE, null, p0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.7() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final Object detectDragGestures(H h0, q q0, l l0, U7.a a0, U7.a a1, Orientation orientation0, p p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(a1, new Ref.LongRef(), orientation0, q0, p0, a0, l0, null) {
            final p $onDrag;
            final U7.a $onDragCancel;
            final l $onDragEnd;
            final q $onDragStart;
            final Orientation $orientationLock;
            final Ref.LongRef $overSlop;
            final U7.a $shouldAwaitTouchSlop;
            float F$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            boolean Z$0;
            int label;

            {
                this.$shouldAwaitTouchSlop = a0;
                this.$overSlop = ref$LongRef0;
                this.$orientationLock = orientation0;
                this.$onDragStart = q0;
                this.$onDrag = p0;
                this.$onDragCancel = a1;
                this.$onDragEnd = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.9(this.$shouldAwaitTouchSlop, this.$overSlop, this.$orientationLock, this.$onDragStart, this.$onDrag, this.$onDragCancel, this.$onDragEnd, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.9)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object13;
                float f4;
                Object object11;
                y y5;
                Object object9;
                Object object7;
                Ref.LongRef ref$LongRef8;
                Object object6;
                Object object2;
                c c1;
                p p0;
                Orientation orientation0;
                c c0;
                Ref.LongRef ref$LongRef0;
                X x1;
                Ref.LongRef ref$LongRef4;
                c c4;
                Ref.LongRef ref$LongRef3;
                y y2;
                float f1;
                c c3;
                y y0;
                Object object3;
                float f3;
                c c6;
                Ref.LongRef ref$LongRef7;
                Object object4;
                boolean z1;
                y y4;
                Object object5;
                c c7;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c7 = (c)this.L$0;
                        this.L$0 = c7;
                        this.label = 1;
                        object5 = TapGestureDetectorKt.awaitFirstDown(c7, false, PointerEventPass.Initial, this);
                        if(object5 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        c7 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        object5 = object0;
                        break;
                    }
                    case 2: {
                        boolean z = this.Z$0;
                        y4 = (y)this.L$1;
                        c6 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        z1 = z;
                        object4 = object0;
                        goto label_74;
                    }
                    case 3: {
                        float f2 = this.F$0;
                        X x2 = (X)this.L$5;
                        Ref.LongRef ref$LongRef5 = (Ref.LongRef)this.L$4;
                        Ref.LongRef ref$LongRef6 = (Ref.LongRef)this.L$3;
                        c4 = (c)this.L$2;
                        y y3 = (y)this.L$1;
                        c c5 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        ref$LongRef7 = ref$LongRef5;
                        c6 = c5;
                        ref$LongRef3 = ref$LongRef6;
                        x1 = x2;
                        f3 = f2;
                        y2 = y3;
                        object3 = object0;
                        goto label_102;
                    }
                    case 4: {
                        float f = this.F$0;
                        y0 = (y)this.L$6;
                        X x0 = (X)this.L$5;
                        Ref.LongRef ref$LongRef1 = (Ref.LongRef)this.L$4;
                        Ref.LongRef ref$LongRef2 = (Ref.LongRef)this.L$3;
                        c c2 = (c)this.L$2;
                        y y1 = (y)this.L$1;
                        c3 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        f1 = f;
                        y2 = y1;
                        ref$LongRef3 = ref$LongRef2;
                        c4 = c2;
                        ref$LongRef4 = ref$LongRef1;
                        x1 = x0;
                        goto label_161;
                    }
                    case 5: {
                        ref$LongRef0 = (Ref.LongRef)this.L$4;
                        c0 = (c)this.L$3;
                        orientation0 = (Orientation)this.L$2;
                        p0 = (p)this.L$1;
                        c1 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        object2 = object0;
                        goto label_200;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                boolean z2 = ((Boolean)this.$shouldAwaitTouchSlop.invoke()).booleanValue();
                if(!z2) {
                    ((y)object5).consume();
                }
                this.L$0 = c7;
                this.L$1 = (y)object5;
                this.Z$0 = z2;
                this.label = 2;
                z1 = z2;
                object4 = TapGestureDetectorKt.awaitFirstDown$default(c7, false, null, this, 2, null);
                if(object4 == object1) {
                    return object1;
                }
                c6 = c7;
                y4 = (y)object5;
            label_74:
                y2 = (y)object4;
                this.$overSlop.element = i.Companion.getZero-F1C5BW0();
                if(z1) {
                    while(true) {
                        long v = y2.getId-J3iCeTQ();
                        int v1 = y2.getType-T8wyACA();
                        Orientation orientation1 = this.$orientationLock;
                        ref$LongRef3 = this.$overSlop;
                        c6 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c6;
                        if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c6).getCurrentEvent(), v)) {
                            f3 = DragGestureDetectorKt.pointerSlop-E8SPZFQ(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c6).getViewConfiguration(), v1);
                            ref$LongRef7 = new Ref.LongRef();
                            ref$LongRef7.element = v;
                            x1 = new X(orientation1);
                            c4 = c6;
                            while(true) {
                                this.L$0 = c6;
                                this.L$1 = y2;
                                this.L$2 = c4;
                                this.L$3 = ref$LongRef3;
                                this.L$4 = ref$LongRef7;
                                this.L$5 = x1;
                                this.L$6 = null;
                                this.F$0 = f3;
                                this.label = 3;
                                object3 = c.awaitPointerEvent$default(c4, null, this, 1, null);
                                if(object3 == object1) {
                                    return object1;
                                }
                            label_102:
                                List list0 = ((m)object3).getChanges();
                                int v2 = list0.size();
                                int v3 = 0;
                                while(true) {
                                    if(v3 < v2) {
                                        object6 = list0.get(v3);
                                        ref$LongRef8 = ref$LongRef3;
                                        if(x.equals-impl0(((y)object6).getId-J3iCeTQ(), ref$LongRef7.element)) {
                                            break;
                                        }
                                        else {
                                            ++v3;
                                            ref$LongRef3 = ref$LongRef8;
                                            continue;
                                        }
                                    }
                                    ref$LongRef8 = ref$LongRef3;
                                    object6 = null;
                                    break;
                                }
                                if(((y)object6) != null) {
                                    if(((y)object6).isConsumed()) {
                                        break;
                                    }
                                    else if(n.changedToUpIgnoreConsumed(((y)object6))) {
                                        List list1 = ((m)object3).getChanges();
                                        int v4 = list1.size();
                                        int v5 = 0;
                                        while(true) {
                                            object7 = null;
                                            if(v5 < v4) {
                                                Object object8 = list1.get(v5);
                                                if(((y)object8).getPressed()) {
                                                    object7 = object8;
                                                }
                                                else {
                                                    ++v5;
                                                    continue;
                                                }
                                            }
                                            break;
                                        }
                                        if(((y)object7) != null) {
                                            ref$LongRef7.element = ((y)object7).getId-J3iCeTQ();
                                            ref$LongRef3 = ref$LongRef8;
                                            continue;
                                        }
                                    }
                                    else {
                                        i i0 = x1.addPointerInputChange-GcwITfU(((y)object6), f3);
                                        if(i0 == null) {
                                        label_144:
                                            ref$LongRef3 = ref$LongRef8;
                                            this.L$0 = c6;
                                            this.L$1 = y2;
                                            this.L$2 = c4;
                                            this.L$3 = ref$LongRef3;
                                            this.L$4 = ref$LongRef7;
                                            this.L$5 = x1;
                                            this.L$6 = (y)object6;
                                            this.F$0 = f3;
                                            this.label = 4;
                                            c4 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c4;
                                            if(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c4).awaitPointerEvent(PointerEventPass.Final, this) == object1) {
                                                return object1;
                                            }
                                            ref$LongRef4 = ref$LongRef7;
                                            c3 = c6;
                                            f1 = f3;
                                            y0 = (y)object6;
                                        label_161:
                                            if(y0.isConsumed()) {
                                                c6 = c3;
                                                y4 = null;
                                                goto label_172;
                                            }
                                            else {
                                                f3 = f1;
                                                c6 = c3;
                                                ref$LongRef7 = ref$LongRef4;
                                                continue;
                                            }
                                        }
                                        else {
                                            ((y)object6).consume();
                                            ref$LongRef3 = ref$LongRef8;
                                            ref$LongRef3.element = i0.unbox-impl();
                                            if(((y)object6).isConsumed()) {
                                                y4 = (y)object6;
                                                goto label_172;
                                            }
                                            else {
                                                x1.reset();
                                                continue;
                                            }
                                            goto label_144;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                        y4 = null;
                    label_172:
                        if(y4 == null || y4.isConsumed()) {
                            break;
                        }
                    }
                }
                if(y4 != null) {
                    i i1 = i.box-impl(this.$overSlop.element);
                    this.$onDragStart.invoke(y2, y4, i1);
                    i i2 = i.box-impl(this.$overSlop.element);
                    this.$onDrag.invoke(y4, i2);
                    long v6 = y4.getId-J3iCeTQ();
                    p0 = this.$onDrag;
                    Orientation orientation2 = this.$orientationLock;
                    c c8 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c6;
                    if(!DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c8).getCurrentEvent(), v6)) {
                        while(true) {
                            Ref.LongRef ref$LongRef9 = new Ref.LongRef();
                            ref$LongRef9.element = v6;
                            c0 = c8;
                            ref$LongRef0 = ref$LongRef9;
                            orientation0 = orientation2;
                            c1 = c0;
                            while(true) {
                                this.L$0 = c1;
                                this.L$1 = p0;
                                this.L$2 = orientation0;
                                this.L$3 = c0;
                                this.L$4 = ref$LongRef0;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 5;
                                object2 = c.awaitPointerEvent$default(c0, null, this, 1, null);
                                if(object2 == object1) {
                                    return object1;
                                }
                            label_200:
                                List list2 = ((m)object2).getChanges();
                                int v7 = list2.size();
                                int v8 = 0;
                                while(true) {
                                    object9 = null;
                                    if(v8 < v7) {
                                        Object object10 = list2.get(v8);
                                        if(x.equals-impl0(((y)object10).getId-J3iCeTQ(), ref$LongRef0.element)) {
                                            object9 = object10;
                                        }
                                        else {
                                            ++v8;
                                            continue;
                                        }
                                    }
                                    break;
                                }
                                y5 = (y)object9;
                                if(y5 == null) {
                                    y5 = null;
                                    break;
                                }
                                else if(n.changedToUpIgnoreConsumed(y5)) {
                                    List list3 = ((m)object2).getChanges();
                                    int v9 = list3.size();
                                    int v10 = 0;
                                    while(true) {
                                        object11 = null;
                                        if(v10 < v9) {
                                            Object object12 = list3.get(v10);
                                            if(((y)object12).getPressed()) {
                                                object11 = object12;
                                            }
                                            else {
                                                ++v10;
                                                continue;
                                            }
                                        }
                                        break;
                                    }
                                    if(((y)object11) == null) {
                                        break;
                                    }
                                    else {
                                        ref$LongRef0.element = ((y)object11).getId-J3iCeTQ();
                                        continue;
                                    }
                                    goto label_232;
                                }
                                else {
                                label_232:
                                    long v11 = n.positionChangeIgnoreConsumed(y5);
                                    if(orientation0 == null) {
                                        f4 = i.getDistance-impl(v11);
                                    }
                                    else {
                                        f4 = orientation0 == Orientation.Vertical ? i.getY-impl(v11) : i.getX-impl(v11);
                                    }
                                    if(f4 == 0.0f) {
                                        continue;
                                    }
                                    break;
                                }
                                goto label_251;
                            }
                            if(y5 == null || y5.isConsumed()) {
                                break;
                            }
                            else if(n.changedToUpIgnoreConsumed(y5)) {
                                object13 = y5;
                            }
                            else {
                                p0.invoke(y5, i.box-impl(n.positionChange(y5)));
                                y5.consume();
                                v6 = y5.getId-J3iCeTQ();
                                orientation2 = orientation0;
                                c8 = c1;
                                continue;
                            }
                            goto label_251;
                        }
                    }
                    object13 = null;
                label_251:
                    if(object13 == null) {
                        this.$onDragCancel.invoke();
                        return L.INSTANCE;
                    }
                    this.$onDragEnd.invoke(object13);
                    return L.INSTANCE;
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectDragGestures$default(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2.INSTANCE;
        }
        if((v & 2) != 0) {
            a0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3.INSTANCE;
        }
        if((v & 4) != 0) {
            a1 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4.INSTANCE;
        }
        return DragGestureDetectorKt.detectDragGestures(h0, l0, a0, a1, p0, d0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final Object detectDragGesturesAfterLongPress(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(l0, a0, a1, p0, null) {
            final p $onDrag;
            final U7.a $onDragCancel;
            final U7.a $onDragEnd;
            final l $onDragStart;
            private Object L$0;
            int label;

            {
                this.$onDragStart = l0;
                this.$onDragEnd = a0;
                this.$onDragCancel = a1;
                this.$onDrag = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.5(this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$onDrag, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.5)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                c c1;
                c c0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c0 = (c)this.L$0;
                        try {
                            this.L$0 = c0;
                            this.label = 1;
                            object0 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_12;
                        }
                        catch(CancellationException cancellationException0) {
                            break;
                        }
                    }
                    case 1: {
                        c0 = (c)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        label_12:
                            this.L$0 = c0;
                            this.label = 2;
                            object0 = DragGestureDetectorKt.awaitLongPressOrCancellation-rnUCldI(c0, ((y)object0).getId-J3iCeTQ(), this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_19;
                        }
                        catch(CancellationException cancellationException0) {
                            break;
                        }
                    }
                    case 2: {
                        c0 = (c)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        label_19:
                            if(((y)object0) != null) {
                                i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
                                this.$onDragStart.invoke(i0);
                                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.5.1 dragGestureDetectorKt$detectDragGesturesAfterLongPress$5$10 = new l() {
                                    final p $onDrag;

                                    {
                                        this.$onDrag = p0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((y)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(y y0) {
                                        i i0 = i.box-impl(n.positionChange(y0));
                                        this.$onDrag.invoke(y0, i0);
                                        y0.consume();
                                    }
                                };
                                this.L$0 = c0;
                                this.label = 3;
                                object0 = DragGestureDetectorKt.drag-jO51t88(c0, ((y)object0).getId-J3iCeTQ(), dragGestureDetectorKt$detectDragGesturesAfterLongPress$5$10, this);
                                if(object0 == object1) {
                                    return object1;
                                }
                                c1 = c0;
                                goto label_32;
                            }
                            return L.INSTANCE;
                        }
                        catch(CancellationException cancellationException0) {
                            break;
                        }
                    }
                    case 3: {
                        c1 = (c)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                        label_32:
                            if(((Boolean)object0).booleanValue()) {
                                List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getCurrentEvent().getChanges();
                                int v = list0.size();
                                for(int v1 = 0; v1 < v; ++v1) {
                                    y y0 = (y)list0.get(v1);
                                    if(n.changedToUp(y0)) {
                                        y0.consume();
                                    }
                                }
                                this.$onDragEnd.invoke();
                                return L.INSTANCE;
                            }
                            this.$onDragCancel.invoke();
                            return L.INSTANCE;
                        }
                        catch(CancellationException cancellationException0) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$onDragCancel.invoke();
                throw cancellationException0;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectDragGesturesAfterLongPress$default(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2.INSTANCE;
        }
        if((v & 2) != 0) {
            a0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3.INSTANCE;
        }
        if((v & 4) != 0) {
            a1 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4.INSTANCE;
        }
        return DragGestureDetectorKt.detectDragGesturesAfterLongPress(h0, l0, a0, a1, p0, d0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGesturesAfterLongPress.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final Object detectHorizontalDragGestures(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(l0, p0, a0, a1, null) {
            final U7.a $onDragCancel;
            final U7.a $onDragEnd;
            final l $onDragStart;
            final p $onHorizontalDrag;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$onDragStart = l0;
                this.$onHorizontalDrag = p0;
                this.$onDragEnd = a0;
                this.$onDragCancel = a1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.5(this.$onDragStart, this.$onHorizontalDrag, this.$onDragEnd, this.$onDragCancel, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.5)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Ref.FloatRef ref$FloatRef1;
                c c2;
                c c1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c c0 = (c)this.L$0;
                        this.L$0 = c0;
                        this.label = 1;
                        Object object2 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                        if(object2 == object1) {
                            return object1;
                        }
                        c1 = c0;
                        object0 = object2;
                        goto label_15;
                    }
                    case 1: {
                        c1 = (c)this.L$0;
                        r.throwOnFailure(object0);
                    label_15:
                        Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                        androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.5.drag.1 dragGestureDetectorKt$detectHorizontalDragGestures$5$drag$10 = new p() {
                            final Ref.FloatRef $overSlop;

                            {
                                this.$overSlop = ref$FloatRef0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((y)object0), ((Number)object1).floatValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(y y0, float f) {
                                y0.consume();
                                this.$overSlop.element = f;
                            }
                        };
                        this.L$0 = c1;
                        this.L$1 = ref$FloatRef0;
                        this.label = 2;
                        object0 = DragGestureDetectorKt.awaitHorizontalPointerSlopOrCancellation-gDDlDlE(c1, ((y)object0).getId-J3iCeTQ(), ((y)object0).getType-T8wyACA(), dragGestureDetectorKt$detectHorizontalDragGestures$5$drag$10, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        c2 = c1;
                        ref$FloatRef1 = ref$FloatRef0;
                        goto label_29;
                    }
                    case 2: {
                        ref$FloatRef1 = (Ref.FloatRef)this.L$1;
                        c2 = (c)this.L$0;
                        r.throwOnFailure(object0);
                    label_29:
                        if(((y)object0) != null) {
                            i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
                            this.$onDragStart.invoke(i0);
                            this.$onHorizontalDrag.invoke(((y)object0), O7.a.boxFloat(ref$FloatRef1.element));
                            androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.5.1 dragGestureDetectorKt$detectHorizontalDragGestures$5$10 = new l() {
                                final p $onHorizontalDrag;

                                {
                                    this.$onHorizontalDrag = p0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((y)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(y y0) {
                                    Float float0 = i.getX-impl(n.positionChange(y0));
                                    this.$onHorizontalDrag.invoke(y0, float0);
                                    y0.consume();
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            object0 = DragGestureDetectorKt.horizontalDrag-jO51t88(c2, ((y)object0).getId-J3iCeTQ(), dragGestureDetectorKt$detectHorizontalDragGestures$5$10, this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_41;
                        }
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                    label_41:
                        if(((Boolean)object0).booleanValue()) {
                            this.$onDragEnd.invoke();
                            return L.INSTANCE;
                        }
                        this.$onDragCancel.invoke();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectHorizontalDragGestures$default(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2.INSTANCE;
        }
        if((v & 2) != 0) {
            a0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3.INSTANCE;
        }
        if((v & 4) != 0) {
            a1 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4.INSTANCE;
        }
        return DragGestureDetectorKt.detectHorizontalDragGestures(h0, l0, a0, a1, p0, d0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectHorizontalDragGestures.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final Object detectVerticalDragGestures(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(l0, p0, a0, a1, null) {
            final U7.a $onDragCancel;
            final U7.a $onDragEnd;
            final l $onDragStart;
            final p $onVerticalDrag;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$onDragStart = l0;
                this.$onVerticalDrag = p0;
                this.$onDragEnd = a0;
                this.$onDragCancel = a1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.5(this.$onDragStart, this.$onVerticalDrag, this.$onDragEnd, this.$onDragCancel, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.5)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Ref.FloatRef ref$FloatRef1;
                c c2;
                c c1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c c0 = (c)this.L$0;
                        this.L$0 = c0;
                        this.label = 1;
                        Object object2 = TapGestureDetectorKt.awaitFirstDown$default(c0, false, null, this, 2, null);
                        if(object2 == object1) {
                            return object1;
                        }
                        c1 = c0;
                        object0 = object2;
                        goto label_15;
                    }
                    case 1: {
                        c1 = (c)this.L$0;
                        r.throwOnFailure(object0);
                    label_15:
                        Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                        androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.5.drag.1 dragGestureDetectorKt$detectVerticalDragGestures$5$drag$10 = new p() {
                            final Ref.FloatRef $overSlop;

                            {
                                this.$overSlop = ref$FloatRef0;
                                super(2);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                this.invoke(((y)object0), ((Number)object1).floatValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(y y0, float f) {
                                y0.consume();
                                this.$overSlop.element = f;
                            }
                        };
                        this.L$0 = c1;
                        this.L$1 = ref$FloatRef0;
                        this.label = 2;
                        object0 = DragGestureDetectorKt.awaitVerticalPointerSlopOrCancellation-gDDlDlE(c1, ((y)object0).getId-J3iCeTQ(), ((y)object0).getType-T8wyACA(), dragGestureDetectorKt$detectVerticalDragGestures$5$drag$10, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        c2 = c1;
                        ref$FloatRef1 = ref$FloatRef0;
                        goto label_29;
                    }
                    case 2: {
                        ref$FloatRef1 = (Ref.FloatRef)this.L$1;
                        c2 = (c)this.L$0;
                        r.throwOnFailure(object0);
                    label_29:
                        if(((y)object0) != null) {
                            i i0 = i.box-impl(((y)object0).getPosition-F1C5BW0());
                            this.$onDragStart.invoke(i0);
                            this.$onVerticalDrag.invoke(((y)object0), O7.a.boxFloat(ref$FloatRef1.element));
                            androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.5.1 dragGestureDetectorKt$detectVerticalDragGestures$5$10 = new l() {
                                final p $onVerticalDrag;

                                {
                                    this.$onVerticalDrag = p0;
                                    super(1);
                                }

                                @Override  // U7.l
                                public Object invoke(Object object0) {
                                    this.invoke(((y)object0));
                                    return L.INSTANCE;
                                }

                                public final void invoke(y y0) {
                                    Float float0 = i.getY-impl(n.positionChange(y0));
                                    this.$onVerticalDrag.invoke(y0, float0);
                                    y0.consume();
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            object0 = DragGestureDetectorKt.verticalDrag-jO51t88(c2, ((y)object0).getId-J3iCeTQ(), dragGestureDetectorKt$detectVerticalDragGestures$5$10, this);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_41;
                        }
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                    label_41:
                        if(((Boolean)object0).booleanValue()) {
                            this.$onDragEnd.invoke();
                            return L.INSTANCE;
                        }
                        this.$onDragCancel.invoke();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object detectVerticalDragGestures$default(H h0, l l0, U7.a a0, U7.a a1, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2.INSTANCE;
        }
        if((v & 2) != 0) {
            a0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3.INSTANCE;
        }
        if((v & 4) != 0) {
            a1 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4.INSTANCE;
        }
        return DragGestureDetectorKt.detectVerticalDragGestures(h0, l0, a0, a1, p0, d0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LO/i;", "it", "Lkotlin/L;", "invoke-k-4lQ0M", "(J)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2 extends Lambda implements l {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.3() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4 extends Lambda implements U7.a {
            public static final androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4 INSTANCE;

            static {
                androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4.INSTANCE = new androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4();
            }

            public androidx.compose.foundation.gestures.DragGestureDetectorKt.detectVerticalDragGestures.4() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public static final Object drag-VnAYq1g(c c0, long v, l l0, Orientation orientation0, l l1, d d0) {
        float f;
        Object object5;
        Object object2;
        Ref.LongRef ref$LongRef1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.2 dragGestureDetectorKt$drag$22;
        l l5;
        c c2;
        Orientation orientation1;
        l l3;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.2 dragGestureDetectorKt$drag$21;
        c c1;
        l l2;
        long v2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.2 dragGestureDetectorKt$drag$20;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.2) {
            dragGestureDetectorKt$drag$20 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.2)d0;
            int v1 = dragGestureDetectorKt$drag$20.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$drag$20 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.drag-VnAYq1g(null, 0L, null, null, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$drag$20.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$drag$20 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.drag-VnAYq1g(null, 0L, null, null, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$drag$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$drag$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                v2 = v;
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v2)) {
                    return null;
                }
                l2 = l1;
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                dragGestureDetectorKt$drag$21 = dragGestureDetectorKt$drag$20;
                l3 = l0;
                orientation1 = orientation0;
                ref$LongRef1 = new Ref.LongRef();
                ref$LongRef1.element = v2;
                c2 = c1;
                goto label_89;
            }
            case 1: {
                Ref.LongRef ref$LongRef0 = (Ref.LongRef)dragGestureDetectorKt$drag$20.L$5;
                c2 = (c)dragGestureDetectorKt$drag$20.L$4;
                l l4 = (l)dragGestureDetectorKt$drag$20.L$3;
                Orientation orientation2 = (Orientation)dragGestureDetectorKt$drag$20.L$2;
                l5 = (l)dragGestureDetectorKt$drag$20.L$1;
                c c3 = (c)dragGestureDetectorKt$drag$20.L$0;
                r.throwOnFailure(object0);
                dragGestureDetectorKt$drag$22 = dragGestureDetectorKt$drag$20;
                orientation1 = orientation2;
                c1 = c3;
                ref$LongRef1 = ref$LongRef0;
                l2 = l4;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            List list0 = ((m)object0).getChanges();
            int v3 = list0.size();
            int v4 = 0;
            while(true) {
                object2 = null;
                if(v4 < v3) {
                    Object object3 = list0.get(v4);
                    if(x.equals-impl0(((y)object3).getId-J3iCeTQ(), ref$LongRef1.element)) {
                        object2 = object3;
                    }
                    else {
                        ++v4;
                        continue;
                    }
                }
                break;
            }
            Object object4 = (y)object2;
            if(object4 == null) {
                object4 = null;
                goto label_73;
            }
            else {
                if(n.changedToUpIgnoreConsumed(((y)object4))) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object5 = null;
                        if(v6 < v5) {
                            Object object6 = list1.get(v6);
                            if(((y)object6).getPressed()) {
                                object5 = object6;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object5) == null) {
                        goto label_73;
                    }
                    else {
                        ref$LongRef1.element = ((y)object5).getId-J3iCeTQ();
                        goto label_87;
                    }
                    goto label_67;
                }
                else {
                label_67:
                    long v7 = n.positionChangeIgnoreConsumed(((y)object4));
                    if(orientation1 == null) {
                        f = i.getDistance-impl(v7);
                    }
                    else {
                        f = orientation1 == Orientation.Vertical ? i.getY-impl(v7) : i.getX-impl(v7);
                    }
                    if(f != 0.0f) {
                    label_73:
                        if(object4 == null) {
                            return null;
                        }
                        if(((Boolean)l2.invoke(object4)).booleanValue()) {
                            return null;
                        }
                        if(n.changedToUpIgnoreConsumed(((y)object4))) {
                            return object4;
                        }
                        l5.invoke(object4);
                        l3 = l5;
                        dragGestureDetectorKt$drag$21 = dragGestureDetectorKt$drag$22;
                        v2 = ((y)object4).getId-J3iCeTQ();
                        ref$LongRef1 = new Ref.LongRef();
                        ref$LongRef1.element = v2;
                        c2 = c1;
                        goto label_89;
                    }
                }
            label_87:
                l3 = l5;
                dragGestureDetectorKt$drag$21 = dragGestureDetectorKt$drag$22;
            }
        label_89:
            dragGestureDetectorKt$drag$21.L$0 = c1;
            dragGestureDetectorKt$drag$21.L$1 = l3;
            dragGestureDetectorKt$drag$21.L$2 = orientation1;
            dragGestureDetectorKt$drag$21.L$3 = l2;
            dragGestureDetectorKt$drag$21.L$4 = c2;
            dragGestureDetectorKt$drag$21.L$5 = ref$LongRef1;
            dragGestureDetectorKt$drag$21.label = 1;
            Object object7 = c.awaitPointerEvent$default(c2, null, dragGestureDetectorKt$drag$21, 1, null);
            if(object7 == object1) {
                return object1;
            }
            l5 = l3;
            object0 = object7;
            dragGestureDetectorKt$drag$22 = dragGestureDetectorKt$drag$21;
        }
    }

    public static final Object drag-jO51t88(c c0, long v, l l0, d d0) {
        androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.1 dragGestureDetectorKt$drag$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.1) {
            dragGestureDetectorKt$drag$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.drag.1)d0;
            int v1 = dragGestureDetectorKt$drag$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$drag$10 = new ContinuationImpl(d0) {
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
                        return DragGestureDetectorKt.drag-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$drag$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$drag$10 = new ContinuationImpl(d0) {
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
                    return DragGestureDetectorKt.drag-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$drag$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$drag$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_26;
            }
            case 1: {
                l l1 = (l)dragGestureDetectorKt$drag$10.L$1;
                c c1 = (c)dragGestureDetectorKt$drag$10.L$0;
                r.throwOnFailure(object0);
                l0 = l1;
                c0 = c1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            if(((y)object0) == null) {
                return O7.a.boxBoolean(false);
            }
            if(n.changedToUpIgnoreConsumed(((y)object0))) {
                return O7.a.boxBoolean(true);
            }
            l0.invoke(((y)object0));
            v = ((y)object0).getId-J3iCeTQ();
        label_26:
            dragGestureDetectorKt$drag$10.L$0 = c0;
            dragGestureDetectorKt$drag$10.L$1 = l0;
            dragGestureDetectorKt$drag$10.label = 1;
            object0 = DragGestureDetectorKt.awaitDragOrCancellation-rnUCldI(c0, v, dragGestureDetectorKt$drag$10);
        }
        while(object0 != object1);
        return object1;
    }

    public static final Object horizontalDrag-jO51t88(c c0, long v, l l0, d d0) {
        Ref.LongRef ref$LongRef3;
        float f;
        Object object3;
        c c3;
        Object object2;
        Ref.LongRef ref$LongRef1;
        l l2;
        c c2;
        Orientation orientation2;
        l l1;
        Orientation orientation1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.horizontalDrag.1 dragGestureDetectorKt$horizontalDrag$11;
        c c1;
        long v2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.horizontalDrag.1 dragGestureDetectorKt$horizontalDrag$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.horizontalDrag.1) {
            dragGestureDetectorKt$horizontalDrag$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.horizontalDrag.1)d0;
            int v1 = dragGestureDetectorKt$horizontalDrag$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$horizontalDrag$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.horizontalDrag-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$horizontalDrag$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$horizontalDrag$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.horizontalDrag-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$horizontalDrag$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$horizontalDrag$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Orientation orientation0 = Orientation.Horizontal;
                v2 = v;
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v2)) {
                    return O7.a.boxBoolean(false);
                }
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                dragGestureDetectorKt$horizontalDrag$11 = dragGestureDetectorKt$horizontalDrag$10;
                orientation1 = orientation0;
                l1 = l0;
                goto label_78;
            }
            case 1: {
                Ref.LongRef ref$LongRef0 = (Ref.LongRef)dragGestureDetectorKt$horizontalDrag$10.L$4;
                c1 = (c)dragGestureDetectorKt$horizontalDrag$10.L$3;
                orientation2 = (Orientation)dragGestureDetectorKt$horizontalDrag$10.L$2;
                c2 = (c)dragGestureDetectorKt$horizontalDrag$10.L$1;
                l2 = (l)dragGestureDetectorKt$horizontalDrag$10.L$0;
                r.throwOnFailure(object0);
                ref$LongRef1 = ref$LongRef0;
                dragGestureDetectorKt$horizontalDrag$11 = dragGestureDetectorKt$horizontalDrag$10;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Ref.LongRef ref$LongRef2 = ref$LongRef1;
            List list0 = ((m)object0).getChanges();
            int v3 = list0.size();
            int v4 = 0;
            while(true) {
                if(v4 < v3) {
                    object2 = list0.get(v4);
                    c3 = c1;
                    if(x.equals-impl0(((y)object2).getId-J3iCeTQ(), ref$LongRef2.element)) {
                        break;
                    }
                    else {
                        ++v4;
                        c1 = c3;
                        continue;
                    }
                }
                c3 = c1;
                object2 = null;
                break;
            }
            y y0 = (y)object2;
            if(y0 == null) {
                y0 = null;
                goto label_70;
            }
            else {
                if(n.changedToUpIgnoreConsumed(y0)) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object3 = null;
                        if(v6 < v5) {
                            Object object4 = list1.get(v6);
                            if(((y)object4).getPressed()) {
                                object3 = object4;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object3) == null) {
                        goto label_70;
                    }
                    else {
                        ref$LongRef2.element = ((y)object3).getId-J3iCeTQ();
                        goto label_84;
                    }
                    goto label_64;
                }
                else {
                label_64:
                    long v7 = n.positionChangeIgnoreConsumed(y0);
                    if(orientation2 == null) {
                        f = i.getDistance-impl(v7);
                    }
                    else {
                        f = orientation2 == Orientation.Vertical ? i.getY-impl(v7) : i.getX-impl(v7);
                    }
                    if(f != 0.0f) {
                    label_70:
                        if(y0 != null && !y0.isConsumed()) {
                            if(n.changedToUpIgnoreConsumed(y0)) {
                                return y0 == null ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                            }
                            l2.invoke(y0);
                            c1 = c2;
                            orientation1 = orientation2;
                            v2 = y0.getId-J3iCeTQ();
                            l1 = l2;
                        label_78:
                            ref$LongRef3 = new Ref.LongRef();
                            ref$LongRef3.element = v2;
                            orientation2 = orientation1;
                            c2 = c1;
                            goto label_87;
                        }
                        return O7.a.boxBoolean(false);
                    }
                }
            label_84:
                c1 = c3;
                l1 = l2;
                ref$LongRef3 = ref$LongRef2;
            }
        label_87:
            dragGestureDetectorKt$horizontalDrag$11.L$0 = l1;
            dragGestureDetectorKt$horizontalDrag$11.L$1 = c2;
            dragGestureDetectorKt$horizontalDrag$11.L$2 = orientation2;
            dragGestureDetectorKt$horizontalDrag$11.L$3 = c1;
            dragGestureDetectorKt$horizontalDrag$11.L$4 = ref$LongRef3;
            dragGestureDetectorKt$horizontalDrag$11.label = 1;
            Object object5 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$horizontalDrag$11, 1, null);
            if(object5 == object1) {
                return object1;
            }
            ref$LongRef1 = ref$LongRef3;
            l2 = l1;
            object0 = object5;
        }
    }

    // 去混淆评级： 低(20)
    public static final float pointerSlop-E8SPZFQ(F1 f10, int v) {
        return M.equals-impl0(v, M.Companion.getMouse-T8wyACA()) ? f10.getTouchSlop() * DragGestureDetectorKt.a : f10.getTouchSlop();
    }

    public static final Object verticalDrag-jO51t88(c c0, long v, l l0, d d0) {
        Ref.LongRef ref$LongRef3;
        float f;
        Object object3;
        c c3;
        Object object2;
        Ref.LongRef ref$LongRef1;
        l l2;
        c c2;
        Orientation orientation2;
        l l1;
        Orientation orientation1;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.verticalDrag.1 dragGestureDetectorKt$verticalDrag$11;
        c c1;
        long v2;
        androidx.compose.foundation.gestures.DragGestureDetectorKt.verticalDrag.1 dragGestureDetectorKt$verticalDrag$10;
        if(d0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt.verticalDrag.1) {
            dragGestureDetectorKt$verticalDrag$10 = (androidx.compose.foundation.gestures.DragGestureDetectorKt.verticalDrag.1)d0;
            int v1 = dragGestureDetectorKt$verticalDrag$10.label;
            if((v1 & 0x80000000) == 0) {
                dragGestureDetectorKt$verticalDrag$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DragGestureDetectorKt.verticalDrag-jO51t88(null, 0L, null, this);
                    }
                };
            }
            else {
                dragGestureDetectorKt$verticalDrag$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            dragGestureDetectorKt$verticalDrag$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DragGestureDetectorKt.verticalDrag-jO51t88(null, 0L, null, this);
                }
            };
        }
        Object object0 = dragGestureDetectorKt$verticalDrag$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dragGestureDetectorKt$verticalDrag$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Orientation orientation0 = Orientation.Vertical;
                v2 = v;
                if(DragGestureDetectorKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent(), v2)) {
                    return O7.a.boxBoolean(false);
                }
                c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                dragGestureDetectorKt$verticalDrag$11 = dragGestureDetectorKt$verticalDrag$10;
                orientation1 = orientation0;
                l1 = l0;
                goto label_78;
            }
            case 1: {
                Ref.LongRef ref$LongRef0 = (Ref.LongRef)dragGestureDetectorKt$verticalDrag$10.L$4;
                c1 = (c)dragGestureDetectorKt$verticalDrag$10.L$3;
                orientation2 = (Orientation)dragGestureDetectorKt$verticalDrag$10.L$2;
                c2 = (c)dragGestureDetectorKt$verticalDrag$10.L$1;
                l2 = (l)dragGestureDetectorKt$verticalDrag$10.L$0;
                r.throwOnFailure(object0);
                ref$LongRef1 = ref$LongRef0;
                dragGestureDetectorKt$verticalDrag$11 = dragGestureDetectorKt$verticalDrag$10;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Ref.LongRef ref$LongRef2 = ref$LongRef1;
            List list0 = ((m)object0).getChanges();
            int v3 = list0.size();
            int v4 = 0;
            while(true) {
                if(v4 < v3) {
                    object2 = list0.get(v4);
                    c3 = c1;
                    if(x.equals-impl0(((y)object2).getId-J3iCeTQ(), ref$LongRef2.element)) {
                        break;
                    }
                    else {
                        ++v4;
                        c1 = c3;
                        continue;
                    }
                }
                c3 = c1;
                object2 = null;
                break;
            }
            y y0 = (y)object2;
            if(y0 == null) {
                y0 = null;
                goto label_70;
            }
            else {
                if(n.changedToUpIgnoreConsumed(y0)) {
                    List list1 = ((m)object0).getChanges();
                    int v5 = list1.size();
                    int v6 = 0;
                    while(true) {
                        object3 = null;
                        if(v6 < v5) {
                            Object object4 = list1.get(v6);
                            if(((y)object4).getPressed()) {
                                object3 = object4;
                            }
                            else {
                                ++v6;
                                continue;
                            }
                        }
                        break;
                    }
                    if(((y)object3) == null) {
                        goto label_70;
                    }
                    else {
                        ref$LongRef2.element = ((y)object3).getId-J3iCeTQ();
                        goto label_84;
                    }
                    goto label_64;
                }
                else {
                label_64:
                    long v7 = n.positionChangeIgnoreConsumed(y0);
                    if(orientation2 == null) {
                        f = i.getDistance-impl(v7);
                    }
                    else {
                        f = orientation2 == Orientation.Vertical ? i.getY-impl(v7) : i.getX-impl(v7);
                    }
                    if(f != 0.0f) {
                    label_70:
                        if(y0 != null && !y0.isConsumed()) {
                            if(n.changedToUpIgnoreConsumed(y0)) {
                                return y0 == null ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                            }
                            l2.invoke(y0);
                            c1 = c2;
                            orientation1 = orientation2;
                            v2 = y0.getId-J3iCeTQ();
                            l1 = l2;
                        label_78:
                            ref$LongRef3 = new Ref.LongRef();
                            ref$LongRef3.element = v2;
                            orientation2 = orientation1;
                            c2 = c1;
                            goto label_87;
                        }
                        return O7.a.boxBoolean(false);
                    }
                }
            label_84:
                c1 = c3;
                l1 = l2;
                ref$LongRef3 = ref$LongRef2;
            }
        label_87:
            dragGestureDetectorKt$verticalDrag$11.L$0 = l1;
            dragGestureDetectorKt$verticalDrag$11.L$1 = c2;
            dragGestureDetectorKt$verticalDrag$11.L$2 = orientation2;
            dragGestureDetectorKt$verticalDrag$11.L$3 = c1;
            dragGestureDetectorKt$verticalDrag$11.L$4 = ref$LongRef3;
            dragGestureDetectorKt$verticalDrag$11.label = 1;
            Object object5 = c.awaitPointerEvent$default(c1, null, dragGestureDetectorKt$verticalDrag$11, 1, null);
            if(object5 == object1) {
                return object1;
            }
            ref$LongRef1 = ref$LongRef3;
            l2 = l1;
            object0 = object5;
        }
    }
}

