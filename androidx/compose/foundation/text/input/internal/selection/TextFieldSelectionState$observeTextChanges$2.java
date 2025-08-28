package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import androidx.compose.foundation.text.input.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text/input/l;", "invoke", "()Landroidx/compose/foundation/text/input/l;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldSelectionState.observeTextChanges.2 extends Lambda implements a {
    public TextFieldSelectionState.observeTextChanges.2(TextFieldSelectionState textFieldSelectionState0) {
        TextFieldSelectionState.this = textFieldSelectionState0;
        super(0);
    }

    public final l invoke() {
        return TextFieldSelectionState.access$getTextFieldState$p(TextFieldSelectionState.this).getVisualText();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

