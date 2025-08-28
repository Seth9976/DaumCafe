package androidx.compose.foundation.text.input.internal;

import T.f;
import T.g;
import U7.a;
import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.e;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.platform.A0;
import androidx.compose.ui.platform.r1;

public final class b extends TextFieldKeyEventHandler {
    public static final int $stable;

    public b() {
        super();
    }

    @Override  // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    public boolean onKeyEvent-6ptp14s(KeyEvent keyEvent0, TransformedTextFieldState transformedTextFieldState0, TextLayoutState textLayoutState0, TextFieldSelectionState textFieldSelectionState0, boolean z, boolean z1, a a0) {
        if(f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY()) && keyEvent0.isFromSource(0x101) && !s0.isFromSoftKeyboard-ZmokQxo(keyEvent0)) {
            textFieldSelectionState0.setInTouchMode(false);
        }
        return super.onKeyEvent-6ptp14s(keyEvent0, transformedTextFieldState0, textLayoutState0, textFieldSelectionState0, z, z1, a0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler
    public boolean onPreKeyEvent-MyFupTE(KeyEvent keyEvent0, TransformedTextFieldState transformedTextFieldState0, TextFieldSelectionState textFieldSelectionState0, m m0, r1 r10) {
        if(super.onPreKeyEvent-MyFupTE(keyEvent0, transformedTextFieldState0, textFieldSelectionState0, m0, r10)) {
            return true;
        }
        InputDevice inputDevice0 = keyEvent0.getDevice();
        if(inputDevice0 != null && (inputDevice0.supportsSource(0x201) && !inputDevice0.isVirtual() && f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY()) && keyEvent0.getSource() != 0x101)) {
            if(s0.access$isKeyCode-YhN2O0w(keyEvent0, 19)) {
                return ((FocusOwnerImpl)m0).moveFocus-3ESFkO8(e.Companion.getUp-dhqQ-8s());
            }
            if(s0.access$isKeyCode-YhN2O0w(keyEvent0, 20)) {
                return ((FocusOwnerImpl)m0).moveFocus-3ESFkO8(e.Companion.getDown-dhqQ-8s());
            }
            if(s0.access$isKeyCode-YhN2O0w(keyEvent0, 21)) {
                return ((FocusOwnerImpl)m0).moveFocus-3ESFkO8(e.Companion.getLeft-dhqQ-8s());
            }
            if(s0.access$isKeyCode-YhN2O0w(keyEvent0, 22)) {
                return ((FocusOwnerImpl)m0).moveFocus-3ESFkO8(e.Companion.getRight-dhqQ-8s());
            }
            if(s0.access$isKeyCode-YhN2O0w(keyEvent0, 23)) {
                ((A0)r10).show();
                return true;
            }
        }
        return false;
    }
}

