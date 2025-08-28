package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.a;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class l implements DialogInterface.OnClickListener {
    public final a b;

    public l(a a0) {
        super();
        this.b = a0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        this.b.invoke();
        dialogInterface0.dismiss();
    }
}

