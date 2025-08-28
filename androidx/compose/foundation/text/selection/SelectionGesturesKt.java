package androidx.compose.foundation.text.selection;

import O.i;
import U7.l;
import U7.p;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.text.P;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.M;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.Q;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.input.pointer.m;
import androidx.compose.ui.input.pointer.n;
import androidx.compose.ui.input.pointer.q;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.platform.F1;
import androidx.compose.ui.w;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.r;

public abstract class SelectionGesturesKt {
    public static final boolean a(F1 f10, y y0, y y1) {
        return i.getDistance-impl(i.minus-MK-Hz9U(y0.getPosition-F1C5BW0(), y1.getPosition-F1C5BW0())) < DragGestureDetectorKt.pointerSlop-E8SPZFQ(f10, y0.getType-T8wyACA());
    }

    public static final Object access$awaitDown(c c0, d d0) {
        SelectionGesturesKt.awaitDown.1 selectionGesturesKt$awaitDown$10;
        if(d0 instanceof SelectionGesturesKt.awaitDown.1) {
            selectionGesturesKt$awaitDown$10 = (SelectionGesturesKt.awaitDown.1)d0;
            int v = selectionGesturesKt$awaitDown$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$awaitDown$10 = new SelectionGesturesKt.awaitDown.1(d0);
            }
            else {
                selectionGesturesKt$awaitDown$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$awaitDown$10 = new SelectionGesturesKt.awaitDown.1(d0);
        }
        Object object0 = selectionGesturesKt$awaitDown$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(selectionGesturesKt$awaitDown$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_24;
            }
            case 1: {
                c0 = (c)selectionGesturesKt$awaitDown$10.L$0;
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
            while(true) {
                if(v2 >= v1) {
                    break alab1;
                }
                if(n.changedToDownIgnoreConsumed(((y)list0.get(v2)))) {
                    ++v2;
                    continue;
                }
            label_24:
                selectionGesturesKt$awaitDown$10.L$0 = c0;
                selectionGesturesKt$awaitDown$10.label = 1;
                c0 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                object0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(PointerEventPass.Main, selectionGesturesKt$awaitDown$10);
                if(object0 != object1) {
                    break;
                }
                return object1;
            }
        }
        return (m)object0;
    }

    public static final Object access$mouseSelection(c c0, g g0, androidx.compose.foundation.text.selection.d d0, m m0, d d1) {
        t t0;
        SelectionGesturesKt.mouseSelection.1 selectionGesturesKt$mouseSelection$10;
        if(d1 instanceof SelectionGesturesKt.mouseSelection.1) {
            selectionGesturesKt$mouseSelection$10 = (SelectionGesturesKt.mouseSelection.1)d1;
            int v = selectionGesturesKt$mouseSelection$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$mouseSelection$10 = new SelectionGesturesKt.mouseSelection.1(d1);
            }
            else {
                selectionGesturesKt$mouseSelection$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$mouseSelection$10 = new SelectionGesturesKt.mouseSelection.1(d1);
        }
        Object object0 = selectionGesturesKt$mouseSelection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v1 = 0;
        switch(selectionGesturesKt$mouseSelection$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                d0.update(m0);
                y y1 = (y)m0.getChanges().get(0);
                switch(d0.getClicks()) {
                    case 1: {
                        t0 = t.Companion.getNone();
                        break;
                    }
                    case 2: {
                        t0 = t.Companion.getWord();
                        break;
                    }
                    default: {
                        t0 = t.Companion.getParagraph();
                    }
                }
                if(g0.onStart-3MmeM6k(y1.getPosition-F1C5BW0(), t0)) {
                    SelectionGesturesKt.mouseSelection.shouldConsumeUp.2 selectionGesturesKt$mouseSelection$shouldConsumeUp$20 = new SelectionGesturesKt.mouseSelection.shouldConsumeUp.2(g0, t0);
                    selectionGesturesKt$mouseSelection$10.L$0 = c0;
                    selectionGesturesKt$mouseSelection$10.L$1 = g0;
                    selectionGesturesKt$mouseSelection$10.label = 2;
                    object0 = DragGestureDetectorKt.drag-jO51t88(c0, y1.getId-J3iCeTQ(), selectionGesturesKt$mouseSelection$shouldConsumeUp$20, selectionGesturesKt$mouseSelection$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_48;
                }
                break;
            }
            case 1: {
                g0 = (g)selectionGesturesKt$mouseSelection$10.L$1;
                c0 = (c)selectionGesturesKt$mouseSelection$10.L$0;
                r.throwOnFailure(object0);
                if(((Boolean)object0).booleanValue()) {
                    List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
                    int v2 = list0.size();
                    while(v1 < v2) {
                        y y0 = (y)list0.get(v1);
                        if(n.changedToUp(y0)) {
                            y0.consume();
                        }
                        ++v1;
                    }
                }
                g0.onDragDone();
                return L.INSTANCE;
            }
            case 2: {
                g0 = (g)selectionGesturesKt$mouseSelection$10.L$1;
                c0 = (c)selectionGesturesKt$mouseSelection$10.L$0;
                r.throwOnFailure(object0);
            label_48:
                if(((Boolean)object0).booleanValue()) {
                    List list1 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
                    int v3 = list1.size();
                    while(v1 < v3) {
                        y y2 = (y)list1.get(v1);
                        if(n.changedToUp(y2)) {
                            y2.consume();
                        }
                        ++v1;
                    }
                }
                g0.onDragDone();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$mouseSelectionBtf2(c c0, g g0, androidx.compose.foundation.text.selection.d d0, m m0, d d1) {
        t t0;
        SelectionGesturesKt.mouseSelectionBtf2.1 selectionGesturesKt$mouseSelectionBtf2$10;
        if(d1 instanceof SelectionGesturesKt.mouseSelectionBtf2.1) {
            selectionGesturesKt$mouseSelectionBtf2$10 = (SelectionGesturesKt.mouseSelectionBtf2.1)d1;
            int v = selectionGesturesKt$mouseSelectionBtf2$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$mouseSelectionBtf2$10 = new SelectionGesturesKt.mouseSelectionBtf2.1(d1);
            }
            else {
                selectionGesturesKt$mouseSelectionBtf2$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$mouseSelectionBtf2$10 = new SelectionGesturesKt.mouseSelectionBtf2.1(d1);
        }
        Object object0 = selectionGesturesKt$mouseSelectionBtf2$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v1 = 0;
        switch(selectionGesturesKt$mouseSelectionBtf2$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                y y1 = (y)m0.getChanges().get(0);
                switch(d0.getClicks()) {
                    case 1: {
                        t0 = t.Companion.getNone();
                        break;
                    }
                    case 2: {
                        t0 = t.Companion.getWord();
                        break;
                    }
                    default: {
                        t0 = t.Companion.getParagraph();
                    }
                }
                if(g0.onStart-3MmeM6k(y1.getPosition-F1C5BW0(), t0)) {
                    try {
                        y1.consume();
                        SelectionGesturesKt.mouseSelectionBtf2.shouldConsumeUp.2 selectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$20 = new SelectionGesturesKt.mouseSelectionBtf2.shouldConsumeUp.2(g0, t0);
                        selectionGesturesKt$mouseSelectionBtf2$10.L$0 = c0;
                        selectionGesturesKt$mouseSelectionBtf2$10.L$1 = g0;
                        selectionGesturesKt$mouseSelectionBtf2$10.label = 2;
                        object0 = DragGestureDetectorKt.drag-jO51t88(c0, y1.getId-J3iCeTQ(), selectionGesturesKt$mouseSelectionBtf2$shouldConsumeUp$20, selectionGesturesKt$mouseSelectionBtf2$10);
                        if(object0 == object1) {
                            return object1;
                        }
                        goto label_51;
                    }
                    catch(Throwable throwable1) {
                        g0.onDragDone();
                        throw throwable1;
                    }
                }
                break;
            }
            case 1: {
                g0 = (g)selectionGesturesKt$mouseSelectionBtf2$10.L$1;
                c0 = (c)selectionGesturesKt$mouseSelectionBtf2$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    if(((Boolean)object0).booleanValue()) {
                        List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
                        int v2 = list0.size();
                        while(v1 < v2) {
                            y y0 = (y)list0.get(v1);
                            if(n.changedToUp(y0)) {
                                y0.consume();
                            }
                            ++v1;
                        }
                    }
                }
                catch(Throwable throwable0) {
                    g0.onDragDone();
                    throw throwable0;
                }
                g0.onDragDone();
                return L.INSTANCE;
            }
            case 2: {
                g0 = (g)selectionGesturesKt$mouseSelectionBtf2$10.L$1;
                c0 = (c)selectionGesturesKt$mouseSelectionBtf2$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_51:
                    if(((Boolean)object0).booleanValue()) {
                        List list1 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).getCurrentEvent().getChanges();
                        int v3 = list1.size();
                        while(v1 < v3) {
                            y y2 = (y)list1.get(v1);
                            if(n.changedToUp(y2)) {
                                y2.consume();
                            }
                            ++v1;
                        }
                    }
                }
                catch(Throwable throwable1) {
                    g0.onDragDone();
                    throw throwable1;
                }
                g0.onDragDone();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }

    public static final Object access$touchSelection(c c0, P p0, m m0, d d0) {
        c c2;
        y y0;
        SelectionGesturesKt.touchSelection.1 selectionGesturesKt$touchSelection$10;
        if(d0 instanceof SelectionGesturesKt.touchSelection.1) {
            selectionGesturesKt$touchSelection$10 = (SelectionGesturesKt.touchSelection.1)d0;
            int v = selectionGesturesKt$touchSelection$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$touchSelection$10 = new SelectionGesturesKt.touchSelection.1(d0);
            }
            else {
                selectionGesturesKt$touchSelection$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$touchSelection$10 = new SelectionGesturesKt.touchSelection.1(d0);
        }
        Object object0 = selectionGesturesKt$touchSelection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(selectionGesturesKt$touchSelection$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    y0 = (y)s0.first(m0.getChanges());
                    selectionGesturesKt$touchSelection$10.L$0 = c0;
                    selectionGesturesKt$touchSelection$10.L$1 = p0;
                    selectionGesturesKt$touchSelection$10.L$2 = y0;
                    selectionGesturesKt$touchSelection$10.label = 1;
                    object0 = DragGestureDetectorKt.awaitLongPressOrCancellation-rnUCldI(c0, y0.getId-J3iCeTQ(), selectionGesturesKt$touchSelection$10);
                    if(object0 != object1) {
                        goto label_28;
                    }
                    return object1;
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
                goto label_28;
            }
            case 1: {
                y y1 = (y)selectionGesturesKt$touchSelection$10.L$2;
                p0 = (P)selectionGesturesKt$touchSelection$10.L$1;
                c c1 = (c)selectionGesturesKt$touchSelection$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    y0 = y1;
                    c0 = c1;
                label_28:
                    if(((y)object0) != null) {
                        c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                        if(SelectionGesturesKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getViewConfiguration(), y0, ((y)object0))) {
                            p0.onStart-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                            SelectionGesturesKt.touchSelection.2 selectionGesturesKt$touchSelection$20 = new SelectionGesturesKt.touchSelection.2(p0);
                            selectionGesturesKt$touchSelection$10.L$0 = c2;
                            selectionGesturesKt$touchSelection$10.L$1 = p0;
                            selectionGesturesKt$touchSelection$10.L$2 = null;
                            selectionGesturesKt$touchSelection$10.label = 2;
                            object0 = DragGestureDetectorKt.drag-jO51t88(c2, ((y)object0).getId-J3iCeTQ(), selectionGesturesKt$touchSelection$20, selectionGesturesKt$touchSelection$10);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_43;
                        }
                    }
                    return L.INSTANCE;
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
            }
            case 2: {
                p0 = (P)selectionGesturesKt$touchSelection$10.L$1;
                c2 = (c)selectionGesturesKt$touchSelection$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_43:
                    if(((Boolean)object0).booleanValue()) {
                        List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getCurrentEvent().getChanges();
                        int v1 = list0.size();
                        for(int v2 = 0; v2 < v1; ++v2) {
                            y y2 = (y)list0.get(v2);
                            if(n.changedToUp(y2)) {
                                y2.consume();
                            }
                        }
                        p0.onStop();
                        return L.INSTANCE;
                    }
                    p0.onCancel();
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
        p0.onCancel();
        throw cancellationException0;
    }

    public static final Object access$touchSelectionFirstPress(c c0, P p0, m m0, d d0) {
        c c2;
        y y0;
        SelectionGesturesKt.touchSelectionFirstPress.1 selectionGesturesKt$touchSelectionFirstPress$10;
        if(d0 instanceof SelectionGesturesKt.touchSelectionFirstPress.1) {
            selectionGesturesKt$touchSelectionFirstPress$10 = (SelectionGesturesKt.touchSelectionFirstPress.1)d0;
            int v = selectionGesturesKt$touchSelectionFirstPress$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$touchSelectionFirstPress$10 = new SelectionGesturesKt.touchSelectionFirstPress.1(d0);
            }
            else {
                selectionGesturesKt$touchSelectionFirstPress$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$touchSelectionFirstPress$10 = new SelectionGesturesKt.touchSelectionFirstPress.1(d0);
        }
        Object object0 = selectionGesturesKt$touchSelectionFirstPress$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(selectionGesturesKt$touchSelectionFirstPress$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    y0 = (y)s0.first(m0.getChanges());
                    selectionGesturesKt$touchSelectionFirstPress$10.L$0 = c0;
                    selectionGesturesKt$touchSelectionFirstPress$10.L$1 = p0;
                    selectionGesturesKt$touchSelectionFirstPress$10.L$2 = y0;
                    selectionGesturesKt$touchSelectionFirstPress$10.label = 1;
                    object0 = DragGestureDetectorKt.awaitLongPressOrCancellation-rnUCldI(c0, y0.getId-J3iCeTQ(), selectionGesturesKt$touchSelectionFirstPress$10);
                    if(object0 != object1) {
                        goto label_28;
                    }
                    return object1;
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
                goto label_28;
            }
            case 1: {
                y y1 = (y)selectionGesturesKt$touchSelectionFirstPress$10.L$2;
                p0 = (P)selectionGesturesKt$touchSelectionFirstPress$10.L$1;
                c c1 = (c)selectionGesturesKt$touchSelectionFirstPress$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    y0 = y1;
                    c0 = c1;
                label_28:
                    if(((y)object0) != null) {
                        c2 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                        if(SelectionGesturesKt.a(((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getViewConfiguration(), y0, ((y)object0))) {
                            p0.onStart-k-4lQ0M(((y)object0).getPosition-F1C5BW0());
                            SelectionGesturesKt.touchSelectionFirstPress.dragCompletedWithUp.1 selectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$10 = new SelectionGesturesKt.touchSelectionFirstPress.dragCompletedWithUp.1(p0);
                            selectionGesturesKt$touchSelectionFirstPress$10.L$0 = c2;
                            selectionGesturesKt$touchSelectionFirstPress$10.L$1 = p0;
                            selectionGesturesKt$touchSelectionFirstPress$10.L$2 = null;
                            selectionGesturesKt$touchSelectionFirstPress$10.label = 2;
                            object0 = DragGestureDetectorKt.drag-jO51t88(c2, ((y)object0).getId-J3iCeTQ(), selectionGesturesKt$touchSelectionFirstPress$dragCompletedWithUp$10, selectionGesturesKt$touchSelectionFirstPress$10);
                            if(object0 == object1) {
                                return object1;
                            }
                            goto label_43;
                        }
                    }
                    return L.INSTANCE;
                }
                catch(CancellationException cancellationException0) {
                    break;
                }
            }
            case 2: {
                p0 = (P)selectionGesturesKt$touchSelectionFirstPress$10.L$1;
                c2 = (c)selectionGesturesKt$touchSelectionFirstPress$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_43:
                    if(((Boolean)object0).booleanValue()) {
                        List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c2).getCurrentEvent().getChanges();
                        int v1 = list0.size();
                        for(int v2 = 0; v2 < v1; ++v2) {
                            y y2 = (y)list0.get(v2);
                            if(n.changedToUp(y2)) {
                                y2.consume();
                            }
                        }
                        p0.onStop();
                        return L.INSTANCE;
                    }
                    p0.onCancel();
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
        p0.onCancel();
        throw cancellationException0;
    }

    public static final Object access$touchSelectionSubsequentPress(c c0, P p0, m m0, d d0) {
        Object object2;
        c c1;
        Ref.LongRef ref$LongRef0;
        long v1;
        y y0;
        SelectionGesturesKt.touchSelectionSubsequentPress.1 selectionGesturesKt$touchSelectionSubsequentPress$10;
        if(d0 instanceof SelectionGesturesKt.touchSelectionSubsequentPress.1) {
            selectionGesturesKt$touchSelectionSubsequentPress$10 = (SelectionGesturesKt.touchSelectionSubsequentPress.1)d0;
            int v = selectionGesturesKt$touchSelectionSubsequentPress$10.label;
            if((v & 0x80000000) == 0) {
                selectionGesturesKt$touchSelectionSubsequentPress$10 = new SelectionGesturesKt.touchSelectionSubsequentPress.1(d0);
            }
            else {
                selectionGesturesKt$touchSelectionSubsequentPress$10.label = v ^ 0x80000000;
            }
        }
        else {
            selectionGesturesKt$touchSelectionSubsequentPress$10 = new SelectionGesturesKt.touchSelectionSubsequentPress.1(d0);
        }
        Object object0 = selectionGesturesKt$touchSelectionSubsequentPress$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(selectionGesturesKt$touchSelectionSubsequentPress$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    y0 = (y)s0.first(m0.getChanges());
                    v1 = y0.getId-J3iCeTQ();
                    ref$LongRef0 = new Ref.LongRef();
                    ref$LongRef0.element = i.Companion.getUnspecified-F1C5BW0();
                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                    long v2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getViewConfiguration().getLongPressTimeoutMillis();
                    SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1 selectionGesturesKt$touchSelectionSubsequentPress$downResolution$10 = new SelectionGesturesKt.touchSelectionSubsequentPress.downResolution.1(v1, ref$LongRef0, null);
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$0 = c1;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$1 = p0;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$2 = y0;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$3 = ref$LongRef0;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.J$0 = v1;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.label = 1;
                    object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).withTimeoutOrNull(v2, selectionGesturesKt$touchSelectionSubsequentPress$downResolution$10, selectionGesturesKt$touchSelectionSubsequentPress$10);
                    if(object2 != object1) {
                        goto label_42;
                    }
                    return object1;
                }
                catch(CancellationException cancellationException0) {
                    p0.onCancel();
                    throw cancellationException0;
                }
                goto label_42;
            }
            case 1: {
                long v3 = selectionGesturesKt$touchSelectionSubsequentPress$10.J$0;
                Ref.LongRef ref$LongRef1 = (Ref.LongRef)selectionGesturesKt$touchSelectionSubsequentPress$10.L$3;
                y0 = (y)selectionGesturesKt$touchSelectionSubsequentPress$10.L$2;
                P p1 = (P)selectionGesturesKt$touchSelectionSubsequentPress$10.L$1;
                c c2 = (c)selectionGesturesKt$touchSelectionSubsequentPress$10.L$0;
                try {
                    p0 = p1;
                    r.throwOnFailure(object0);
                    ref$LongRef0 = ref$LongRef1;
                    object2 = object0;
                    v1 = v3;
                    p0 = p1;
                    c1 = c2;
                label_42:
                    DownResolution downResolution0 = (DownResolution)object2;
                    if(downResolution0 == null) {
                        downResolution0 = DownResolution.Timeout;
                    }
                    if(downResolution0 == DownResolution.Cancel) {
                        return L.INSTANCE;
                    }
                    p0.onStart-k-4lQ0M(y0.getPosition-F1C5BW0());
                    if(downResolution0 == DownResolution.Up) {
                        p0.onStop();
                        return L.INSTANCE;
                    }
                    if(downResolution0 == DownResolution.Drag) {
                        p0.onDrag-k-4lQ0M(ref$LongRef0.element);
                    }
                    SelectionGesturesKt.touchSelectionSubsequentPress.dragCompletedWithUp.1 selectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$10 = new SelectionGesturesKt.touchSelectionSubsequentPress.dragCompletedWithUp.1(p0);
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$0 = c1;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$1 = p0;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$2 = null;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.L$3 = null;
                    selectionGesturesKt$touchSelectionSubsequentPress$10.label = 2;
                    object0 = DragGestureDetectorKt.drag-jO51t88(c1, v1, selectionGesturesKt$touchSelectionSubsequentPress$dragCompletedWithUp$10, selectionGesturesKt$touchSelectionSubsequentPress$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_65;
                }
                catch(CancellationException cancellationException0) {
                    p0.onCancel();
                    throw cancellationException0;
                }
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        p0 = (P)selectionGesturesKt$touchSelectionSubsequentPress$10.L$1;
        c1 = (c)selectionGesturesKt$touchSelectionSubsequentPress$10.L$0;
        try {
            r.throwOnFailure(object0);
        label_65:
            if(((Boolean)object0).booleanValue()) {
                List list0 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c1).getCurrentEvent().getChanges();
                int v4 = list0.size();
                for(int v5 = 0; v5 < v4; ++v5) {
                    y y1 = (y)list0.get(v5);
                    if(n.changedToUp(y1)) {
                        y1.consume();
                    }
                }
                p0.onStop();
                return L.INSTANCE;
            }
            p0.onCancel();
            return L.INSTANCE;
        }
        catch(CancellationException cancellationException0) {
            p0.onCancel();
            throw cancellationException0;
        }
    }

    public static final boolean isPrecisePointer(m m0) {
        List list0 = m0.getChanges();
        int v = list0.size();
        int v1 = 0;
        while(v1 < v) {
            if(M.equals-impl0(((y)list0.get(v1)).getType-T8wyACA(), M.Companion.getMouse-T8wyACA())) {
                ++v1;
                continue;
            }
            return false;
        }
        return true;
    }

    public static final w selectionGestureInput(w w0, g g0, P p0) {
        return Q.pointerInput(w0, g0, p0, new p(g0, p0, null) {
            final g $mouseSelectionObserver;
            final P $textDragObserver;
            private Object L$0;
            int label;

            {
                this.$mouseSelectionObserver = g0;
                this.$textDragObserver = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput.1(this.$mouseSelectionObserver, this.$textDragObserver, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        r.throwOnFailure(object0);
                        H h0 = (H)this.L$0;
                        androidx.compose.foundation.text.selection.d d0 = new androidx.compose.foundation.text.selection.d(h0.getViewConfiguration());
                        androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput.1.1 selectionGesturesKt$selectionGestureInput$1$10 = new p(d0, this.$textDragObserver, null) {
                            final androidx.compose.foundation.text.selection.d $clicksCounter;
                            final g $mouseSelectionObserver;
                            final P $textDragObserver;
                            private Object L$0;
                            int label;

                            {
                                this.$mouseSelectionObserver = g0;
                                this.$clicksCounter = d0;
                                this.$textDragObserver = p0;
                                super(2, d1);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput.1.1(this.$mouseSelectionObserver, this.$clicksCounter, this.$textDragObserver, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGestureInput.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c0;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 = (c)this.L$0;
                                        this.L$0 = c0;
                                        this.label = 1;
                                        object0 = SelectionGesturesKt.access$awaitDown(c0, this);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        c0 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    case 2: 
                                    case 3: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                if(!SelectionGesturesKt.isPrecisePointer(((m)object0)) || !q.isPrimaryPressed-aHzCx-E(((m)object0).getButtons-ry648PA())) {
                                label_26:
                                    if(!SelectionGesturesKt.isPrecisePointer(((m)object0))) {
                                        this.L$0 = null;
                                        this.label = 3;
                                        if(SelectionGesturesKt.access$touchSelection(c0, this.$textDragObserver, ((m)object0), this) == object1) {
                                            return object1;
                                        }
                                    }
                                }
                                else {
                                    List list0 = ((m)object0).getChanges();
                                    int v = list0.size();
                                    int v1 = 0;
                                    while(v1 < v) {
                                        if(((y)list0.get(v1)).isConsumed()) {
                                            goto label_26;
                                        }
                                        ++v1;
                                    }
                                    this.L$0 = null;
                                    this.label = 2;
                                    if(SelectionGesturesKt.access$mouseSelection(c0, this.$mouseSelectionObserver, this.$clicksCounter, ((m)object0), this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return ForEachGestureKt.awaitEachGesture(h0, selectionGesturesKt$selectionGestureInput$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        });
    }

    public static final Object selectionGesturePointerInputBtf2(H h0, g g0, P p0, d d0) {
        Object object0 = ForEachGestureKt.awaitEachGesture(h0, new p(new androidx.compose.foundation.text.selection.d(h0.getViewConfiguration()), g0, p0, null) {
            final androidx.compose.foundation.text.selection.d $clicksCounter;
            final g $mouseSelectionObserver;
            final P $textDragObserver;
            private Object L$0;
            int label;

            {
                this.$clicksCounter = d0;
                this.$mouseSelectionObserver = g0;
                this.$textDragObserver = p0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGesturePointerInputBtf2.2(this.$clicksCounter, this.$mouseSelectionObserver, this.$textDragObserver, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGesturePointerInputBtf2.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                c c0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        c0 = (c)this.L$0;
                        this.L$0 = c0;
                        this.label = 1;
                        object0 = SelectionGesturesKt.access$awaitDown(c0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        c0 = (c)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: 
                    case 3: 
                    case 4: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$clicksCounter.update(((m)object0));
                boolean z = SelectionGesturesKt.isPrecisePointer(((m)object0));
                if(!z || !q.isPrimaryPressed-aHzCx-E(((m)object0).getButtons-ry648PA())) {
                label_29:
                    if(!z) {
                        if(this.$clicksCounter.getClicks() == 1) {
                            this.L$0 = null;
                            this.label = 3;
                            if(SelectionGesturesKt.access$touchSelectionFirstPress(c0, this.$textDragObserver, ((m)object0), this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            this.L$0 = null;
                            this.label = 4;
                            if(SelectionGesturesKt.access$touchSelectionSubsequentPress(c0, this.$textDragObserver, ((m)object0), this) == object1) {
                                return object1;
                            }
                        }
                    }
                }
                else {
                    List list0 = ((m)object0).getChanges();
                    int v = list0.size();
                    int v1 = 0;
                    while(v1 < v) {
                        if(((y)list0.get(v1)).isConsumed()) {
                            goto label_29;
                        }
                        ++v1;
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if(SelectionGesturesKt.access$mouseSelectionBtf2(c0, this.$mouseSelectionObserver, this.$clicksCounter, ((m)object0), this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final w updateSelectionTouchMode(w w0, l l0) {
        return Q.pointerInput(w0, 0x845FED, new p(l0, null) {
            final l $updateTouchMode;
            private Object L$0;
            int label;

            {
                this.$updateTouchMode = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode.1(this.$updateTouchMode, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(H h0, d d0) {
                return ((androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode.1)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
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
                        r.throwOnFailure(object0);
                        H h0 = (H)this.L$0;
                        androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode.1.1 selectionGesturesKt$updateSelectionTouchMode$1$10 = new p(null) {
                            final l $updateTouchMode;
                            private Object L$0;
                            int label;

                            {
                                this.$updateTouchMode = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode.1.1(this.$updateTouchMode, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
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
                                        goto label_11;
                                    }
                                    case 1: {
                                        c1 = (c)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                while(true) {
                                    Boolean boolean0 = O7.a.boxBoolean(!SelectionGesturesKt.isPrecisePointer(((m)object0)));
                                    this.$updateTouchMode.invoke(boolean0);
                                    c0 = c1;
                                label_11:
                                    this.L$0 = c0;
                                    this.label = 1;
                                    Object object2 = ((SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0).awaitPointerEvent(PointerEventPass.Initial, this);
                                    if(object2 == object1) {
                                        break;
                                    }
                                    c1 = (SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine)c0;
                                    object0 = object2;
                                }
                                return object1;
                            }
                        };
                        this.label = 1;
                        return h0.awaitPointerEventScope(selectionGesturesKt$updateSelectionTouchMode$1$10, this) == object1 ? object1 : L.INSTANCE;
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
        });
    }
}

