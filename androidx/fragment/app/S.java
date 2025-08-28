package androidx.fragment.app;

import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;

public final class s implements DialogInterface.OnDismissListener {
    public final v b;

    public s(v v0) {
        super();
        this.b = v0;
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {
        v v0 = this.b;
        if(v.access$000(v0) != null) {
            v0.onDismiss(v.access$000(v0));
        }
    }
}

