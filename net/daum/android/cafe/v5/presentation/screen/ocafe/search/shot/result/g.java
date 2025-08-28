package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.l;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class g implements DialogInterface.OnClickListener {
    public final l b;

    public g(l l0) {
        super();
        this.b = l0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        this.b.invoke(v);
        dialogInterface0.dismiss();
    }
}

