package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import O.j;
import R.c;
import R.d;
import U7.a;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.P;
import androidx.compose.foundation.text.input.internal.TextLayoutState;
import androidx.compose.foundation.text.input.l;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.ui.text.h0;

public final class TextFieldSelectionState.TextFieldTextDragObserver implements P {
    public final a a;
    public int b;
    public long c;
    public long d;
    public Handle e;
    public final TextFieldSelectionState f;

    public TextFieldSelectionState.TextFieldTextDragObserver(TextFieldSelectionState textFieldSelectionState0, a a0) {
        this.f = textFieldSelectionState0;
        super();
        this.a = a0;
        this.b = -1;
        this.c = i.Companion.getUnspecified-F1C5BW0();
        this.d = i.Companion.getZero-F1C5BW0();
        this.e = Handle.SelectionEnd;
    }

    public final void a() {
        if(j.isSpecified-k-4lQ0M(this.c)) {
            this.f.clearHandleDragging();
            this.b = -1;
            this.c = i.Companion.getUnspecified-F1C5BW0();
            this.d = i.Companion.getZero-F1C5BW0();
            TextFieldSelectionState.access$setPreviousRawDragOffset$p(this.f, -1);
            this.f.setDirectDragGestureInitiator(TextFieldSelectionState.InputType.None);
            this.a.invoke();
        }
    }

    @Override  // androidx.compose.foundation.text.P
    public void onCancel() {
        this.a();
    }

    @Override  // androidx.compose.foundation.text.P
    public void onDown-k-4lQ0M(long v) {
    }

    @Override  // androidx.compose.foundation.text.P
    public void onDrag-k-4lQ0M(long v) {
        Handle handle0;
        int v6;
        int v5;
        t t0;
        TextFieldSelectionState textFieldSelectionState0 = this.f;
        if(TextFieldSelectionState.access$getEnabled$p(textFieldSelectionState0) && TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).getVisualText().length() != 0) {
            long v1 = i.plus-MK-Hz9U(this.d, v);
            this.d = v1;
            long v2 = i.plus-MK-Hz9U(this.c, v1);
            new a() {
                final long $currentDragPosition;

                {
                    this.$currentDragPosition = v;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final String invoke() {
                    return "Touch.onDrag at " + i.toString-impl(this.$currentDragPosition);
                }
            };
            if(this.b >= 0 || TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).isPositionOnText-k-4lQ0M(v2)) {
                Integer integer0 = this.b >= 0 ? this.b : null;
                int v7 = integer0 == null ? TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).getOffsetForPosition-3MmeM6k(this.c, false) : ((int)integer0);
                int v8 = TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).getOffsetForPosition-3MmeM6k(v2, false);
                if(this.b < 0 && v7 == v8) {
                    return;
                }
                t0 = t.Companion.getWord();
                textFieldSelectionState0.updateTextToolbarState(TextToolbarState.Selection);
                v6 = v8;
                v5 = v7;
            }
            else {
                int v3 = TextLayoutState.getOffsetForPosition-3MmeM6k$default(TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0), this.c, false, 2, null);
                int v4 = TextLayoutState.getOffsetForPosition-3MmeM6k$default(TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0), v2, false, 2, null);
                t0 = v3 == v4 ? t.Companion.getNone() : t.Companion.getWord();
                v5 = v3;
                v6 = v4;
            }
            long v9 = TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).getVisualText().getSelection-d9O1mEE();
            l l0 = TextFieldSelectionState.access$getTextFieldState$p(this.f).getVisualText();
            long v10 = this.f.f(l0, v5, v6, false, t0, false, false);
            if(this.b == -1 && !h0.getCollapsed-impl(v10)) {
                this.b = h0.getStart-impl(v10);
            }
            if(h0.getReversed-impl(v10)) {
                v10 = p.access$reverse-5zc-tL8(v10);
            }
            if(!h0.equals-impl0(v10, v9)) {
                if(h0.getStart-impl(v10) != h0.getStart-impl(v9) && h0.getEnd-impl(v10) == h0.getEnd-impl(v9)) {
                    handle0 = Handle.SelectionStart;
                }
                else if(h0.getStart-impl(v10) != h0.getStart-impl(v9) || h0.getEnd-impl(v10) == h0.getEnd-impl(v9)) {
                    handle0 = ((float)(h0.getEnd-impl(v10) + h0.getStart-impl(v10))) / 2.0f > ((float)(h0.getEnd-impl(v9) + h0.getStart-impl(v9))) / 2.0f ? Handle.SelectionEnd : Handle.SelectionStart;
                }
                else {
                    handle0 = Handle.SelectionEnd;
                }
                this.e = handle0;
            }
            if(h0.getCollapsed-impl(v9) || !h0.getCollapsed-impl(v10)) {
                TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).selectCharsIn-5zc-tL8(v10);
            }
            textFieldSelectionState0.updateHandleDragging-Uv8p0NA(this.e, v2);
        }
    }

    @Override  // androidx.compose.foundation.text.P
    public void onStart-k-4lQ0M(long v) {
        TextFieldSelectionState textFieldSelectionState0 = this.f;
        if(!TextFieldSelectionState.access$getEnabled$p(textFieldSelectionState0)) {
            return;
        }
        new a() {
            final long $startPoint;

            {
                this.$startPoint = v;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                return "Touch.onDragStart after longPress at " + i.toString-impl(this.$startPoint);
            }
        };
        textFieldSelectionState0.updateHandleDragging-Uv8p0NA(this.e, v);
        TextFieldSelectionState.access$setShowCursorHandle(textFieldSelectionState0, false);
        textFieldSelectionState0.setDirectDragGestureInitiator(TextFieldSelectionState.InputType.Touch);
        this.c = v;
        this.d = i.Companion.getZero-F1C5BW0();
        TextFieldSelectionState.access$setPreviousRawDragOffset$p(textFieldSelectionState0, -1);
        if(!TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).isPositionOnText-k-4lQ0M(v)) {
            int v1 = TextLayoutState.getOffsetForPosition-3MmeM6k$default(TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0), v, false, 2, null);
            R.a a0 = TextFieldSelectionState.access$getHapticFeedBack$p(textFieldSelectionState0);
            if(a0 != null) {
                ((d)a0).performHapticFeedback-CdsT49E(c.Companion.getTextHandleMove-5zf0vsI());
            }
            TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).placeCursorBeforeCharAt(v1);
            TextFieldSelectionState.access$setShowCursorHandle(textFieldSelectionState0, true);
            textFieldSelectionState0.updateTextToolbarState(TextToolbarState.Cursor);
            return;
        }
        if(TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).getVisualText().length() == 0) {
            return;
        }
        int v2 = TextLayoutState.getOffsetForPosition-3MmeM6k$default(TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0), v, false, 2, null);
        l l0 = new l(TextFieldSelectionState.access$getTextFieldState$p(this.f).getVisualText(), h0.Companion.getZero-d9O1mEE(), null, null, 12, null);
        long v3 = this.f.f(l0, v2, v2, false, t.Companion.getWord(), false, false);
        TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).selectCharsIn-5zc-tL8(v3);
        textFieldSelectionState0.updateTextToolbarState(TextToolbarState.Selection);
        this.b = h0.getStart-impl(v3);
    }

    @Override  // androidx.compose.foundation.text.P
    public void onStop() {
        this.a();
    }

    @Override  // androidx.compose.foundation.text.P
    public void onUp() {
    }
}

