package androidx.compose.ui.scrollcapture;

import android.os.CancellationSignal.OnCancelListener;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;

public final class b implements CancellationSignal.OnCancelListener {
    public final N0 a;

    public b(N0 n00) {
        super();
        this.a = n00;
    }

    @Override  // android.os.CancellationSignal$OnCancelListener
    public final void onCancel() {
        L0.cancel$default(this.a, null, 1, null);
    }
}

