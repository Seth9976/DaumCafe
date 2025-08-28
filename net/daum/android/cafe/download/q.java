package net.daum.android.cafe.download;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;

public final class q implements DialogInterface.OnCancelListener {
    public final r b;

    public q(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        this.b.b.invoke();
    }
}

