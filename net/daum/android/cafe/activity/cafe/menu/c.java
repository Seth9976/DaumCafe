package net.daum.android.cafe.activity.cafe.menu;

import U7.l;
import androidx.lifecycle.V;
import java.util.ArrayList;
import kotlin.L;
import net.daum.android.cafe.model.MenuItem.MenuFolder;

public final class c implements l {
    public final int b;
    public final V c;
    public final MenuViewModel d;

    public c(V v0, MenuViewModel menuViewModel0, int v1) {
        this.b = v1;
        this.c = v0;
        this.d = menuViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        MenuFolder menuItem$MenuFolder0 = (MenuFolder)object0;
        switch(this.b) {
            case 0: {
                ArrayList arrayList1 = this.d.b();
                this.c.setValue(arrayList1);
                return L.INSTANCE;
            }
            case 1: {
                ArrayList arrayList2 = this.d.b();
                this.c.setValue(arrayList2);
                return L.INSTANCE;
            }
            default: {
                ArrayList arrayList0 = this.d.b();
                this.c.setValue(arrayList0);
                return L.INSTANCE;
            }
        }
    }
}

