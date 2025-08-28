package androidx.compose.foundation.text.selection;

import O.i;
import O.j;
import R.a;
import R.c;
import R.d;
import U7.l;
import Z7.B;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.N;
import androidx.compose.foundation.text.P;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.d0;
import androidx.compose.foundation.text.p0;
import androidx.compose.foundation.text.t0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.platform.q;
import androidx.compose.ui.platform.s1;
import androidx.compose.ui.platform.x0;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;
import androidx.compose.ui.text.input.M;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.Z;
import androidx.compose.ui.text.input.k0;
import g0.e;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class TextFieldSelectionManager {
    public static final int $stable = 8;
    public final p0 a;
    public M b;
    public l c;
    public LegacyTextFieldState d;
    public final D0 e;
    public k0 f;
    public x0 g;
    public s1 h;
    public a i;
    public FocusRequester j;
    public final D0 k;
    public final D0 l;
    public long m;
    public Integer n;
    public long o;
    public final D0 p;
    public final D0 q;
    public int r;
    public Y s;
    public z t;
    public final S u;
    public final Q v;

    public TextFieldSelectionManager() {
        this(null, 1, null);
    }

    public TextFieldSelectionManager(p0 p00) {
        super();
        this.a = p00;
        this.b = t0.getValidatingEmptyOffsetMappingIdentity();
        this.c = androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1.INSTANCE;
        this.e = S1.mutableStateOf$default(new Y(null, 0L, null, 7, null), null, 2, null);
        this.f = k0.Companion.getNone();
        this.k = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.l = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.m = i.Companion.getZero-F1C5BW0();
        this.o = i.Companion.getZero-F1C5BW0();
        this.p = S1.mutableStateOf$default(null, null, 2, null);
        this.q = S1.mutableStateOf$default(null, null, 2, null);
        this.r = -1;
        this.s = new Y(null, 0L, null, 7, null);
        this.u = new S(this);
        this.v = new Q(this);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/text/input/Y;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/text/input/Y;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1 extends Lambda implements l {
            public static final androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1 INSTANCE;

            static {
                androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1.INSTANCE = new androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1();
            }

            public androidx.compose.foundation.text.selection.TextFieldSelectionManager.onValueChange.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Y)object0));
                return L.INSTANCE;
            }

            public final void invoke(Y y0) {
            }
        }

    }

    public TextFieldSelectionManager(p0 p00, int v, s s0) {
        if((v & 1) != 0) {
            p00 = null;
        }
        this(p00);
    }

    public static Y a(androidx.compose.ui.text.i i0, long v) {
        return new Y(i0, v, null, 4, null);
    }

    public static final Y access$createTextFieldValue-FDrldGo(TextFieldSelectionManager textFieldSelectionManager0, androidx.compose.ui.text.i i0, long v) {
        textFieldSelectionManager0.getClass();
        return TextFieldSelectionManager.a(i0, v);
    }

    public static final Integer access$getDragBeginOffsetInText$p(TextFieldSelectionManager textFieldSelectionManager0) {
        return textFieldSelectionManager0.n;
    }

    public static final long access$getDragBeginPosition$p(TextFieldSelectionManager textFieldSelectionManager0) {
        return textFieldSelectionManager0.m;
    }

    public static final long access$getDragTotalDistance$p(TextFieldSelectionManager textFieldSelectionManager0) {
        return textFieldSelectionManager0.o;
    }

    public static final void access$setCurrentDragPosition-_kEHs6E(TextFieldSelectionManager textFieldSelectionManager0, i i0) {
        textFieldSelectionManager0.q.setValue(i0);
    }

    public static final void access$setDragBeginOffsetInText$p(TextFieldSelectionManager textFieldSelectionManager0, Integer integer0) {
        textFieldSelectionManager0.n = integer0;
    }

    public static final void access$setDragBeginPosition$p(TextFieldSelectionManager textFieldSelectionManager0, long v) {
        textFieldSelectionManager0.m = v;
    }

    public static final void access$setDragTotalDistance$p(TextFieldSelectionManager textFieldSelectionManager0, long v) {
        textFieldSelectionManager0.o = v;
    }

    public static final void access$setDraggingHandle(TextFieldSelectionManager textFieldSelectionManager0, Handle handle0) {
        textFieldSelectionManager0.p.setValue(handle0);
    }

    public static final void access$setHandleState(TextFieldSelectionManager textFieldSelectionManager0, HandleState handleState0) {
        textFieldSelectionManager0.b(handleState0);
    }

    public static final void access$setPreviousRawDragOffset$p(TextFieldSelectionManager textFieldSelectionManager0, int v) {
        textFieldSelectionManager0.r = v;
    }

    public static final void access$updateFloatingToolbar(TextFieldSelectionManager textFieldSelectionManager0, boolean z) {
        textFieldSelectionManager0.c(z);
    }

    public static final long access$updateSelection-8UEBfa8(TextFieldSelectionManager textFieldSelectionManager0, Y y0, long v, boolean z, boolean z1, t t0, boolean z2) {
        return textFieldSelectionManager0.d(y0, v, z, z1, t0, z2);
    }

    public final void b(HandleState handleState0) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            if(legacyTextFieldState0.getHandleState() == handleState0) {
                legacyTextFieldState0 = null;
            }
            if(legacyTextFieldState0 != null) {
                legacyTextFieldState0.setHandleState(handleState0);
            }
        }
    }

    public final void c(boolean z) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            legacyTextFieldState0.setShowFloatingToolbar(z);
        }
        if(z) {
            this.showSelectionToolbar$foundation_release();
            return;
        }
        this.hideSelectionToolbar$foundation_release();
    }

    public final void clearPreviewHighlight$foundation_release() {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            legacyTextFieldState0.setDeletionPreviewHighlightRange-5zc-tL8(h0.Companion.getZero-d9O1mEE());
        }
        LegacyTextFieldState legacyTextFieldState1 = this.d;
        if(legacyTextFieldState1 != null) {
            legacyTextFieldState1.setSelectionPreviewHighlightRange-5zc-tL8(h0.Companion.getZero-d9O1mEE());
        }
    }

    public final void contextMenuOpenAdjustment-k-4lQ0M(long v) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 != null) {
                int v1 = d0.getOffsetForPosition-3MmeM6k$default(d00, v, false, 2, null);
                if(!h0.contains-impl(this.getValue$foundation_release().getSelection-d9O1mEE(), v1)) {
                    this.r = -1;
                    this.d(this.getValue$foundation_release(), v, true, false, t.Companion.getWord(), false);
                }
            }
        }
    }

    public final void copy$foundation_release(boolean z) {
        if(h0.getCollapsed-impl(this.getValue$foundation_release().getSelection-d9O1mEE())) {
            return;
        }
        x0 x00 = this.g;
        if(x00 != null) {
            ((q)x00).setText(Z.getSelectedText(this.getValue$foundation_release()));
        }
        if(!z) {
            return;
        }
        int v = h0.getMax-impl(this.getValue$foundation_release().getSelection-d9O1mEE());
        Y y0 = TextFieldSelectionManager.a(this.getValue$foundation_release().getAnnotatedString(), i0.TextRange(v, v));
        this.c.invoke(y0);
        this.b(HandleState.None);
    }

    public static void copy$foundation_release$default(TextFieldSelectionManager textFieldSelectionManager0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        textFieldSelectionManager0.copy$foundation_release(z);
    }

    public final P cursorDragObserver$foundation_release() {
        return new O(this);
    }

    public final void cut$foundation_release() {
        if(h0.getCollapsed-impl(this.getValue$foundation_release().getSelection-d9O1mEE())) {
            return;
        }
        x0 x00 = this.g;
        if(x00 != null) {
            ((q)x00).setText(Z.getSelectedText(this.getValue$foundation_release()));
        }
        androidx.compose.ui.text.i i0 = Z.getTextBeforeSelection(this.getValue$foundation_release(), this.getValue$foundation_release().getText().length()).plus(Z.getTextAfterSelection(this.getValue$foundation_release(), this.getValue$foundation_release().getText().length()));
        int v = h0.getMin-impl(this.getValue$foundation_release().getSelection-d9O1mEE());
        Y y0 = TextFieldSelectionManager.a(i0, i0.TextRange(v, v));
        this.c.invoke(y0);
        this.b(HandleState.None);
        p0 p00 = this.a;
        if(p00 != null) {
            p00.forceNextSnapshot();
        }
    }

    public final long d(Y y0, long v, boolean z, boolean z1, t t0, boolean z2) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 != null) {
                long v1 = i0.TextRange(this.b.originalToTransformed(h0.getStart-impl(y0.getSelection-d9O1mEE())), this.b.originalToTransformed(h0.getEnd-impl(y0.getSelection-d9O1mEE())));
                boolean z3 = false;
                int v2 = d00.getOffsetForPosition-3MmeM6k(v, false);
                int v3 = z1 || z ? v2 : h0.getStart-impl(v1);
                int v4 = !z1 || z ? v2 : h0.getEnd-impl(v1);
                z z4 = this.t;
                int v5 = -1;
                if(!z && z4 != null) {
                    int v6 = this.r;
                    if(v6 != -1) {
                        v5 = v6;
                    }
                }
                z z5 = SelectionLayoutKt.getTextFieldSelectionLayout-RcvT-LA(d00.getValue(), v3, v4, v5, v1, z, z1);
                if(!z5.shouldRecomputeSelection(z4)) {
                    return y0.getSelection-d9O1mEE();
                }
                this.t = z5;
                this.r = v2;
                o o0 = t0.adjust(z5);
                long v7 = i0.TextRange(this.b.transformedToOriginal(o0.getStart().getOffset()), this.b.transformedToOriginal(o0.getEnd().getOffset()));
                if(h0.equals-impl0(v7, y0.getSelection-d9O1mEE())) {
                    return y0.getSelection-d9O1mEE();
                }
                if(z2 && y0.getText().length() > 0 && (h0.getReversed-impl(v7) == h0.getReversed-impl(y0.getSelection-d9O1mEE()) || !h0.equals-impl0(i0.TextRange(h0.getEnd-impl(v7), h0.getStart-impl(v7)), y0.getSelection-d9O1mEE())) && (!h0.getCollapsed-impl(v7) || !h0.getCollapsed-impl(y0.getSelection-d9O1mEE()))) {
                    a a0 = this.i;
                    if(a0 != null) {
                        ((d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
                    }
                }
                Y y1 = TextFieldSelectionManager.a(y0.getAnnotatedString(), v7);
                this.c.invoke(y1);
                if(!z2) {
                    this.c(!h0.getCollapsed-impl(v7));
                }
                LegacyTextFieldState legacyTextFieldState1 = this.d;
                if(legacyTextFieldState1 != null) {
                    legacyTextFieldState1.setInTouchMode(z2);
                }
                LegacyTextFieldState legacyTextFieldState2 = this.d;
                if(legacyTextFieldState2 != null) {
                    legacyTextFieldState2.setShowSelectionHandleStart(!h0.getCollapsed-impl(v7) && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this, true));
                }
                LegacyTextFieldState legacyTextFieldState3 = this.d;
                if(legacyTextFieldState3 != null) {
                    legacyTextFieldState3.setShowSelectionHandleEnd(!h0.getCollapsed-impl(v7) && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this, false));
                }
                LegacyTextFieldState legacyTextFieldState4 = this.d;
                if(legacyTextFieldState4 != null) {
                    if(h0.getCollapsed-impl(v7) && TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(this, true)) {
                        z3 = true;
                    }
                    legacyTextFieldState4.setShowCursorHandle(z3);
                }
                return v7;
            }
        }
        return h0.Companion.getZero-d9O1mEE();
    }

    public final void deselect-_kEHs6E$foundation_release(i i0) {
        if(!h0.getCollapsed-impl(this.getValue$foundation_release().getSelection-d9O1mEE())) {
            d0 d00 = this.d == null ? null : this.d.getLayoutResult();
            int v = i0 == null || d00 == null ? h0.getMax-impl(this.getValue$foundation_release().getSelection-d9O1mEE()) : this.b.transformedToOriginal(d0.getOffsetForPosition-3MmeM6k$default(d00, i0.unbox-impl(), false, 2, null));
            Y y0 = Y.copy-3r_uNRQ$default(this.getValue$foundation_release(), null, i0.TextRange(v), null, 5, null);
            this.c.invoke(y0);
        }
        this.b((i0 == null || this.getValue$foundation_release().getText().length() <= 0 ? HandleState.None : HandleState.Cursor));
        this.c(false);
    }

    public static void deselect-_kEHs6E$foundation_release$default(TextFieldSelectionManager textFieldSelectionManager0, i i0, int v, Object object0) {
        if((v & 1) != 0) {
            i0 = null;
        }
        textFieldSelectionManager0.deselect-_kEHs6E$foundation_release(i0);
    }

    public final void enterSelectionMode$foundation_release(boolean z) {
        if(this.d != null && !this.d.getHasFocus()) {
            FocusRequester focusRequester0 = this.j;
            if(focusRequester0 != null) {
                focusRequester0.requestFocus();
            }
        }
        this.s = this.getValue$foundation_release();
        this.c(z);
        this.b(HandleState.Selection);
    }

    public static void enterSelectionMode$foundation_release$default(TextFieldSelectionManager textFieldSelectionManager0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        textFieldSelectionManager0.enterSelectionMode$foundation_release(z);
    }

    public final void exitSelectionMode$foundation_release() {
        this.c(false);
        this.b(HandleState.None);
    }

    public final x0 getClipboardManager$foundation_release() {
        return this.g;
    }

    public final i getCurrentDragPosition-_m7T9-E() {
        return (i)this.q.getValue();
    }

    public final long getCursorPosition-tuRUvjQ$foundation_release(e e0) {
        int v = this.b.originalToTransformed(h0.getStart-impl(this.getValue$foundation_release().getSelection-d9O1mEE()));
        d0 d00 = this.d == null ? null : this.d.getLayoutResult();
        A.checkNotNull(d00);
        a0 a00 = d00.getValue();
        O.l l0 = a00.getCursorRect(B.coerceIn(v, 0, a00.getLayoutInput().getText().length()));
        return j.Offset(e0.toPx-0680j_4(TextFieldCursorKt.getDefaultCursorThickness()) / 2.0f + l0.getLeft(), l0.getBottom());
    }

    public final Handle getDraggingHandle() {
        return (Handle)this.p.getValue();
    }

    public final boolean getEditable() {
        return ((Boolean)this.k.getValue()).booleanValue();
    }

    public final boolean getEnabled() {
        return ((Boolean)this.l.getValue()).booleanValue();
    }

    public final FocusRequester getFocusRequester() {
        return this.j;
    }

    public final long getHandlePosition-tuRUvjQ$foundation_release(boolean z) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            d0 d00 = legacyTextFieldState0.getLayoutResult();
            if(d00 != null) {
                a0 a00 = d00.getValue();
                if(a00 != null) {
                    androidx.compose.ui.text.i i0 = this.getTransformedText$foundation_release();
                    if(i0 == null) {
                        return i.Companion.getUnspecified-F1C5BW0();
                    }
                    if(!A.areEqual(i0.getText(), a00.getLayoutInput().getText().getText())) {
                        return i.Companion.getUnspecified-F1C5BW0();
                    }
                    long v = this.getValue$foundation_release().getSelection-d9O1mEE();
                    return z ? androidx.compose.foundation.text.selection.Y.getSelectionHandleCoordinates(a00, this.b.originalToTransformed(h0.getStart-impl(v)), true, h0.getReversed-impl(this.getValue$foundation_release().getSelection-d9O1mEE())) : androidx.compose.foundation.text.selection.Y.getSelectionHandleCoordinates(a00, this.b.originalToTransformed(h0.getEnd-impl(v)), false, h0.getReversed-impl(this.getValue$foundation_release().getSelection-d9O1mEE()));
                }
            }
        }
        return i.Companion.getUnspecified-F1C5BW0();
    }

    public final a getHapticFeedBack() {
        return this.i;
    }

    public final g getMouseSelectionObserver$foundation_release() {
        return this.v;
    }

    public final M getOffsetMapping$foundation_release() {
        return this.b;
    }

    public final l getOnValueChange$foundation_release() {
        return this.c;
    }

    public final LegacyTextFieldState getState$foundation_release() {
        return this.d;
    }

    public final s1 getTextToolbar() {
        return this.h;
    }

    public final P getTouchSelectionObserver$foundation_release() {
        return this.u;
    }

    public final androidx.compose.ui.text.i getTransformedText$foundation_release() {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            N n0 = legacyTextFieldState0.getTextDelegate();
            return n0 == null ? null : n0.getText();
        }
        return null;
    }

    public final p0 getUndoManager() {
        return this.a;
    }

    public final Y getValue$foundation_release() {
        return (Y)this.e.getValue();
    }

    public final k0 getVisualTransformation$foundation_release() {
        return this.f;
    }

    public final P handleDragObserver$foundation_release(boolean z) {
        return new androidx.compose.foundation.text.selection.P(this, z);
    }

    public final void hideSelectionToolbar$foundation_release() {
        if((this.h == null ? null : this.h.getStatus()) == TextToolbarStatus.Shown) {
            s1 s10 = this.h;
            if(s10 != null) {
                s10.hide();
            }
        }
    }

    public final boolean isTextChanged$foundation_release() {
        return !A.areEqual(this.s.getText(), this.getValue$foundation_release().getText());
    }

    public final void paste$foundation_release() {
        x0 x00 = this.g;
        if(x00 != null) {
            androidx.compose.ui.text.i i0 = ((q)x00).getText();
            if(i0 != null) {
                androidx.compose.ui.text.i i1 = Z.getTextBeforeSelection(this.getValue$foundation_release(), this.getValue$foundation_release().getText().length()).plus(i0).plus(Z.getTextAfterSelection(this.getValue$foundation_release(), this.getValue$foundation_release().getText().length()));
                int v = h0.getMin-impl(this.getValue$foundation_release().getSelection-d9O1mEE());
                int v1 = i0.length();
                Y y0 = TextFieldSelectionManager.a(i1, i0.TextRange(v1 + v, v1 + v));
                this.c.invoke(y0);
                this.b(HandleState.None);
                p0 p00 = this.a;
                if(p00 != null) {
                    p00.forceNextSnapshot();
                }
            }
        }
    }

    public final void selectAll$foundation_release() {
        Y y0 = TextFieldSelectionManager.a(this.getValue$foundation_release().getAnnotatedString(), i0.TextRange(0, this.getValue$foundation_release().getText().length()));
        this.c.invoke(y0);
        this.s = Y.copy-3r_uNRQ$default(this.s, null, y0.getSelection-d9O1mEE(), null, 5, null);
        this.enterSelectionMode$foundation_release(true);
    }

    public final void setClipboardManager$foundation_release(x0 x00) {
        this.g = x00;
    }

    public final void setDeletionPreviewHighlight-5zc-tL8$foundation_release(long v) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            legacyTextFieldState0.setDeletionPreviewHighlightRange-5zc-tL8(v);
        }
        LegacyTextFieldState legacyTextFieldState1 = this.d;
        if(legacyTextFieldState1 != null) {
            legacyTextFieldState1.setSelectionPreviewHighlightRange-5zc-tL8(h0.Companion.getZero-d9O1mEE());
        }
        if(!h0.getCollapsed-impl(v)) {
            this.exitSelectionMode$foundation_release();
        }
    }

    public final void setEditable(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void setEnabled(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void setFocusRequester(FocusRequester focusRequester0) {
        this.j = focusRequester0;
    }

    public final void setHapticFeedBack(a a0) {
        this.i = a0;
    }

    public final void setOffsetMapping$foundation_release(M m0) {
        this.b = m0;
    }

    public final void setOnValueChange$foundation_release(l l0) {
        this.c = l0;
    }

    public final void setSelectionPreviewHighlight-5zc-tL8$foundation_release(long v) {
        LegacyTextFieldState legacyTextFieldState0 = this.d;
        if(legacyTextFieldState0 != null) {
            legacyTextFieldState0.setSelectionPreviewHighlightRange-5zc-tL8(v);
        }
        LegacyTextFieldState legacyTextFieldState1 = this.d;
        if(legacyTextFieldState1 != null) {
            legacyTextFieldState1.setDeletionPreviewHighlightRange-5zc-tL8(h0.Companion.getZero-d9O1mEE());
        }
        if(!h0.getCollapsed-impl(v)) {
            this.exitSelectionMode$foundation_release();
        }
    }

    public final void setState$foundation_release(LegacyTextFieldState legacyTextFieldState0) {
        this.d = legacyTextFieldState0;
    }

    public final void setTextToolbar(s1 s10) {
        this.h = s10;
    }

    public final void setValue$foundation_release(Y y0) {
        this.e.setValue(y0);
    }

    public final void setVisualTransformation$foundation_release(k0 k00) {
        this.f = k00;
    }

    public final void showSelectionToolbar$foundation_release() {
        O.l l2;
        float f3;
        float f2;
        androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.selectAll.1 textFieldSelectionManager$showSelectionToolbar$selectAll$11;
        androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.cut.1 textFieldSelectionManager$showSelectionToolbar$cut$11;
        float f1;
        long v3;
        long v2;
        if(this.getEnabled() && (this.d == null || this.d.isInTouchMode())) {
            boolean z = this.f instanceof androidx.compose.ui.text.input.P;
            LegacyTextFieldState legacyTextFieldState0 = null;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.copy.1 textFieldSelectionManager$showSelectionToolbar$copy$10 = h0.getCollapsed-impl(this.getValue$foundation_release().getSelection-d9O1mEE()) || z ? null : new U7.a() {
                {
                    TextFieldSelectionManager.this = textFieldSelectionManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextFieldSelectionManager.copy$foundation_release$default(TextFieldSelectionManager.this, false, 1, null);
                    TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                }
            };
            androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.cut.1 textFieldSelectionManager$showSelectionToolbar$cut$10 = h0.getCollapsed-impl(this.getValue$foundation_release().getSelection-d9O1mEE()) || !this.getEditable() || z ? null : new U7.a() {
                {
                    TextFieldSelectionManager.this = textFieldSelectionManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextFieldSelectionManager.this.cut$foundation_release();
                    TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                }
            };
            androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.paste.1 textFieldSelectionManager$showSelectionToolbar$paste$10 = !this.getEditable() || (this.g == null || !((q)this.g).hasText()) ? null : new U7.a() {
                {
                    TextFieldSelectionManager.this = textFieldSelectionManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextFieldSelectionManager.this.paste$foundation_release();
                    TextFieldSelectionManager.this.hideSelectionToolbar$foundation_release();
                }
            };
            androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar.selectAll.1 textFieldSelectionManager$showSelectionToolbar$selectAll$10 = h0.getLength-impl(this.getValue$foundation_release().getSelection-d9O1mEE()) == this.getValue$foundation_release().getText().length() ? null : new U7.a() {
                {
                    TextFieldSelectionManager.this = textFieldSelectionManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    TextFieldSelectionManager.this.selectAll$foundation_release();
                }
            };
            s1 s10 = this.h;
            if(s10 != null) {
                LegacyTextFieldState legacyTextFieldState1 = this.d;
                if(legacyTextFieldState1 == null) {
                label_77:
                    textFieldSelectionManager$showSelectionToolbar$cut$11 = textFieldSelectionManager$showSelectionToolbar$cut$10;
                    textFieldSelectionManager$showSelectionToolbar$selectAll$11 = textFieldSelectionManager$showSelectionToolbar$selectAll$10;
                    l2 = O.l.Companion.getZero();
                }
                else {
                    if(!legacyTextFieldState1.isLayoutResultStale()) {
                        legacyTextFieldState0 = legacyTextFieldState1;
                    }
                    if(legacyTextFieldState0 != null) {
                        int v = this.b.originalToTransformed(h0.getStart-impl(this.getValue$foundation_release().getSelection-d9O1mEE()));
                        int v1 = this.b.originalToTransformed(h0.getEnd-impl(this.getValue$foundation_release().getSelection-d9O1mEE()));
                        LegacyTextFieldState legacyTextFieldState2 = this.d;
                        if(legacyTextFieldState2 == null) {
                            v2 = i.Companion.getZero-F1C5BW0();
                        }
                        else {
                            androidx.compose.ui.layout.N n0 = legacyTextFieldState2.getLayoutCoordinates();
                            v2 = n0 == null ? i.Companion.getZero-F1C5BW0() : n0.localToRoot-MK-Hz9U(this.getHandlePosition-tuRUvjQ$foundation_release(true));
                        }
                        LegacyTextFieldState legacyTextFieldState3 = this.d;
                        if(legacyTextFieldState3 == null) {
                            v3 = i.Companion.getZero-F1C5BW0();
                        }
                        else {
                            androidx.compose.ui.layout.N n1 = legacyTextFieldState3.getLayoutCoordinates();
                            v3 = n1 == null ? i.Companion.getZero-F1C5BW0() : n1.localToRoot-MK-Hz9U(this.getHandlePosition-tuRUvjQ$foundation_release(false));
                        }
                        LegacyTextFieldState legacyTextFieldState4 = this.d;
                        float f = 0.0f;
                        if(legacyTextFieldState4 == null) {
                        label_54:
                            textFieldSelectionManager$showSelectionToolbar$cut$11 = textFieldSelectionManager$showSelectionToolbar$cut$10;
                            textFieldSelectionManager$showSelectionToolbar$selectAll$11 = textFieldSelectionManager$showSelectionToolbar$selectAll$10;
                            f2 = 0.0f;
                        }
                        else {
                            androidx.compose.ui.layout.N n2 = legacyTextFieldState4.getLayoutCoordinates();
                            if(n2 != null) {
                                d0 d00 = legacyTextFieldState0.getLayoutResult();
                                if(d00 == null) {
                                label_49:
                                    textFieldSelectionManager$showSelectionToolbar$cut$11 = textFieldSelectionManager$showSelectionToolbar$cut$10;
                                    textFieldSelectionManager$showSelectionToolbar$selectAll$11 = textFieldSelectionManager$showSelectionToolbar$selectAll$10;
                                    f1 = 0.0f;
                                }
                                else {
                                    a0 a00 = d00.getValue();
                                    if(a00 != null) {
                                        O.l l0 = a00.getCursorRect(v);
                                        if(l0 != null) {
                                            f1 = l0.getTop();
                                            textFieldSelectionManager$showSelectionToolbar$cut$11 = textFieldSelectionManager$showSelectionToolbar$cut$10;
                                            textFieldSelectionManager$showSelectionToolbar$selectAll$11 = textFieldSelectionManager$showSelectionToolbar$selectAll$10;
                                            f2 = i.getY-impl(n2.localToRoot-MK-Hz9U(j.Offset(0.0f, f1)));
                                            goto label_57;
                                        }
                                    }
                                    goto label_49;
                                }
                                f2 = i.getY-impl(n2.localToRoot-MK-Hz9U(j.Offset(0.0f, f1)));
                                goto label_57;
                            }
                            goto label_54;
                        }
                    label_57:
                        LegacyTextFieldState legacyTextFieldState5 = this.d;
                        if(legacyTextFieldState5 != null) {
                            androidx.compose.ui.layout.N n3 = legacyTextFieldState5.getLayoutCoordinates();
                            if(n3 != null) {
                                d0 d01 = legacyTextFieldState0.getLayoutResult();
                                if(d01 == null) {
                                    f3 = 0.0f;
                                }
                                else {
                                    a0 a01 = d01.getValue();
                                    if(a01 == null) {
                                        f3 = 0.0f;
                                    }
                                    else {
                                        O.l l1 = a01.getCursorRect(v1);
                                        f3 = l1 == null ? 0.0f : l1.getTop();
                                    }
                                }
                                f = i.getY-impl(n3.localToRoot-MK-Hz9U(j.Offset(0.0f, f3)));
                            }
                        }
                        l2 = new O.l(Math.min(i.getX-impl(v2), i.getX-impl(v3)), Math.min(f2, f), Math.max(i.getX-impl(v2), i.getX-impl(v3)), legacyTextFieldState0.getTextDelegate().getDensity().getDensity() * 25.0f + Math.max(i.getY-impl(v2), i.getY-impl(v3)));
                        s10.showMenu(l2, textFieldSelectionManager$showSelectionToolbar$copy$10, textFieldSelectionManager$showSelectionToolbar$paste$10, textFieldSelectionManager$showSelectionToolbar$cut$11, textFieldSelectionManager$showSelectionToolbar$selectAll$11);
                        return;
                    }
                    goto label_77;
                }
                s10.showMenu(l2, textFieldSelectionManager$showSelectionToolbar$copy$10, textFieldSelectionManager$showSelectionToolbar$paste$10, textFieldSelectionManager$showSelectionToolbar$cut$11, textFieldSelectionManager$showSelectionToolbar$selectAll$11);
            }
        }
    }
}

