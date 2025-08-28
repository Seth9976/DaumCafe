package lc;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kc.f;

public final class j implements DialogInterface.OnClickListener {
    public final l b;

    public j(l l0) {
        super();
        this.b = l0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        ((f)this.b.s).insertNotification();
    }
}

