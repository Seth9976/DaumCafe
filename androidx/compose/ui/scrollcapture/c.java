package androidx.compose.ui.scrollcapture;

import U7.p;
import android.os.CancellationSignal;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public abstract class c {
    public static final N0 access$launchWithCancellationSignal(V v0, CancellationSignal cancellationSignal0, p p0) {
        N0 n00 = l.launch$default(v0, null, null, p0, 3, null);
        n00.invokeOnCompletion(new ComposeScrollCaptureCallback_androidKt.launchWithCancellationSignal.1(cancellationSignal0));
        cancellationSignal0.setOnCancelListener(new b(n00));
        return n00;
    }
}

