package Xa;

import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import wd.a;

public final class k extends a {
    @Override  // wd.a
    public void onCancel(DialogInterface dialogInterface0) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
    }

    @Override  // wd.a
    public void onClick(DialogInterface dialogInterface0, int v) {
        A.checkNotNullParameter(dialogInterface0, "dialog");
        dialogInterface0.dismiss();
    }
}

