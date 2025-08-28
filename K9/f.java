package k9;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class f implements DialogInterface.OnClickListener {
    public final int b;
    public final g c;

    public f(g g0, int v) {
        this.b = v;
        this.c = g0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            g.a(this.c, dialogInterface0, v);
            return;
        }
        g.b(this.c, dialogInterface0, v);
    }
}

