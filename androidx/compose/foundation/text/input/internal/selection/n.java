package androidx.compose.foundation.text.input.internal.selection;

import O.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.i;

public final class n implements i {
    public final TextFieldSelectionState b;

    public n(TextFieldSelectionState textFieldSelectionState0) {
        super();
        this.b = textFieldSelectionState0;
    }

    public final Object emit(l l0, d d0) {
        boolean z = A.areEqual(l0, l.Companion.getZero());
        TextFieldSelectionState textFieldSelectionState0 = this.b;
        if(z) {
            textFieldSelectionState0.e();
            return L.INSTANCE;
        }
        TextFieldSelectionState.access$showTextToolbar(textFieldSelectionState0, l0);
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }
}

