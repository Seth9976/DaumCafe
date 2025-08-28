package androidx.compose.foundation.text.modifiers;

import U7.a;
import androidx.compose.foundation.text.selection.I;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.ui.w;

public abstract class l {
    public static final w access$makeSelectionModifier(I i0, long v, a a0) {
        j j0 = new j(i0, v, a0);
        k k0 = new k(i0, v, a0);
        return SelectionGesturesKt.selectionGestureInput(w.Companion, k0, j0);
    }
}

