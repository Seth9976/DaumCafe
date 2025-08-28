package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import O.l;
import O.m;
import U7.a;
import androidx.compose.foundation.text.selection.G;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.text.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LO/l;", "invoke", "()LO/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.observeTextToolbarVisibility.2 extends Lambda implements a {
    public TextFieldSelectionState.observeTextToolbarVisibility.2(TextFieldSelectionState textFieldSelectionState0) {
        TextFieldSelectionState.this = textFieldSelectionState0;
        super(0);
    }

    public final l invoke() {
        boolean z = h0.getCollapsed-impl(TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText().getSelection-d9O1mEE());
        if((z && TextFieldSelectionState.access$getTextToolbarState(TextFieldSelectionState.this) == TextToolbarState.Cursor || !z && TextFieldSelectionState.access$getTextToolbarState(TextFieldSelectionState.this) == TextToolbarState.Selection) && TextFieldSelectionState.this.getDraggingHandle() == null && TextFieldSelectionState.this.isInTouchMode()) {
            N n0 = TextFieldSelectionState.access$getTextLayoutCoordinates(TextFieldSelectionState.this);
            l l0 = null;
            l l1 = n0 == null ? null : G.visibleBounds(n0);
            if(l1 != null) {
                N n1 = TextFieldSelectionState.access$getTextLayoutCoordinates(TextFieldSelectionState.this);
                i i0 = n1 == null ? null : i.box-impl(n1.localToRoot-MK-Hz9U(l1.getTopLeft-F1C5BW0()));
                A.checkNotNull(i0);
                l l2 = m.Rect-tz77jQw(i0.unbox-impl(), l1.getSize-NH-jbRc());
                l l3 = TextFieldSelectionState.access$getContentRect(TextFieldSelectionState.this);
                if(l2.overlaps(l3)) {
                    l0 = l3;
                }
                if(l0 != null) {
                    l l4 = l0.intersect(l2);
                    return l4 == null ? l.Companion.getZero() : l4;
                }
                return l.Companion.getZero();
            }
            return l.Companion.getZero();
        }
        return l.Companion.getZero();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

