package androidx.compose.ui.platform;

import androidx.compose.ui.input.pointer.K;

public interface R1 {
    default int getKeyboardModifiers-k7X9c1A() {
        return ((K)T1.Companion.getGlobalKeyboardModifiers$ui_release().getValue()).unbox-impl();
    }

    static void getKeyboardModifiers-k7X9c1A$annotations() {
    }

    boolean isWindowFocused();
}

