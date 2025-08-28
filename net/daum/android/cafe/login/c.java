package net.daum.android.cafe.login;

import U7.a;
import U7.l;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import androidx.activity.ComponentActivity;

public final class c implements DialogInterface.OnClickListener {
    public final ComponentActivity b;
    public final l c;
    public final a d;

    public c(ComponentActivity componentActivity0, l l0, a a0) {
        super();
        this.b = componentActivity0;
        this.c = l0;
        this.d = a0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        LoginFacade.INSTANCE.startLoginActivity(this.b, this.c, this.d);
        dialogInterface0.dismiss();
    }
}

