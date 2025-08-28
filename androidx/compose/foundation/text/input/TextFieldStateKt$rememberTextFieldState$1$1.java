package androidx.compose.foundation.text.input;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/foundation/text/input/u;", "invoke", "()Landroidx/compose/foundation/text/input/u;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldStateKt.rememberTextFieldState.1.1 extends Lambda implements a {
    final long $initialSelection;
    final String $initialText;

    public TextFieldStateKt.rememberTextFieldState.1.1(String s, long v) {
        this.$initialText = s;
        this.$initialSelection = v;
        super(0);
    }

    public final u invoke() {
        return new u(this.$initialText, this.$initialSelection, null);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

