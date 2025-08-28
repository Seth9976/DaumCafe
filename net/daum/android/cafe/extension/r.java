package net.daum.android.cafe.extension;

import U0.g;
import U7.l;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public abstract class r {
    public static final void doOnDrawerOpened(DrawerLayout drawerLayout0, boolean z, l l0) {
        A.checkNotNullParameter(drawerLayout0, "<this>");
        A.checkNotNullParameter(l0, "consumer");
        if(z) {
            Object object0 = drawerLayout0.getTag(T0.drawer_layout_listener);
            g g0 = object0 instanceof g ? ((g)object0) : null;
            if(g0 != null) {
                drawerLayout0.removeDrawerListener(g0);
            }
        }
        p p0 = new p(l0);
        drawerLayout0.setTag(T0.drawer_layout_listener, p0);
        drawerLayout0.addDrawerListener(p0);
    }

    public static void doOnDrawerOpened$default(DrawerLayout drawerLayout0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        r.doOnDrawerOpened(drawerLayout0, z, l0);
    }

    public static final void doOnDrawerStateChanged(DrawerLayout drawerLayout0, boolean z, Consumer consumer0) {
        A.checkNotNullParameter(drawerLayout0, "<this>");
        A.checkNotNullParameter(consumer0, "consumer");
        if(z) {
            Object object0 = drawerLayout0.getTag(T0.drawer_layout_listener);
            g g0 = object0 instanceof g ? ((g)object0) : null;
            if(g0 != null) {
                drawerLayout0.removeDrawerListener(g0);
            }
        }
        q q0 = new q(consumer0);
        drawerLayout0.setTag(T0.drawer_layout_listener, q0);
        drawerLayout0.addDrawerListener(q0);
    }

    public static void doOnDrawerStateChanged$default(DrawerLayout drawerLayout0, boolean z, Consumer consumer0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        r.doOnDrawerStateChanged(drawerLayout0, z, consumer0);
    }
}

