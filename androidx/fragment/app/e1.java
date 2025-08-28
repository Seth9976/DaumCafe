package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.activity.d;
import kotlin.jvm.internal.A;

public class e1 {
    public boolean a;
    public boolean b;

    public e1() {
        super();
    }

    public final void cancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        if(!this.b) {
            this.onCancel(viewGroup0);
        }
        this.b = true;
    }

    public boolean isSeekingSupported() {
        return false;
    }

    public void onCancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
    }

    public void onCommit(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
    }

    public void onProgress(d d0, ViewGroup viewGroup0) {
        A.checkNotNullParameter(d0, "backEvent");
        A.checkNotNullParameter(viewGroup0, "container");
    }

    public void onStart(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
    }

    public final void performStart(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        if(!this.a) {
            this.onStart(viewGroup0);
        }
        this.a = true;
    }
}

