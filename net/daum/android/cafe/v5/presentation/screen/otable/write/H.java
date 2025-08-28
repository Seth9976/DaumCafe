package net.daum.android.cafe.v5.presentation.screen.otable.write;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class h implements DialogInterface.OnClickListener {
    public final OtableWriteActivity b;

    public h(OtableWriteActivity otableWriteActivity0) {
        super();
        this.b = otableWriteActivity0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        this.b.finish();
    }
}

