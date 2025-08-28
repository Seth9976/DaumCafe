package Q4;

import O4.b;
import O4.g;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import com.google.android.material.appbar.AppBarLayout;

public abstract class t {
    public static final int[] a;

    static {
        t.a = new int[]{0x1010448};
    }

    public static void a(AppBarLayout appBarLayout0, float f) {
        int v = appBarLayout0.getResources().getInteger(g.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator0 = new StateListAnimator();
        stateListAnimator0.addState(new int[]{0x101009E, b.state_liftable, -b.state_lifted}, ObjectAnimator.ofFloat(appBarLayout0, "elevation", new float[]{0.0f}).setDuration(((long)v)));
        ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(appBarLayout0, "elevation", new float[]{f}).setDuration(((long)v));
        stateListAnimator0.addState(new int[]{0x101009E}, objectAnimator0);
        ObjectAnimator objectAnimator1 = ObjectAnimator.ofFloat(appBarLayout0, "elevation", new float[]{0.0f}).setDuration(0L);
        stateListAnimator0.addState(new int[0], objectAnimator1);
        appBarLayout0.setStateListAnimator(stateListAnimator0);
    }
}

