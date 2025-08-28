package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import U7.a;
import androidx.compose.foundation.text.input.l;
import androidx.compose.foundation.text.selection.g;
import androidx.compose.foundation.text.selection.t;
import androidx.compose.ui.text.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class TextFieldSelectionState.TextFieldMouseSelectionObserver implements g {
    public final a a;
    public int b;
    public long c;
    public final TextFieldSelectionState d;

    public TextFieldSelectionState.TextFieldMouseSelectionObserver(TextFieldSelectionState textFieldSelectionState0, a a0) {
        this.d = textFieldSelectionState0;
        super();
        this.a = a0;
        this.b = -1;
        this.c = i.Companion.getUnspecified-F1C5BW0();
    }

    public final long a(long v, t t0, boolean z) {
        Integer integer0 = this.b >= 0 ? this.b : null;
        TextFieldSelectionState textFieldSelectionState0 = this.d;
        int v1 = integer0 == null ? TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).getOffsetForPosition-3MmeM6k(this.c, false) : ((int)integer0);
        int v2 = TextFieldSelectionState.access$getTextLayoutState$p(textFieldSelectionState0).getOffsetForPosition-3MmeM6k(v, false);
        l l0 = TextFieldSelectionState.access$getTextFieldState$p(this.d).getVisualText();
        long v3 = TextFieldSelectionState.access$updateSelection-SsL-Rf8(this.d, l0, v1, v2, false, t0, false, z);
        if(this.b == -1 && !h0.getCollapsed-impl(v3)) {
            this.b = h0.getStart-impl(v3);
        }
        if(h0.getReversed-impl(v3)) {
            v3 = p.access$reverse-5zc-tL8(v3);
        }
        TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).selectCharsIn-5zc-tL8(v3);
        textFieldSelectionState0.updateTextToolbarState(TextToolbarState.Selection);
        return v3;
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onDrag-3MmeM6k(long v, t t0) {
        if(TextFieldSelectionState.access$getEnabled$p(this.d) && TextFieldSelectionState.access$getTextFieldState$p(this.d).getVisualText().length() != 0) {
            new a() {
                final long $dragPosition;

                {
                    this.$dragPosition = v;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final String invoke() {
                    return "Mouse.onDrag " + i.toString-impl(this.$dragPosition);
                }
            };
            this.a(v, t0, false);
            return true;
        }
        return false;
    }

    @Override  // androidx.compose.foundation.text.selection.g
    public void onDragDone() {
        this.d.setDirectDragGestureInitiator(TextFieldSelectionState.InputType.None);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onDragDone.1 extends Lambda implements a {
            public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onDragDone.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onDragDone.1.INSTANCE = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onDragDone.1();
            }

            public androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onDragDone.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return "Mouse.onDragDone";
            }

            public final String invoke() [...] // Inlined contents
        }

    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onExtend-k-4lQ0M(long v) {
        return true;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtend.1 extends Lambda implements a {
            public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtend.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtend.1.INSTANCE = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtend.1();
            }

            public androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtend.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return "Mouse.onExtend";
            }

            public final String invoke() [...] // Inlined contents
        }

    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onExtendDrag-k-4lQ0M(long v) {
        return true;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtendDrag.1 extends Lambda implements a {
            public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtendDrag.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtendDrag.1.INSTANCE = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtendDrag.1();
            }

            public androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onExtendDrag.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return "Mouse.onExtendDrag";
            }

            public final String invoke() [...] // Inlined contents
        }

    }

    @Override  // androidx.compose.foundation.text.selection.g
    public boolean onStart-3MmeM6k(long v, t t0) {
        TextFieldSelectionState textFieldSelectionState0 = this.d;
        if(TextFieldSelectionState.access$getEnabled$p(textFieldSelectionState0) && TextFieldSelectionState.access$getTextFieldState$p(textFieldSelectionState0).getVisualText().length() != 0) {
            textFieldSelectionState0.setDirectDragGestureInitiator(TextFieldSelectionState.InputType.Mouse);
            this.a.invoke();
            TextFieldSelectionState.access$setPreviousRawDragOffset$p(textFieldSelectionState0, -1);
            this.b = -1;
            this.c = v;
            this.b = h0.getStart-impl(this.a(v, t0, true));
            return true;
        }
        return false;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onStart.1 extends Lambda implements a {
            public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onStart.1 INSTANCE;

            static {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onStart.1.INSTANCE = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onStart.1();
            }

            public androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.TextFieldMouseSelectionObserver.onStart.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return "Mouse.onStart";
            }

            public final String invoke() [...] // Inlined contents
        }

    }
}

