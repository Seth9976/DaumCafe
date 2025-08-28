package net.daum.mf.login.ui.web;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.webkit.JsResult;

public final class o implements DialogInterface.OnCancelListener {
    public final int b;
    public final JsResult c;

    public o(JsResult jsResult0, int v) {
        this.b = v;
        this.c = jsResult0;
        super();
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface0) {
        switch(this.b) {
            case 0: {
                this.c.cancel();
                return;
            }
            case 1: {
                this.c.cancel();
                return;
            }
            default: {
                this.c.cancel();
            }
        }
    }
}

