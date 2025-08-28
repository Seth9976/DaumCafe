package androidx.fragment.app;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;

public final class r implements DialogInterface.OnCancelListener {
    public final v b;

    public r(v v0) {
        super();
        this.b = v0;
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface0) {
        v v0 = this.b;
        if(v.access$000(v0) != null) {
            v0.onCancel(v.access$000(v0));
        }
    }
}

