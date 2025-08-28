package androidx.compose.foundation.text.input.internal;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldDecoratorModifierNode.onImeActionPerformed.1 extends Lambda implements a {
    final int $imeAction;

    public TextFieldDecoratorModifierNode.onImeActionPerformed.1(TextFieldDecoratorModifierNode textFieldDecoratorModifierNode0, int v) {
        TextFieldDecoratorModifierNode.this = textFieldDecoratorModifierNode0;
        this.$imeAction = v;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        TextFieldDecoratorModifierNode.access$getKeyboardActionScope$p(TextFieldDecoratorModifierNode.this).defaultKeyboardAction-KlQnJC8(this.$imeAction);
    }
}

