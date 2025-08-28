package lc;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import gb.m;
import ic.a;
import net.daum.android.cafe.login.LoginFacade;

public final class f implements DialogInterface.OnClickListener {
    public final int b;
    public final l c;

    public f(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        switch(this.b) {
            case 0: {
                this.c.getClass();
                dialogInterface0.dismiss();
                m m0 = new m(this.c, 4);
                LoginFacade.INSTANCE.startLogin(this.c.a, m0);
                return;
            }
            case 1: {
                this.c.getClass();
                dialogInterface0.dismiss();
                ((kc.f)this.c.s).requestJoin(this.c.a);
                return;
            }
            default: {
                this.c.getClass();
                dialogInterface0.dismiss();
                ((a)this.c.b).requestGoCafeActivity();
            }
        }
    }
}

