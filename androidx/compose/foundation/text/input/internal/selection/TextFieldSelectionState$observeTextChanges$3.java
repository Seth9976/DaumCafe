package androidx.compose.foundation.text.input.internal.selection;

import U7.p;
import androidx.compose.foundation.text.input.l;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TextFieldSelectionState.observeTextChanges.3 extends FunctionReferenceImpl implements p {
    public static final TextFieldSelectionState.observeTextChanges.3 INSTANCE;

    static {
        TextFieldSelectionState.observeTextChanges.3.INSTANCE = new TextFieldSelectionState.observeTextChanges.3();
    }

    public TextFieldSelectionState.observeTextChanges.3() {
        super(2, l.class, "contentEquals", "contentEquals(Ljava/lang/CharSequence;)Z", 0);
    }

    public final Boolean invoke(l l0, CharSequence charSequence0) {
        return Boolean.valueOf(l0.contentEquals(charSequence0));
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((CharSequence)object1));
    }
}

