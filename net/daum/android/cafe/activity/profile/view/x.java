package net.daum.android.cafe.activity.profile.view;

import Ea.d;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class x implements DialogInterface.OnClickListener {
    public final int b;
    public final d c;

    public x(d d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.accept(Boolean.TRUE);
            dialogInterface0.dismiss();
            return;
        }
        this.c.accept(Boolean.FALSE);
        dialogInterface0.dismiss();
    }
}

