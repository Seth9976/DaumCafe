package androidx.compose.foundation.text;

import T.d;
import T.f;
import T.g;
import T.j;
import U7.l;
import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.e;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.r1;
import androidx.compose.ui.w;

public abstract class TextFieldFocusModifier_androidKt {
    public static final boolean access$isKeyCode-YhN2O0w(KeyEvent keyEvent0, int v) {
        return j.getNativeKeyCode-YVgTNJs(g.getKey-ZmokQxo(keyEvent0)) == v;
    }

    public static final w interceptDPadAndMoveFocus(w w0, LegacyTextFieldState legacyTextFieldState0, m m0) {
        return a.onPreviewKeyEvent(w0, new l(m0, legacyTextFieldState0) {
            final m $focusManager;
            final LegacyTextFieldState $state;

            {
                this.$focusManager = m0;
                this.$state = legacyTextFieldState0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-ZmokQxo(((d)object0).unbox-impl());
            }

            public final Boolean invoke-ZmokQxo(KeyEvent keyEvent0) {
                InputDevice inputDevice0 = keyEvent0.getDevice();
                boolean z = false;
                if(inputDevice0 != null && inputDevice0.supportsSource(0x201) && !inputDevice0.isVirtual() && f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY()) && keyEvent0.getSource() != 0x101) {
                    if(TextFieldFocusModifier_androidKt.access$isKeyCode-YhN2O0w(keyEvent0, 19)) {
                        int v = e.Companion.getUp-dhqQ-8s();
                        return Boolean.valueOf(((FocusOwnerImpl)this.$focusManager).moveFocus-3ESFkO8(v));
                    }
                    if(TextFieldFocusModifier_androidKt.access$isKeyCode-YhN2O0w(keyEvent0, 20)) {
                        int v1 = e.Companion.getDown-dhqQ-8s();
                        return Boolean.valueOf(((FocusOwnerImpl)this.$focusManager).moveFocus-3ESFkO8(v1));
                    }
                    if(TextFieldFocusModifier_androidKt.access$isKeyCode-YhN2O0w(keyEvent0, 21)) {
                        int v2 = e.Companion.getLeft-dhqQ-8s();
                        return Boolean.valueOf(((FocusOwnerImpl)this.$focusManager).moveFocus-3ESFkO8(v2));
                    }
                    if(TextFieldFocusModifier_androidKt.access$isKeyCode-YhN2O0w(keyEvent0, 22)) {
                        int v3 = e.Companion.getRight-dhqQ-8s();
                        return Boolean.valueOf(((FocusOwnerImpl)this.$focusManager).moveFocus-3ESFkO8(v3));
                    }
                    if(TextFieldFocusModifier_androidKt.access$isKeyCode-YhN2O0w(keyEvent0, 23)) {
                        r1 r10 = this.$state.getKeyboardController();
                        if(r10 != null) {
                            ((A0)r10).show();
                        }
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }
}

