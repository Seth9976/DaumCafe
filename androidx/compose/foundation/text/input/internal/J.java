package androidx.compose.foundation.text.input.internal;

import android.os.CancellationSignal;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

public final class j {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void performHandwritingGesture(B0 b00, HandwritingGesture handwritingGesture0, Executor executor0, IntConsumer intConsumer0) {
        int v = ((f)b00).performHandwritingGesture(handwritingGesture0);
        if(intConsumer0 == null) {
            return;
        }
        if(executor0 != null) {
            executor0.execute(new h(intConsumer0, v, 1));
            return;
        }
        intConsumer0.accept(v);
    }

    public final boolean previewHandwritingGesture(B0 b00, PreviewableHandwritingGesture previewableHandwritingGesture0, CancellationSignal cancellationSignal0) {
        return ((f)b00).previewHandwritingGesture(previewableHandwritingGesture0, cancellationSignal0);
    }
}

