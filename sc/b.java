package sc;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class b implements DialogInterface.OnClickListener {
    public final int b;
    public final Runnable c;

    public b(Runnable runnable0, int v) {
        this.b = v;
        this.c = runnable0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.run();
            dialogInterface0.dismiss();
            return;
        }
        this.c.run();
        dialogInterface0.dismiss();
    }
}

