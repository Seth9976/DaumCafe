package androidx.compose.ui.platform;

import U7.a;
import android.os.Trace;
import android.view.MotionEvent;
import androidx.compose.ui.node.X0;
import kotlin.jvm.internal.A;

public final class z implements Runnable {
    public final int b;
    public final Object c;

    public z(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                androidx.compose.ui.platform.AndroidComposeView.snapshotObserver.1.invoke$lambda$0(((a)this.c));
                return;
            }
            case 1: {
                AndroidComposeView androidComposeView0 = (AndroidComposeView)this.c;
                androidComposeView0.u0 = false;
                MotionEvent motionEvent0 = androidComposeView0.o0;
                A.checkNotNull(motionEvent0);
                if(motionEvent0.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                androidComposeView0.n(motionEvent0);
                return;
            }
            default: {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat0 = (AndroidComposeViewAccessibilityDelegateCompat)this.c;
                Trace.beginSection("measureAndLayout");
                try {
                    X0.measureAndLayout$default(androidComposeViewAccessibilityDelegateCompat0.d, false, 1, null);
                }
                catch(Throwable throwable0) {
                    Trace.endSection();
                    throw throwable0;
                }
                Trace.endSection();
                Trace.beginSection("checkForSemanticsChanges");
                try {
                    androidComposeViewAccessibilityDelegateCompat0.c();
                }
                catch(Throwable throwable1) {
                    Trace.endSection();
                    throw throwable1;
                }
                Trace.endSection();
                androidComposeViewAccessibilityDelegateCompat0.K = false;
            }
        }
    }
}

