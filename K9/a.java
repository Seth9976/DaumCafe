package k9;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class a implements DialogInterface.OnClickListener {
    public final int b;
    public final c c;

    public a(c c0, int v) {
        this.b = v;
        this.c = c0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            c.b(this.c, dialogInterface0, v);
            return;
        }
        c.a(this.c, dialogInterface0, v);
    }
}

