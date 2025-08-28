package Cb;

import Bb.v;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class f implements DialogInterface.OnClickListener {
    public final int b;
    public final h c;

    public f(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            h h0 = this.c;
            h0.getClass();
            dialogInterface0.dismiss();
            g g0 = h0.i;
            if(g0 != null) {
                ((v)g0).onDeleteClick(h0);
            }
            return;
        }
        h.e(this.c, dialogInterface0, v);
    }
}

