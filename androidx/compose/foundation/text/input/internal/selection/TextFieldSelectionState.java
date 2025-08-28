package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import O.j;
import O.l;
import O.m;
import R.a;
import U7.p;
import Z7.B;
import androidx.compose.foundation.content.f;
import androidx.compose.foundation.content.g;
import androidx.compose.foundation.content.h;
import androidx.compose.foundation.content.internal.b;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.o;
import androidx.compose.foundation.interaction.r;
import androidx.compose.foundation.interaction.s;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.input.internal.C0;
import androidx.compose.foundation.text.input.internal.IndexTransformationType;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text.input.internal.WedgeAffinity;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.Y;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.foundation.text.selection.z;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.snapshots.k;
import androidx.compose.ui.input.pointer.H;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine;
import androidx.compose.ui.input.pointer.c;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.platform.q;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.v0;
import androidx.compose.ui.platform.w0;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class TextFieldSelectionState {
    public static final int $stable = 8;
    public final TransformedTextFieldState a;
    public final TextLayoutState b;
    public e c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public a h;
    public s1 i;
    public x0 j;
    public final D0 k;
    public U7.a l;
    public final D0 m;
    public final D0 n;
    public final D0 o;
    public final D0 p;
    public final D0 q;
    public final D0 r;
    public z s;
    public int t;
    public r u;

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, e e0, boolean z, boolean z1, boolean z2, boolean z3) {
        super();
        this.a = transformedTextFieldState0;
        this.b = textLayoutState0;
        this.c = e0;
        this.d = z;
        this.e = z1;
        this.f = z2;
        this.g = z3;
        this.k = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.m = S1.mutableStateOf$default(i.box-impl(i.Companion.getUnspecified-F1C5BW0()), null, 2, null);
        this.n = S1.mutableStateOf$default(i.box-impl(i.Companion.getUnspecified-F1C5BW0()), null, 2, null);
        this.o = S1.mutableStateOf$default(null, null, 2, null);
        this.p = S1.mutableStateOf$default(TextFieldSelectionState.InputType.None, null, 2, null);
        this.q = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.r = S1.mutableStateOf$default(TextToolbarState.None, null, 2, null);
        this.t = -1;
    }

    public static final void a(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Ref.LongRef ref$LongRef1) {
        if(j.isSpecified-k-4lQ0M(ref$LongRef0.element)) {
            ref$LongRef0.element = i.Companion.getUnspecified-F1C5BW0();
            ref$LongRef1.element = i.Companion.getUnspecified-F1C5BW0();
            textFieldSelectionState0.clearHandleDragging();
        }
    }

    public static final Object access$detectCursorHandleDragGestures(TextFieldSelectionState textFieldSelectionState0, H h0, d d0) {
        Ref.LongRef ref$LongRef3;
        Throwable throwable1;
        Ref.LongRef ref$LongRef2;
        TextFieldSelectionState textFieldSelectionState1;
        TextFieldSelectionState.detectCursorHandleDragGestures.1 textFieldSelectionState$detectCursorHandleDragGestures$10;
        textFieldSelectionState0.getClass();
        if(d0 instanceof TextFieldSelectionState.detectCursorHandleDragGestures.1) {
            textFieldSelectionState$detectCursorHandleDragGestures$10 = (TextFieldSelectionState.detectCursorHandleDragGestures.1)d0;
            int v = textFieldSelectionState$detectCursorHandleDragGestures$10.label;
            if((v & 0x80000000) == 0) {
                textFieldSelectionState$detectCursorHandleDragGestures$10 = new TextFieldSelectionState.detectCursorHandleDragGestures.1(textFieldSelectionState0, d0);
            }
            else {
                textFieldSelectionState$detectCursorHandleDragGestures$10.label = v ^ 0x80000000;
            }
        }
        else {
            textFieldSelectionState$detectCursorHandleDragGestures$10 = new TextFieldSelectionState.detectCursorHandleDragGestures.1(textFieldSelectionState0, d0);
        }
        Object object0 = textFieldSelectionState$detectCursorHandleDragGestures$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(textFieldSelectionState$detectCursorHandleDragGestures$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = i.Companion.getUnspecified-F1C5BW0();
                Ref.LongRef ref$LongRef1 = new Ref.LongRef();
                ref$LongRef1.element = i.Companion.getUnspecified-F1C5BW0();
                try {
                    TextFieldSelectionState.detectCursorHandleDragGestures.2 textFieldSelectionState$detectCursorHandleDragGestures$20 = new TextFieldSelectionState.detectCursorHandleDragGestures.2(ref$LongRef0, textFieldSelectionState0, ref$LongRef1);
                    TextFieldSelectionState.detectCursorHandleDragGestures.3 textFieldSelectionState$detectCursorHandleDragGestures$30 = new TextFieldSelectionState.detectCursorHandleDragGestures.3(ref$LongRef0, ref$LongRef1, textFieldSelectionState0);
                    TextFieldSelectionState.detectCursorHandleDragGestures.4 textFieldSelectionState$detectCursorHandleDragGestures$40 = new TextFieldSelectionState.detectCursorHandleDragGestures.4(ref$LongRef0, ref$LongRef1, textFieldSelectionState0);
                    TextFieldSelectionState.detectCursorHandleDragGestures.5 textFieldSelectionState$detectCursorHandleDragGestures$50 = new TextFieldSelectionState.detectCursorHandleDragGestures.5(ref$LongRef1, textFieldSelectionState0, ref$LongRef0);
                    textFieldSelectionState$detectCursorHandleDragGestures$10.L$0 = textFieldSelectionState0;
                    textFieldSelectionState$detectCursorHandleDragGestures$10.L$1 = ref$LongRef0;
                    textFieldSelectionState$detectCursorHandleDragGestures$10.L$2 = ref$LongRef1;
                    textFieldSelectionState$detectCursorHandleDragGestures$10.label = 1;
                    if(DragGestureDetectorKt.detectDragGestures(h0, textFieldSelectionState$detectCursorHandleDragGestures$20, textFieldSelectionState$detectCursorHandleDragGestures$30, textFieldSelectionState$detectCursorHandleDragGestures$40, textFieldSelectionState$detectCursorHandleDragGestures$50, textFieldSelectionState$detectCursorHandleDragGestures$10) != object1) {
                        textFieldSelectionState1 = textFieldSelectionState0;
                        ref$LongRef3 = ref$LongRef0;
                        ref$LongRef2 = ref$LongRef1;
                        break;
                    }
                    return object1;
                }
                catch(Throwable throwable0) {
                    textFieldSelectionState1 = textFieldSelectionState0;
                    ref$LongRef2 = ref$LongRef1;
                    throwable1 = throwable0;
                    ref$LongRef3 = ref$LongRef0;
                    TextFieldSelectionState.a(ref$LongRef3, textFieldSelectionState1, ref$LongRef2);
                    throw throwable1;
                }
                textFieldSelectionState1 = textFieldSelectionState0;
                ref$LongRef3 = ref$LongRef0;
                ref$LongRef2 = ref$LongRef1;
                break;
            }
            case 1: {
                ref$LongRef2 = (Ref.LongRef)textFieldSelectionState$detectCursorHandleDragGestures$10.L$2;
                ref$LongRef3 = (Ref.LongRef)textFieldSelectionState$detectCursorHandleDragGestures$10.L$1;
                textFieldSelectionState1 = (TextFieldSelectionState)textFieldSelectionState$detectCursorHandleDragGestures$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
                TextFieldSelectionState.a(ref$LongRef3, textFieldSelectionState1, ref$LongRef2);
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        TextFieldSelectionState.a(ref$LongRef3, textFieldSelectionState1, ref$LongRef2);
        return L.INSTANCE;
    }

    public static final void access$detectCursorHandleDragGestures$onDragStop(Ref.LongRef ref$LongRef0, Ref.LongRef ref$LongRef1, TextFieldSelectionState textFieldSelectionState0) {
        TextFieldSelectionState.a(ref$LongRef0, textFieldSelectionState0, ref$LongRef1);
    }

    public static final Object access$detectSelectionHandleDragGestures(TextFieldSelectionState textFieldSelectionState0, H h0, boolean z, d d0) {
        TextFieldSelectionState textFieldSelectionState2;
        Ref.LongRef ref$LongRef3;
        Ref.LongRef ref$LongRef2;
        Handle handle0;
        TextFieldSelectionState.detectSelectionHandleDragGestures.1 textFieldSelectionState$detectSelectionHandleDragGestures$10;
        TextFieldSelectionState textFieldSelectionState1 = textFieldSelectionState0;
        textFieldSelectionState0.getClass();
        if(d0 instanceof TextFieldSelectionState.detectSelectionHandleDragGestures.1) {
            textFieldSelectionState$detectSelectionHandleDragGestures$10 = (TextFieldSelectionState.detectSelectionHandleDragGestures.1)d0;
            int v = textFieldSelectionState$detectSelectionHandleDragGestures$10.label;
            if((v & 0x80000000) == 0) {
                textFieldSelectionState$detectSelectionHandleDragGestures$10 = new TextFieldSelectionState.detectSelectionHandleDragGestures.1(textFieldSelectionState1, d0);
            }
            else {
                textFieldSelectionState$detectSelectionHandleDragGestures$10.label = v ^ 0x80000000;
            }
        }
        else {
            textFieldSelectionState$detectSelectionHandleDragGestures$10 = new TextFieldSelectionState.detectSelectionHandleDragGestures.1(textFieldSelectionState1, d0);
        }
        Object object0 = textFieldSelectionState$detectSelectionHandleDragGestures$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(textFieldSelectionState$detectSelectionHandleDragGestures$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                ref$LongRef0.element = i.Companion.getUnspecified-F1C5BW0();
                Ref.LongRef ref$LongRef1 = new Ref.LongRef();
                ref$LongRef1.element = i.Companion.getZero-F1C5BW0();
                try {
                    TextFieldSelectionState.detectSelectionHandleDragGestures.2 textFieldSelectionState$detectSelectionHandleDragGestures$20 = new TextFieldSelectionState.detectSelectionHandleDragGestures.2(ref$LongRef0, textFieldSelectionState0, z, (z ? Handle.SelectionStart : Handle.SelectionEnd), ref$LongRef1);
                    TextFieldSelectionState.detectSelectionHandleDragGestures.3 textFieldSelectionState$detectSelectionHandleDragGestures$30 = new TextFieldSelectionState.detectSelectionHandleDragGestures.3(ref$LongRef0, textFieldSelectionState1, ref$LongRef1);
                    TextFieldSelectionState.detectSelectionHandleDragGestures.4 textFieldSelectionState$detectSelectionHandleDragGestures$40 = new TextFieldSelectionState.detectSelectionHandleDragGestures.4(ref$LongRef0, textFieldSelectionState1, ref$LongRef1);
                    handle0 = z ? Handle.SelectionStart : Handle.SelectionEnd;
                    ref$LongRef2 = ref$LongRef1;
                    TextFieldSelectionState.detectSelectionHandleDragGestures.5 textFieldSelectionState$detectSelectionHandleDragGestures$50 = new TextFieldSelectionState.detectSelectionHandleDragGestures.5(ref$LongRef1, textFieldSelectionState0, (z ? Handle.SelectionStart : Handle.SelectionEnd), ref$LongRef0, z);
                    textFieldSelectionState$detectSelectionHandleDragGestures$10.L$0 = textFieldSelectionState1;
                    textFieldSelectionState$detectSelectionHandleDragGestures$10.L$1 = ref$LongRef0;
                    textFieldSelectionState$detectSelectionHandleDragGestures$10.L$2 = ref$LongRef1;
                    textFieldSelectionState$detectSelectionHandleDragGestures$10.L$3 = z ? Handle.SelectionStart : Handle.SelectionEnd;
                    textFieldSelectionState$detectSelectionHandleDragGestures$10.label = 1;
                    handle0 = z ? Handle.SelectionStart : Handle.SelectionEnd;
                    ref$LongRef2 = ref$LongRef1;
                    if(DragGestureDetectorKt.detectDragGestures(h0, textFieldSelectionState$detectSelectionHandleDragGestures$20, textFieldSelectionState$detectSelectionHandleDragGestures$30, textFieldSelectionState$detectSelectionHandleDragGestures$40, textFieldSelectionState$detectSelectionHandleDragGestures$50, textFieldSelectionState$detectSelectionHandleDragGestures$10) != object1) {
                        textFieldSelectionState2 = textFieldSelectionState1;
                        ref$LongRef3 = ref$LongRef0;
                        break;
                    }
                    return object1;
                }
                catch(Throwable throwable0) {
                    ref$LongRef3 = ref$LongRef0;
                    goto label_50;
                }
                textFieldSelectionState2 = textFieldSelectionState1;
                ref$LongRef3 = ref$LongRef0;
                break;
            }
            case 1: {
                handle0 = (Handle)textFieldSelectionState$detectSelectionHandleDragGestures$10.L$3;
                ref$LongRef2 = (Ref.LongRef)textFieldSelectionState$detectSelectionHandleDragGestures$10.L$2;
                ref$LongRef3 = (Ref.LongRef)textFieldSelectionState$detectSelectionHandleDragGestures$10.L$1;
                textFieldSelectionState2 = (TextFieldSelectionState)textFieldSelectionState$detectSelectionHandleDragGestures$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    textFieldSelectionState1 = textFieldSelectionState2;
                }
            label_50:
                new TextFieldSelectionState.detectSelectionHandleDragGestures.6(textFieldSelectionState1, handle0);
                if(textFieldSelectionState1.getDraggingHandle() == handle0) {
                    TextFieldSelectionState.b(ref$LongRef3, textFieldSelectionState1, ref$LongRef2);
                }
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        new TextFieldSelectionState.detectSelectionHandleDragGestures.6(textFieldSelectionState2, handle0);
        if(textFieldSelectionState2.getDraggingHandle() == handle0) {
            TextFieldSelectionState.b(ref$LongRef3, textFieldSelectionState2, ref$LongRef2);
        }
        return L.INSTANCE;
    }

    public static final void access$detectSelectionHandleDragGestures$onDragStop$5(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Ref.LongRef ref$LongRef1) {
        TextFieldSelectionState.b(ref$LongRef0, textFieldSelectionState0, ref$LongRef1);
    }

    public static final l access$getContentRect(TextFieldSelectionState textFieldSelectionState0) {
        float f3;
        float f2;
        float f1;
        androidx.compose.foundation.text.input.l l0 = textFieldSelectionState0.a.getVisualText();
        if(h0.getCollapsed-impl(l0.getSelection-d9O1mEE())) {
            l l1 = textFieldSelectionState0.getCursorRect();
            N n0 = textFieldSelectionState0.d();
            return n0 == null ? m.Rect-tz77jQw(i.Companion.getZero-F1C5BW0(), l1.getSize-NH-jbRc()) : m.Rect-tz77jQw(n0.localToRoot-MK-Hz9U(l1.getTopLeft-F1C5BW0()), l1.getSize-NH-jbRc());
        }
        N n1 = textFieldSelectionState0.d();
        long v = n1 == null ? i.Companion.getZero-F1C5BW0() : n1.localToRoot-MK-Hz9U(textFieldSelectionState0.c(true));
        N n2 = textFieldSelectionState0.d();
        long v1 = n2 == null ? i.Companion.getZero-F1C5BW0() : n2.localToRoot-MK-Hz9U(textFieldSelectionState0.c(false));
        N n3 = textFieldSelectionState0.d();
        TextLayoutState textLayoutState0 = textFieldSelectionState0.b;
        float f = 0.0f;
        if(n3 == null) {
            f2 = 0.0f;
        }
        else {
            a0 a00 = textLayoutState0.getLayoutResult();
            if(a00 == null) {
                f1 = 0.0f;
            }
            else {
                l l2 = a00.getCursorRect(h0.getStart-impl(l0.getSelection-d9O1mEE()));
                f1 = l2 == null ? 0.0f : l2.getTop();
            }
            f2 = i.getY-impl(n3.localToRoot-MK-Hz9U(j.Offset(0.0f, f1)));
        }
        N n4 = textFieldSelectionState0.d();
        if(n4 != null) {
            a0 a01 = textLayoutState0.getLayoutResult();
            if(a01 == null) {
                f3 = 0.0f;
            }
            else {
                l l3 = a01.getCursorRect(h0.getEnd-impl(l0.getSelection-d9O1mEE()));
                f3 = l3 == null ? 0.0f : l3.getTop();
            }
            f = i.getY-impl(n4.localToRoot-MK-Hz9U(j.Offset(0.0f, f3)));
        }
        return new l(Math.min(i.getX-impl(v), i.getX-impl(v1)), Math.min(f2, f), Math.max(i.getX-impl(v), i.getX-impl(v1)), Math.max(i.getY-impl(v), i.getY-impl(v1)));
    }

    public static final a access$getHapticFeedBack$p(TextFieldSelectionState textFieldSelectionState0) {
        return textFieldSelectionState0.h;
    }

    public static final N access$getTextLayoutCoordinates(TextFieldSelectionState textFieldSelectionState0) {
        return textFieldSelectionState0.d();
    }

    public static final TextToolbarState access$getTextToolbarState(TextFieldSelectionState textFieldSelectionState0) {
        return (TextToolbarState)textFieldSelectionState0.r.getValue();
    }

    public static final void access$markStartContentVisibleOffset(TextFieldSelectionState textFieldSelectionState0) {
        N n0 = textFieldSelectionState0.d();
        i i0 = i.box-impl((n0 == null ? i.Companion.getUnspecified-F1C5BW0() : O.positionInWindow(n0)));
        textFieldSelectionState0.m.setValue(i0);
    }

    public static final Object access$observeTextChanges(TextFieldSelectionState textFieldSelectionState0, d d0) {
        textFieldSelectionState0.getClass();
        Object object0 = kotlinx.coroutines.flow.j.drop(kotlinx.coroutines.flow.j.distinctUntilChanged(N1.snapshotFlow(new TextFieldSelectionState.observeTextChanges.2(textFieldSelectionState0)), TextFieldSelectionState.observeTextChanges.3.INSTANCE), 1).collect(new androidx.compose.foundation.text.input.internal.selection.m(textFieldSelectionState0), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final Object access$observeTextToolbarVisibility(TextFieldSelectionState textFieldSelectionState0, d d0) {
        textFieldSelectionState0.getClass();
        Object object0 = N1.snapshotFlow(new TextFieldSelectionState.observeTextToolbarVisibility.2(textFieldSelectionState0)).collect(new n(textFieldSelectionState0), d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public static final boolean access$placeCursorAtNearestOffset-k-4lQ0M(TextFieldSelectionState textFieldSelectionState0, long v) {
        int v4;
        IndexTransformationType indexTransformationType0;
        a0 a00 = textFieldSelectionState0.b.getLayoutResult();
        if(a00 != null) {
            int v1 = a00.getOffsetForPosition-k-4lQ0M(v);
            if(v1 != -1) {
                TransformedTextFieldState transformedTextFieldState0 = textFieldSelectionState0.a;
                long v2 = transformedTextFieldState0.mapFromTransformed--jx7JFs(v1);
                long v3 = transformedTextFieldState0.mapToTransformed-GEjPoXI(v2);
                if(h0.getCollapsed-impl(v2) && h0.getCollapsed-impl(v3)) {
                    indexTransformationType0 = IndexTransformationType.Untransformed;
                }
                else if(h0.getCollapsed-impl(v2) || h0.getCollapsed-impl(v3)) {
                    indexTransformationType0 = !h0.getCollapsed-impl(v2) || h0.getCollapsed-impl(v3) ? IndexTransformationType.Deletion : IndexTransformationType.Insertion;
                }
                else {
                    indexTransformationType0 = IndexTransformationType.Replacement;
                }
                Object object0 = null;
                switch(androidx.compose.foundation.text.input.internal.selection.l.$EnumSwitchMapping$0[indexTransformationType0.ordinal()]) {
                    case 1: {
                        v4 = h0.getStart-impl(v2);
                        break;
                    }
                    case 2: {
                        v4 = h0.getStart-impl(v2);
                        break;
                    }
                    case 3: {
                        object0 = androidx.compose.foundation.text.input.internal.a0.findClosestRect-9KIMszo(v, a00.getCursorRect(h0.getStart-impl(v3)), a00.getCursorRect(h0.getEnd-impl(v3))) >= 0 ? new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.End) : new androidx.compose.foundation.text.input.internal.h0(WedgeAffinity.Start);
                        v4 = h0.getStart-impl(v2);
                        break;
                    }
                    case 4: {
                        v4 = androidx.compose.foundation.text.input.internal.a0.findClosestRect-9KIMszo(v, a00.getCursorRect(h0.getStart-impl(v3)), a00.getCursorRect(h0.getEnd-impl(v3))) >= 0 ? h0.getEnd-impl(v2) : h0.getStart-impl(v2);
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                long v5 = i0.TextRange(v4);
                if(!h0.equals-impl0(v5, transformedTextFieldState0.getUntransformedText().getSelection-d9O1mEE()) || object0 != null && !A.areEqual(object0, transformedTextFieldState0.getSelectionWedgeAffinity())) {
                    transformedTextFieldState0.selectUntransformedCharsIn-5zc-tL8(v5);
                    if(object0 != null) {
                        transformedTextFieldState0.setSelectionWedgeAffinity(((androidx.compose.foundation.text.input.internal.h0)object0));
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static final void access$setPreviousRawDragOffset$p(TextFieldSelectionState textFieldSelectionState0, int v) {
        textFieldSelectionState0.t = v;
    }

    public static final void access$setShowCursorHandle(TextFieldSelectionState textFieldSelectionState0, boolean z) {
        textFieldSelectionState0.q.setValue(Boolean.valueOf(z));
    }

    public static final void access$setTextToolbarState(TextFieldSelectionState textFieldSelectionState0, TextToolbarState textToolbarState0) {
        textFieldSelectionState0.r.setValue(textToolbarState0);
    }

    public static final void access$showTextToolbar(TextFieldSelectionState textFieldSelectionState0, l l0) {
        s1 s10 = textFieldSelectionState0.i;
        if(s10 != null) {
            s10.showMenu(l0, (textFieldSelectionState0.canCopy() ? new TextFieldSelectionState.showTextToolbar..inlined.menuItem.1(textFieldSelectionState0, TextToolbarState.None, textFieldSelectionState0) : null), (textFieldSelectionState0.canPaste() ? new TextFieldSelectionState.showTextToolbar..inlined.menuItem.2(textFieldSelectionState0, TextToolbarState.None, textFieldSelectionState0) : null), (textFieldSelectionState0.canCut() ? new TextFieldSelectionState.showTextToolbar..inlined.menuItem.3(textFieldSelectionState0, TextToolbarState.None, textFieldSelectionState0) : null), (textFieldSelectionState0.canSelectAll() ? new TextFieldSelectionState.showTextToolbar..inlined.menuItem.4(textFieldSelectionState0, TextToolbarState.Selection, textFieldSelectionState0) : null));
        }
    }

    public static final long access$updateSelection-SsL-Rf8(TextFieldSelectionState textFieldSelectionState0, androidx.compose.foundation.text.input.l l0, int v, int v1, boolean z, t t0, boolean z1, boolean z2) {
        return textFieldSelectionState0.f(l0, v, v1, z, t0, z1, z2);
    }

    public static final void b(Ref.LongRef ref$LongRef0, TextFieldSelectionState textFieldSelectionState0, Ref.LongRef ref$LongRef1) {
        if(j.isSpecified-k-4lQ0M(ref$LongRef0.element)) {
            textFieldSelectionState0.clearHandleDragging();
            ref$LongRef0.element = i.Companion.getUnspecified-F1C5BW0();
            ref$LongRef1.element = i.Companion.getZero-F1C5BW0();
            textFieldSelectionState0.t = -1;
        }
    }

    public final long c(boolean z) {
        a0 a00 = this.b.getLayoutResult();
        if(a00 == null) {
            return i.Companion.getZero-F1C5BW0();
        }
        long v = this.a.getVisualText().getSelection-d9O1mEE();
        return z ? Y.getSelectionHandleCoordinates(a00, h0.getStart-impl(v), true, h0.getReversed-impl(v)) : Y.getSelectionHandleCoordinates(a00, h0.getEnd-impl(v), false, h0.getReversed-impl(v));
    }

    // 去混淆评级： 低(20)
    public final boolean canCopy() {
        return !h0.getCollapsed-impl(this.a.getVisualText().getSelection-d9O1mEE()) && !this.g;
    }

    // 去混淆评级： 低(40)
    public final boolean canCut() {
        return !h0.getCollapsed-impl(this.a.getVisualText().getSelection-d9O1mEE()) && this.d && !this.e && !this.g;
    }

    public final boolean canPaste() {
        v0 v00 = null;
        if(!this.d || this.e) {
            return false;
        }
        if(this.j != null && ((q)this.j).hasText()) {
            return true;
        }
        if((this.l == null ? null : ((androidx.compose.foundation.content.internal.e)this.l.invoke())) != null) {
            x0 x00 = this.j;
            if(x00 != null) {
                v00 = ((q)x00).getClip();
            }
            return v00 != null;
        }
        return false;
    }

    public final boolean canSelectAll() {
        return h0.getLength-impl(this.a.getVisualText().getSelection-d9O1mEE()) != this.a.getVisualText().length();
    }

    public final void clearHandleDragging() {
        this.setDraggingHandle(null);
        i i0 = i.box-impl(i.Companion.getUnspecified-F1C5BW0());
        this.n.setValue(i0);
        i i1 = i.box-impl(i.Companion.getUnspecified-F1C5BW0());
        this.m.setValue(i1);
    }

    public final void copy(boolean z) {
        TransformedTextFieldState transformedTextFieldState0 = this.a;
        androidx.compose.foundation.text.input.l l0 = transformedTextFieldState0.getVisualText();
        if(h0.getCollapsed-impl(l0.getSelection-d9O1mEE())) {
            return;
        }
        x0 x00 = this.j;
        if(x00 != null) {
            ((q)x00).setText(new androidx.compose.ui.text.i(androidx.compose.foundation.text.input.m.getSelectedText(l0).toString(), null, null, 6, null));
        }
        if(!z) {
            return;
        }
        transformedTextFieldState0.collapseSelectionToMax();
    }

    public static void copy$default(TextFieldSelectionState textFieldSelectionState0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        textFieldSelectionState0.copy(z);
    }

    public final Object cursorHandleGestures(H h0, d d0) {
        Object object0 = W.coroutineScope(new p(h0, null) {
            final H $this_cursorHandleGestures;
            private Object L$0;
            int label;

            {
                TextFieldSelectionState.this = textFieldSelectionState0;
                this.$this_cursorHandleGestures = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2(TextFieldSelectionState.this, this.$this_cursorHandleGestures, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.1 textFieldSelectionState$cursorHandleGestures$2$10 = new p(this.$this_cursorHandleGestures, null) {
                    final H $this_cursorHandleGestures;
                    int label;

                    {
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        this.$this_cursorHandleGestures = h0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.1(TextFieldSelectionState.this, this.$this_cursorHandleGestures, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return TextFieldSelectionState.this.detectTouchMode(this.$this_cursorHandleGestures, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$cursorHandleGestures$2$10, 1, null);
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.2 textFieldSelectionState$cursorHandleGestures$2$20 = new p(this.$this_cursorHandleGestures, null) {
                    final H $this_cursorHandleGestures;
                    int label;

                    {
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        this.$this_cursorHandleGestures = h0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.2(TextFieldSelectionState.this, this.$this_cursorHandleGestures, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return TextFieldSelectionState.access$detectCursorHandleDragGestures(TextFieldSelectionState.this, this.$this_cursorHandleGestures, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$cursorHandleGestures$2$20, 1, null);
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3 textFieldSelectionState$cursorHandleGestures$2$30 = new p(TextFieldSelectionState.this, null) {
                    final H $this_cursorHandleGestures;
                    int label;

                    {
                        this.$this_cursorHandleGestures = h0;
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3(this.$this_cursorHandleGestures, TextFieldSelectionState.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.cursorHandleGestures.2.3.1 textFieldSelectionState$cursorHandleGestures$2$3$10 = new U7.l() {
                                    {
                                        TextFieldSelectionState.this = textFieldSelectionState0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                                        return L.INSTANCE;
                                    }

                                    public final void invoke-k-4lQ0M(long v) {
                                        TextToolbarState textToolbarState0 = TextFieldSelectionState.access$getTextToolbarState(TextFieldSelectionState.this);
                                        TextFieldSelectionState.access$setTextToolbarState(TextFieldSelectionState.this, (textToolbarState0 == TextToolbarState.Cursor ? TextToolbarState.None : TextToolbarState.Cursor));
                                    }
                                };
                                this.label = 1;
                                return TapGestureDetectorKt.detectTapGestures$default(this.$this_cursorHandleGestures, null, null, null, textFieldSelectionState$cursorHandleGestures$2$3$10, this, 7, null) == object1 ? object1 : L.INSTANCE;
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
                return kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$cursorHandleGestures$2$30, 1, null);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void cut() {
        TransformedTextFieldState transformedTextFieldState0 = this.a;
        androidx.compose.foundation.text.input.l l0 = transformedTextFieldState0.getVisualText();
        if(h0.getCollapsed-impl(l0.getSelection-d9O1mEE())) {
            return;
        }
        x0 x00 = this.j;
        if(x00 != null) {
            ((q)x00).setText(new androidx.compose.ui.text.i(androidx.compose.foundation.text.input.m.getSelectedText(l0).toString(), null, null, 6, null));
        }
        transformedTextFieldState0.deleteSelectedText();
    }

    public final N d() {
        N n0 = this.b.getTextLayoutNodeCoordinates();
        return n0 != null && n0.isAttached() ? n0 : null;
    }

    public final void deselect() {
        TransformedTextFieldState transformedTextFieldState0 = this.a;
        if(!h0.getCollapsed-impl(transformedTextFieldState0.getVisualText().getSelection-d9O1mEE())) {
            transformedTextFieldState0.collapseSelectionToEnd();
        }
        this.q.setValue(Boolean.FALSE);
        this.updateTextToolbarState(TextToolbarState.None);
    }

    public final Object detectTextFieldTapGestures(H h0, o o0, U7.a a0, U7.a a1, d d0) {
        Object object0 = TapGestureDetectorKt.detectTapAndPress(h0, new U7.q(this, null) {
            final o $interactionSource;
            long J$0;
            private Object L$0;
            int label;

            {
                this.$interactionSource = o0;
                TextFieldSelectionState.this = textFieldSelectionState0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke-d-4ec7I(((androidx.compose.foundation.gestures.H)object0), ((i)object1).unbox-impl(), ((d)object2));
            }

            public final Object invoke-d-4ec7I(androidx.compose.foundation.gestures.H h0, long v, d d0) {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2 textFieldSelectionState$detectTextFieldTapGestures$20 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2(this.$interactionSource, TextFieldSelectionState.this, d0);
                textFieldSelectionState$detectTextFieldTapGestures$20.L$0 = h0;
                textFieldSelectionState$detectTextFieldTapGestures$20.J$0 = v;
                return textFieldSelectionState$detectTextFieldTapGestures$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.H h0 = (androidx.compose.foundation.gestures.H)this.L$0;
                        long v = this.J$0;
                        o o0 = this.$interactionSource;
                        if(o0 != null) {
                            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1.1 textFieldSelectionState$detectTextFieldTapGestures$2$1$10 = new p(TextFieldSelectionState.this, v, o0, null) {
                                final androidx.compose.foundation.gestures.H $$this$detectTapAndPress;
                                final o $interactionSource;
                                final long $offset;
                                private Object L$0;
                                int label;

                                {
                                    this.$$this$detectTapAndPress = h0;
                                    TextFieldSelectionState.this = textFieldSelectionState0;
                                    this.$offset = v;
                                    this.$interactionSource = o0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    d d1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1.1(this.$$this$detectTapAndPress, TextFieldSelectionState.this, this.$offset, this.$interactionSource, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            kotlinx.coroutines.l.launch$default(((V)this.L$0), null, null, new p(this.$offset, this.$interactionSource, null) {
                                                final o $interactionSource;
                                                final long $offset;
                                                Object L$0;
                                                int label;

                                                {
                                                    TextFieldSelectionState.this = textFieldSelectionState0;
                                                    this.$offset = v;
                                                    this.$interactionSource = o0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final d create(Object object0, d d0) {
                                                    return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1.1.1(TextFieldSelectionState.this, this.$offset, this.$interactionSource, d0);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((V)object0), ((d)object1));
                                                }

                                                public final Object invoke(V v0, d d0) {
                                                    return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    r r2;
                                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            kotlin.r.throwOnFailure(object0);
                                                            r r0 = TextFieldSelectionState.this.u;
                                                            if(r0 != null) {
                                                                TextFieldSelectionState textFieldSelectionState0 = TextFieldSelectionState.this;
                                                                androidx.compose.foundation.interaction.q q0 = new androidx.compose.foundation.interaction.q(r0);
                                                                this.L$0 = textFieldSelectionState0;
                                                                this.label = 1;
                                                                if(this.$interactionSource.emit(q0, this) == object1) {
                                                                    return object1;
                                                                }
                                                                textFieldSelectionState0.u = null;
                                                            }
                                                            goto label_17;
                                                        }
                                                        case 1: {
                                                            TextFieldSelectionState textFieldSelectionState1 = (TextFieldSelectionState)this.L$0;
                                                            kotlin.r.throwOnFailure(object0);
                                                            textFieldSelectionState1.u = null;
                                                        label_17:
                                                            r r1 = new r(this.$offset, null);
                                                            this.L$0 = r1;
                                                            this.label = 2;
                                                            if(this.$interactionSource.emit(r1, this) == object1) {
                                                                return object1;
                                                            }
                                                            r2 = r1;
                                                            break;
                                                        }
                                                        case 2: {
                                                            r2 = (r)this.L$0;
                                                            kotlin.r.throwOnFailure(object0);
                                                            break;
                                                        }
                                                        default: {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                    }
                                                    TextFieldSelectionState.this.u = r2;
                                                    return L.INSTANCE;
                                                }
                                            }, 3, null);
                                            this.label = 1;
                                            object0 = ((PressGestureScopeImpl)this.$$this$detectTapAndPress).tryAwaitRelease(this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                            goto label_10;
                                        }
                                        case 1: {
                                            kotlin.r.throwOnFailure(object0);
                                        label_10:
                                            boolean z = ((Boolean)object0).booleanValue();
                                            r r0 = TextFieldSelectionState.this.u;
                                            if(r0 != null) {
                                                o o0 = this.$interactionSource;
                                                s s0 = z ? new s(r0) : new androidx.compose.foundation.interaction.q(r0);
                                                this.label = 2;
                                                if(o0.emit(s0, this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            break;
                                        }
                                        case 2: {
                                            kotlin.r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    TextFieldSelectionState.this.u = null;
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            if(W.coroutineScope(textFieldSelectionState$detectTextFieldTapGestures$2$1$10, this) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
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
        }, new U7.l(this, a1) {
            final U7.a $requestFocus;
            final U7.a $showKeyboard;

            {
                this.$requestFocus = a0;
                TextFieldSelectionState.this = textFieldSelectionState0;
                this.$showKeyboard = a1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke-k-4lQ0M(((i)object0).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-k-4lQ0M(long v) {
                this.$requestFocus.invoke();
                if(TextFieldSelectionState.this.d && TextFieldSelectionState.this.isFocused()) {
                    if(!TextFieldSelectionState.this.e) {
                        this.$showKeyboard.invoke();
                        if(TextFieldSelectionState.this.a.getVisualText().length() > 0) {
                            TextFieldSelectionState.access$setShowCursorHandle(TextFieldSelectionState.this, true);
                        }
                    }
                    TextFieldSelectionState.this.updateTextToolbarState(TextToolbarState.None);
                    long v1 = TextFieldSelectionState.this.b.coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release(v);
                    long v2 = C0.fromDecorationToTextLayout-Uv8p0NA(TextFieldSelectionState.this.b, v1);
                    TextFieldSelectionState.access$placeCursorAtNearestOffset-k-4lQ0M(TextFieldSelectionState.this, v2);
                }

                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1 extends Lambda implements U7.a {
                    public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1 INSTANCE;

                    static {
                        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1.INSTANCE = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1();
                    }

                    public androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTextFieldTapGestures.3.1() {
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return "onTapTextField";
                    }

                    public final String invoke() [...] // Inlined contents
                }

            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object detectTouchMode(H h0, d d0) {
        Object object0 = h0.awaitPointerEventScope(new p(null) {
            private Object L$0;
            int label;

            {
                TextFieldSelectionState.this = textFieldSelectionState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTouchMode.2(TextFieldSelectionState.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(c c0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.detectTouchMode.2)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((c)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                c c1;
                c c0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        c0 = (c)this.L$0;
                        goto label_11;
                    }
                    case 1: {
                        c1 = (c)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    boolean z = SelectionGesturesKt.isPrecisePointer(((androidx.compose.ui.input.pointer.m)object0));
                    TextFieldSelectionState.this.setInTouchMode(!z);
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
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void dispose() {
        this.e();
        this.i = null;
        this.j = null;
        this.h = null;
    }

    public final void e() {
        if((this.i == null ? null : this.i.getStatus()) == TextToolbarStatus.Shown) {
            s1 s10 = this.i;
            if(s10 != null) {
                s10.hide();
            }
        }
    }

    public final long f(androidx.compose.foundation.text.input.l l0, int v, int v1, boolean z, t t0, boolean z1, boolean z2) {
        long v2;
        h0 h00 = h0.box-impl(l0.getSelection-d9O1mEE());
        if(z2 || !z1 && h0.getCollapsed-impl(h00.unbox-impl())) {
            h00 = null;
        }
        a0 a00 = this.b.getLayoutResult();
        boolean z3 = false;
        if(a00 == null) {
            v2 = h0.Companion.getZero-d9O1mEE();
        }
        else if(h00 != null || !A.areEqual(t0, t.Companion.getCharacter())) {
            z z4 = SelectionLayoutKt.getTextFieldSelectionLayout-RcvT-LA(a00, v, v1, this.t, (h00 == null ? h0.Companion.getZero-d9O1mEE() : h00.unbox-impl()), h00 == null, z);
            if(h00 == null || z4.shouldRecomputeSelection(this.s)) {
                v2 = t0.adjust(z4).toTextRange-d9O1mEE();
                this.s = z4;
                this.t = z ? v : v1;
            }
            else {
                v2 = h00.unbox-impl();
            }
        }
        else {
            v2 = i0.TextRange(v, v1);
        }
        if(h0.equals-impl0(v2, l0.getSelection-d9O1mEE())) {
            return v2;
        }
        if(h0.getReversed-impl(v2) != h0.getReversed-impl(l0.getSelection-d9O1mEE()) && h0.equals-impl0(i0.TextRange(h0.getEnd-impl(v2), h0.getStart-impl(v2)), l0.getSelection-d9O1mEE())) {
            z3 = true;
        }
        if(this.isInTouchMode() && !z3) {
            a a0 = this.h;
            if(a0 != null) {
                ((R.d)a0).performHapticFeedback-CdsT49E(R.c.Companion.getTextHandleMove-5zf0vsI());
            }
        }
        return v2;
    }

    public final androidx.compose.foundation.text.input.internal.selection.e getCursorHandleState$foundation_release(boolean z) {
        boolean z4;
        long v;
        androidx.compose.foundation.text.input.l l0 = this.a.getVisualText();
        boolean z1 = ((Boolean)this.q.getValue()).booleanValue();
        boolean z2 = true;
        boolean z3 = this.getDirectDragGestureInitiator() == TextFieldSelectionState.InputType.None;
        Handle handle0 = this.getDraggingHandle();
        if(!z1 || !z3 || !h0.getCollapsed-impl(l0.getSelection-d9O1mEE()) || !l0.shouldShowSelection() || l0.length() <= 0) {
            z2 = false;
        }
        else if(handle0 != Handle.Cursor) {
            k k0 = androidx.compose.runtime.snapshots.l.Companion;
            androidx.compose.runtime.snapshots.l l1 = k0.getCurrentThreadSnapshot();
            U7.l l2 = l1 == null ? null : l1.getReadObserver();
            androidx.compose.runtime.snapshots.l l3 = k0.makeCurrentNonObservable(l1);
            try {
                v = this.getCursorRect().getBottomCenter-F1C5BW0();
            }
            catch(Throwable throwable0) {
                k0.restoreNonObservable(l1, l3, l2);
                throw throwable0;
            }
            k0.restoreNonObservable(l1, l3, l2);
            N n0 = this.d();
            if(n0 == null) {
                z4 = false;
            }
            else {
                l l4 = G.visibleBounds(n0);
                z4 = l4 == null ? false : G.containsInclusive-Uv8p0NA(l4, v);
            }
            if(!z4) {
                z2 = false;
            }
        }
        if(!z2) {
            return androidx.compose.foundation.text.input.internal.selection.e.Companion.getHidden();
        }
        return z ? new androidx.compose.foundation.text.input.internal.selection.e(true, this.getCursorRect().getBottomCenter-F1C5BW0(), ResolvedTextDirection.Ltr, false, null) : new androidx.compose.foundation.text.input.internal.selection.e(true, i.Companion.getUnspecified-F1C5BW0(), ResolvedTextDirection.Ltr, false, null);
    }

    public final l getCursorRect() {
        a0 a00 = this.b.getLayoutResult();
        if(a00 == null) {
            return l.Companion.getZero();
        }
        androidx.compose.foundation.text.input.l l0 = this.a.getVisualText();
        if(!h0.getCollapsed-impl(l0.getSelection-d9O1mEE())) {
            return l.Companion.getZero();
        }
        l l1 = a00.getCursorRect(h0.getStart-impl(l0.getSelection-d9O1mEE()));
        float f = this.c.toPx-0680j_4(TextFieldCursorKt.getDefaultCursorThickness());
        float f1 = B.coerceAtLeast(B.coerceAtMost((a00.getLayoutInput().getLayoutDirection() == LayoutDirection.Ltr ? f / 2.0f + l1.getLeft() : l1.getRight() - f / 2.0f), ((float)g0.A.getWidth-impl(a00.getSize-YbymL2g())) - f / 2.0f), f / 2.0f);
        return new l(f1 - f / 2.0f, l1.getTop(), f1 + f / 2.0f, l1.getBottom());
    }

    public final TextFieldSelectionState.InputType getDirectDragGestureInitiator() {
        return (TextFieldSelectionState.InputType)this.p.getValue();
    }

    public final Handle getDraggingHandle() {
        return (Handle)this.o.getValue();
    }

    public final long getHandleDragPosition-F1C5BW0() {
        D0 d00 = this.n;
        if(j.isUnspecified-k-4lQ0M(((i)d00.getValue()).unbox-impl())) {
            return i.Companion.getUnspecified-F1C5BW0();
        }
        D0 d01 = this.m;
        if(j.isUnspecified-k-4lQ0M(((i)d01.getValue()).unbox-impl())) {
            long v = ((i)d00.getValue()).unbox-impl();
            return C0.fromDecorationToTextLayout-Uv8p0NA(this.b, v);
        }
        long v1 = ((i)d00.getValue()).unbox-impl();
        long v2 = ((i)d01.getValue()).unbox-impl();
        N n0 = this.d();
        return n0 == null ? i.plus-MK-Hz9U(v1, i.minus-MK-Hz9U(v2, i.Companion.getUnspecified-F1C5BW0())) : i.plus-MK-Hz9U(v1, i.minus-MK-Hz9U(v2, O.positionInWindow(n0)));
    }

    public final U7.a getReceiveContentConfiguration() {
        return this.l;
    }

    public final androidx.compose.foundation.text.input.internal.selection.e getSelectionHandleState$foundation_release(boolean z, boolean z1) {
        boolean z3;
        boolean z2;
        Handle handle0 = z ? Handle.SelectionStart : Handle.SelectionEnd;
        a0 a00 = this.b.getLayoutResult();
        if(a00 == null) {
            return androidx.compose.foundation.text.input.internal.selection.e.Companion.getHidden();
        }
        TransformedTextFieldState transformedTextFieldState0 = this.a;
        long v = transformedTextFieldState0.getVisualText().getSelection-d9O1mEE();
        if(h0.getCollapsed-impl(v)) {
            return androidx.compose.foundation.text.input.internal.selection.e.Companion.getHidden();
        }
        long v1 = this.c(z);
        if(this.getDirectDragGestureInitiator() != TextFieldSelectionState.InputType.None) {
            z3 = false;
        }
        else if(this.getDraggingHandle() != handle0) {
            N n0 = this.d();
            if(n0 == null) {
                z2 = false;
            }
            else {
                l l0 = G.visibleBounds(n0);
                z2 = l0 == null ? false : G.containsInclusive-Uv8p0NA(l0, v1);
            }
            z3 = z2;
        }
        else {
            z3 = true;
        }
        if(!z3) {
            return androidx.compose.foundation.text.input.internal.selection.e.Companion.getHidden();
        }
        if(!transformedTextFieldState0.getVisualText().shouldShowSelection()) {
            return androidx.compose.foundation.text.input.internal.selection.e.Companion.getHidden();
        }
        ResolvedTextDirection resolvedTextDirection0 = a00.getBidiRunDirection((z ? h0.getStart-impl(v) : Math.max(h0.getEnd-impl(v) - 1, 0)));
        boolean z4 = h0.getReversed-impl(v);
        if(z1) {
            N n1 = this.d();
            if(n1 != null) {
                l l1 = G.visibleBounds(n1);
                if(l1 != null) {
                    v1 = C0.coerceIn-3MmeM6k(v1, l1);
                }
            }
            return new androidx.compose.foundation.text.input.internal.selection.e(true, v1, resolvedTextDirection0, z4, null);
        }
        return new androidx.compose.foundation.text.input.internal.selection.e(true, i.Companion.getUnspecified-F1C5BW0(), resolvedTextDirection0, z4, null);
    }

    public final boolean isFocused() {
        return this.f;
    }

    public final boolean isInTouchMode() {
        return ((Boolean)this.k.getValue()).booleanValue();
    }

    public final Object observeChanges(d d0) {
        TextFieldSelectionState textFieldSelectionState0;
        androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.1 textFieldSelectionState$observeChanges$10;
        if(d0 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.1) {
            textFieldSelectionState$observeChanges$10 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.1)d0;
            int v = textFieldSelectionState$observeChanges$10.label;
            if((v & 0x80000000) == 0) {
                textFieldSelectionState$observeChanges$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TextFieldSelectionState.this.observeChanges(this);
                    }
                };
            }
            else {
                textFieldSelectionState$observeChanges$10.label = v ^ 0x80000000;
            }
        }
        else {
            textFieldSelectionState$observeChanges$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    TextFieldSelectionState.this = textFieldSelectionState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TextFieldSelectionState.this.observeChanges(this);
                }
            };
        }
        Object object0 = textFieldSelectionState$observeChanges$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(textFieldSelectionState$observeChanges$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                try {
                    androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2 textFieldSelectionState$observeChanges$20 = new p(null) {
                        private Object L$0;
                        int label;

                        {
                            TextFieldSelectionState.this = textFieldSelectionState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2(TextFieldSelectionState.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            V v0 = (V)this.L$0;
                            kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                int label;

                                {
                                    TextFieldSelectionState.this = textFieldSelectionState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2.1(TextFieldSelectionState.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            this.label = 1;
                                            return TextFieldSelectionState.access$observeTextChanges(TextFieldSelectionState.this, this) == object1 ? object1 : L.INSTANCE;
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
                            }, 3, null);
                            return kotlinx.coroutines.l.launch$default(v0, null, null, new p(null) {
                                int label;

                                {
                                    TextFieldSelectionState.this = textFieldSelectionState0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2.2(TextFieldSelectionState.this, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.observeChanges.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            kotlin.r.throwOnFailure(object0);
                                            this.label = 1;
                                            return TextFieldSelectionState.access$observeTextToolbarVisibility(TextFieldSelectionState.this, this) == object1 ? object1 : L.INSTANCE;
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
                            }, 3, null);
                        }
                    };
                    textFieldSelectionState$observeChanges$10.L$0 = this;
                    textFieldSelectionState$observeChanges$10.label = 1;
                    if(W.coroutineScope(textFieldSelectionState$observeChanges$20, textFieldSelectionState$observeChanges$10) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    textFieldSelectionState0 = this;
                    goto label_29;
                }
                textFieldSelectionState0 = this;
                break;
            }
            case 1: {
                textFieldSelectionState0 = (TextFieldSelectionState)textFieldSelectionState$observeChanges$10.L$0;
                try {
                    kotlin.r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
            label_29:
                textFieldSelectionState0.q.setValue(Boolean.FALSE);
                if(((TextToolbarState)textFieldSelectionState0.r.getValue()) != TextToolbarState.None) {
                    textFieldSelectionState0.e();
                }
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        textFieldSelectionState0.q.setValue(Boolean.FALSE);
        if(((TextToolbarState)textFieldSelectionState0.r.getValue()) != TextToolbarState.None) {
            textFieldSelectionState0.e();
        }
        return L.INSTANCE;
    }

    public final void paste() {
        U7.a a0 = this.l;
        if(a0 != null) {
            androidx.compose.foundation.content.internal.e e0 = (androidx.compose.foundation.content.internal.e)a0.invoke();
            if(e0 != null) {
                x0 x00 = this.j;
                if(x00 != null) {
                    v0 v00 = ((q)x00).getClip();
                    if(v00 != null) {
                        w0 w00 = v00.getClipMetadata();
                        g g0 = ((b)e0.getReceiveContentListener()).onReceive(new g(v00, w00, f.Companion.getClipboard-kB6V9T0(), null, 8, null));
                        if(g0 != null) {
                            v0 v01 = g0.getClipEntry();
                            if(v01 != null) {
                                String s = h.readPlainText(v01);
                                if(s != null) {
                                    TransformedTextFieldState.replaceSelectedText$default(this.a, s, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
                                }
                            }
                        }
                        return;
                    }
                }
                x0 x01 = this.j;
                if(x01 != null) {
                    androidx.compose.ui.text.i i0 = ((q)x01).getText();
                    if(i0 != null) {
                        String s1 = i0.getText();
                        if(s1 != null) {
                            TransformedTextFieldState.replaceSelectedText$default(this.a, s1, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
                        }
                    }
                }
                return;
            }
        }
        x0 x02 = this.j;
        if(x02 != null) {
            androidx.compose.ui.text.i i1 = ((q)x02).getText();
            if(i1 != null) {
                String s2 = i1.getText();
                if(s2 != null) {
                    TransformedTextFieldState.replaceSelectedText$default(this.a, s2, false, TextFieldEditUndoBehavior.NeverMerge, 2, null);
                }
            }
        }
    }

    public final void selectAll() {
        this.a.selectAll();
    }

    public final Object selectionHandleGestures(H h0, boolean z, d d0) {
        Object object0 = W.coroutineScope(new p(h0, z, null) {
            final boolean $isStartHandle;
            final H $this_selectionHandleGestures;
            private Object L$0;
            int label;

            {
                TextFieldSelectionState.this = textFieldSelectionState0;
                this.$this_selectionHandleGestures = h0;
                this.$isStartHandle = z;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2(TextFieldSelectionState.this, this.$this_selectionHandleGestures, this.$isStartHandle, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.1 textFieldSelectionState$selectionHandleGestures$2$10 = new p(this.$this_selectionHandleGestures, null) {
                    final H $this_selectionHandleGestures;
                    int label;

                    {
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        this.$this_selectionHandleGestures = h0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.1(TextFieldSelectionState.this, this.$this_selectionHandleGestures, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return TextFieldSelectionState.this.detectTouchMode(this.$this_selectionHandleGestures, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$selectionHandleGestures$2$10, 1, null);
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2 textFieldSelectionState$selectionHandleGestures$2$20 = new p(TextFieldSelectionState.this, this.$isStartHandle, null) {
                    final boolean $isStartHandle;
                    final H $this_selectionHandleGestures;
                    int label;

                    {
                        this.$this_selectionHandleGestures = h0;
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        this.$isStartHandle = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2(this.$this_selectionHandleGestures, TextFieldSelectionState.this, this.$isStartHandle, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                androidx.compose.foundation.text.input.internal.selection.o o0 = new androidx.compose.foundation.text.input.internal.selection.o(TextFieldSelectionState.this, this.$isStartHandle);
                                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.2.2 textFieldSelectionState$selectionHandleGestures$2$2$20 = new U7.a() {
                                    {
                                        TextFieldSelectionState.this = textFieldSelectionState0;
                                        super(0);
                                    }

                                    @Override  // U7.a
                                    public Object invoke() {
                                        this.invoke();
                                        return L.INSTANCE;
                                    }

                                    public final void invoke() {
                                        TextFieldSelectionState.this.clearHandleDragging();
                                    }
                                };
                                this.label = 1;
                                return PressDownGestureKt.detectPressDownGesture(this.$this_selectionHandleGestures, o0, textFieldSelectionState$selectionHandleGestures$2$2$20, this) == object1 ? object1 : L.INSTANCE;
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
                kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$selectionHandleGestures$2$20, 1, null);
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.3 textFieldSelectionState$selectionHandleGestures$2$30 = new p(this.$this_selectionHandleGestures, this.$isStartHandle, null) {
                    final boolean $isStartHandle;
                    final H $this_selectionHandleGestures;
                    int label;

                    {
                        TextFieldSelectionState.this = textFieldSelectionState0;
                        this.$this_selectionHandleGestures = h0;
                        this.$isStartHandle = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.3(TextFieldSelectionState.this, this.$this_selectionHandleGestures, this.$isStartHandle, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.selectionHandleGestures.2.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                this.label = 1;
                                return TextFieldSelectionState.access$detectSelectionHandleDragGestures(TextFieldSelectionState.this, this.$this_selectionHandleGestures, this.$isStartHandle, this) == object1 ? object1 : L.INSTANCE;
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
                return kotlinx.coroutines.l.launch$default(v0, null, CoroutineStart.UNDISPATCHED, textFieldSelectionState$selectionHandleGestures$2$30, 1, null);
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void setDirectDragGestureInitiator(TextFieldSelectionState.InputType textFieldSelectionState$InputType0) {
        this.p.setValue(textFieldSelectionState$InputType0);
    }

    public final void setDraggingHandle(Handle handle0) {
        this.o.setValue(handle0);
    }

    public final void setFocused(boolean z) {
        this.f = z;
    }

    public final void setInTouchMode(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void setReceiveContentConfiguration(U7.a a0) {
        this.l = a0;
    }

    public final Object textFieldSelectionGestures(H h0, U7.a a0, d d0) {
        Object object0 = SelectionGesturesKt.selectionGesturePointerInputBtf2(h0, new TextFieldSelectionState.TextFieldMouseSelectionObserver(this, a0), new TextFieldSelectionState.TextFieldTextDragObserver(this, a0), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void update(a a0, x0 x00, s1 s10, e e0, boolean z, boolean z1, boolean z2) {
        if(!z) {
            this.e();
        }
        this.h = a0;
        this.j = x00;
        this.i = s10;
        this.c = e0;
        this.d = z;
        this.e = z1;
        this.g = z2;
    }

    public final void updateHandleDragging-Uv8p0NA(Handle handle0, long v) {
        this.setDraggingHandle(handle0);
        i i0 = i.box-impl(v);
        this.n.setValue(i0);
    }

    public final void updateTextToolbarState(TextToolbarState textToolbarState0) {
        this.r.setValue(textToolbarState0);
    }
}

