package androidx.compose.foundation.text.input.internal.selection;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkotlin/L;", "invoke", "()V", "androidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$menuItem$1", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class TextFieldSelectionState.showTextToolbar..inlined.menuItem.1 extends Lambda implements a {
    final TextToolbarState $desiredState;

    public TextFieldSelectionState.showTextToolbar..inlined.menuItem.1(TextFieldSelectionState textFieldSelectionState0, TextToolbarState textToolbarState0, TextFieldSelectionState textFieldSelectionState1) {
        this.this$0$inline_fun = textFieldSelectionState0;
        this.$desiredState = textToolbarState0;
        TextFieldSelectionState.this = textFieldSelectionState1;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        TextFieldSelectionState.copy$default(TextFieldSelectionState.this, false, 1, null);
        this.this$0$inline_fun.updateTextToolbarState(this.$desiredState);
    }
}

