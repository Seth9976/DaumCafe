package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.a;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class m implements DialogInterface.OnClickListener {
    public final a b;

    public m(a a0) {
        super();
        this.b = a0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        this.b.run();
        dialogInterface0.dismiss();
    }
}

