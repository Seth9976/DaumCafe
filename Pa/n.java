package pa;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public final class n implements DialogInterface.OnClickListener {
    public final int b;

    public n(int v) {
        this.b = v;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        switch(this.b) {
            case 0: {
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                dialogInterface0.dismiss();
                return;
            }
            default: {
                dialogInterface0.dismiss();
            }
        }
    }
}

