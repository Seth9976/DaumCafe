package net.daum.android.cafe.login;

import U7.a;
import U7.l;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.G;
import kotlin.L;
import net.daum.android.cafe.Z0;
import xd.m;

public final class b implements a {
    public final int b;
    public final ComponentActivity c;
    public final l d;
    public final a e;

    public b(ComponentActivity componentActivity0, l l0, a a0, int v) {
        this.b = v;
        this.c = componentActivity0;
        this.d = l0;
        this.e = a0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                kotlinx.coroutines.l.launch$default(G.getLifecycleScope(this.c), null, null, new net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1(this.c, this.d, this.e, null), 3, null);
                return L.INSTANCE;
            }
            case 1: {
                ComponentActivity componentActivity0 = this.c;
                a a0 = this.e;
                if(componentActivity0 != null) {
                    LoginFacade.INSTANCE.startLoginActivity(componentActivity0, this.d, a0);
                    return L.INSTANCE;
                }
                if(a0 != null) {
                    a0.invoke();
                }
                return L.INSTANCE;
            }
            default: {
                new m(this.c, 0, 2, null).setTitle(Z0.AlertDialog_toast_need_login).setPositiveButton(Z0.login, new c(this.c, this.d, this.e)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(20)).show();
                return L.INSTANCE;
            }
        }
    }
}

