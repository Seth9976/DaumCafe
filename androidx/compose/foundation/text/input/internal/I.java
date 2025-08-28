package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.platform.F1;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void performHandwritingGesture(LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, HandwritingGesture handwritingGesture0, F1 f10, Executor executor0, IntConsumer intConsumer0, l l0) {
        int v = legacyTextFieldState0 == null ? 3 : HandwritingGestureApi34.INSTANCE.performHandwritingGesture$foundation_release(legacyTextFieldState0, handwritingGesture0, textFieldSelectionManager0, f10, l0);
        if(intConsumer0 == null) {
            return;
        }
        if(executor0 != null) {
            executor0.execute(new h(intConsumer0, v, 0));
            return;
        }
        intConsumer0.accept(v);
    }

    public final boolean previewHandwritingGesture(LegacyTextFieldState legacyTextFieldState0, TextFieldSelectionManager textFieldSelectionManager0, PreviewableHandwritingGesture previewableHandwritingGesture0, CancellationSignal cancellationSignal0) {
        return legacyTextFieldState0 == null ? false : HandwritingGestureApi34.INSTANCE.previewHandwritingGesture$foundation_release(legacyTextFieldState0, previewableHandwritingGesture0, textFieldSelectionManager0, cancellationSignal0);
    }
}

