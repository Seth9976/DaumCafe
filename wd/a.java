package wd;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;

public class a implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener {
    public a() {
        super();
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface0) {
        dialogInterface0.dismiss();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
    }
}

