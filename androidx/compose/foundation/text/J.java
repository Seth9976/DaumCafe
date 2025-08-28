package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.text.input.Y;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.v;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class j implements i {
    public final LegacyTextFieldState b;
    public final a0 c;
    public final TextFieldSelectionManager d;
    public final v e;

    public j(LegacyTextFieldState legacyTextFieldState0, a0 a00, TextFieldSelectionManager textFieldSelectionManager0, v v0) {
        super();
        this.b = legacyTextFieldState0;
        this.c = a00;
        this.d = textFieldSelectionManager0;
        this.e = v0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((Boolean)object0).booleanValue(), d0);
    }

    public final Object emit(boolean z, d d0) {
        LegacyTextFieldState legacyTextFieldState0 = this.b;
        if(z && legacyTextFieldState0.getHasFocus()) {
            Y y0 = this.d.getValue$foundation_release();
            CoreTextFieldKt.access$startInputSession(this.c, legacyTextFieldState0, y0, this.e, this.d.getOffsetMapping$foundation_release());
            return L.INSTANCE;
        }
        CoreTextFieldKt.access$endInputSession(legacyTextFieldState0);
        return L.INSTANCE;
    }
}

