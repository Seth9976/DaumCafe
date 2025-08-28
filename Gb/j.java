package gb;

import android.content.DialogInterface;
import wd.a;

public final class j extends a {
    public final k b;

    public j(k k0) {
        this.b = k0;
        super();
    }

    @Override  // wd.a
    public void onCancel(DialogInterface dialogInterface0) {
        dialogInterface0.dismiss();
        this.b.loadData();
    }

    @Override  // wd.a
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        this.b.loadData();
    }
}

