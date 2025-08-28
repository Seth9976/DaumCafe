package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.a;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.SideMenuTableInfo;

public final class r implements a {
    public final int b;
    public final l c;
    public final SideMenuTableInfo d;

    public r(l l0, SideMenuTableInfo sideMenuTableInfo0, int v) {
        this.b = v;
        this.c = l0;
        this.d = sideMenuTableInfo0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.invoke(this.d.getTableId());
            return true;
        }
        this.c.invoke(this.d.getTableId());
        return L.INSTANCE;
    }
}

