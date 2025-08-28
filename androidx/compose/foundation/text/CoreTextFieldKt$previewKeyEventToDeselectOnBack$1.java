package androidx.compose.foundation.text;

import T.d;
import U7.l;
import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT/d;", "keyEvent", "", "invoke-ZmokQxo", "(Landroid/view/KeyEvent;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class CoreTextFieldKt.previewKeyEventToDeselectOnBack.1 extends Lambda implements l {
    final TextFieldSelectionManager $manager;
    final LegacyTextFieldState $state;

    public CoreTextFieldKt.previewKeyEventToDeselectOnBack.1(LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0) {
        this.$state = legacyTextFieldState0;
        this.$manager = textFieldSelectionManager0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-ZmokQxo(((d)object0).unbox-impl());
    }

    public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
        if(this.$state.getHandleState() == HandleState.Selection && r.cancelsTextSelection-ZmokQxo(keyEvent0)) {
            TextFieldSelectionManager.deselect-_kEHs6E$foundation_release$default(this.$manager, null, 1, null);
            return true;
        }
        return false;
    }
}

