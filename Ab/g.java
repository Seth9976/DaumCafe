package Ab;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;

public final class g implements DialogInterface.OnCancelListener {
    public final int b;

    public g(int v) {
        this.b = v;
        super();
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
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
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                return;
            }
            case 3: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                return;
            }
            case 4: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                return;
            }
            default: {
                dialogInterface0.dismiss();
            }
        }
    }
}

