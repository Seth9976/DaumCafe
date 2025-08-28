package androidx.compose.ui.node;

import android.view.KeyEvent;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.text.input.a0;
import g0.e;
import kotlin.f;

public interface e1 {
    default void forceAccessibilityForTesting(boolean z) {
    }

    e getDensity();

    t getSemanticsOwner();

    a0 getTextInputService();

    @f
    static void getTextInputService$annotations() {
    }

    default void measureAndLayoutForTest() {
    }

    boolean sendKeyEvent-ZmokQxo(KeyEvent arg1);

    default void setAccessibilityEventBatchIntervalMillis(long v) {
    }
}

