package net.daum.android.cafe.activity.setting;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class w implements DialogInterface.OnClickListener {
    public final int b;
    public final z c;

    public w(int v, z z0) {
        super();
        this.b = v;
        this.c = z0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        z z0 = this.c;
        if(v == this.b) {
            z0.o();
            return;
        }
        z0.m(v);
    }
}

