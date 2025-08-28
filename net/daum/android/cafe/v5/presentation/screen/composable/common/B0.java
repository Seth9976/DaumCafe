package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import Z.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class b0 implements p {
    public final MainTab b;
    public final boolean c;
    public final boolean d;

    public b0(MainTab mainTab0, boolean z, boolean z1) {
        super();
        this.b = mainTab0;
        this.c = z;
        this.d = z1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        boolean z = this.c;
        int v = z ? this.b.getResourceOn() : this.b.getResourceOff();
        boolean z1 = false;
        String s = k.stringResource(this.b.getContentDescription(), ((o)object0), 0);
        boolean z2 = this.d;
        switch(c0.$EnumSwitchMapping$0[this.b.ordinal()]) {
            case 1: 
            case 2: {
                z1 = z2;
                break;
            }
            default: {
                if(z2 && !z) {
                    z1 = true;
                }
            }
        }
        d0.CafeMainTabIcon(null, v, s, z1, ((o)object0), 0, 1);
        return L.INSTANCE;
    }
}

