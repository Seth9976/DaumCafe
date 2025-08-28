package x9;

import F9.n;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.LinearLayout.LayoutParams;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;
import net.daum.android.cafe.util.z0;
import v9.p;

public final class d implements Animation.AnimationListener {
    public final CheerupWidgetView a;

    public d(CheerupWidgetView cheerupWidgetView0) {
        super();
        this.a = cheerupWidgetView0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        CheerupWidgetView cheerupWidgetView0 = this.a;
        boolean z = false;
        cheerupWidgetView0.h = false;
        cheerupWidgetView0.g.setVisibility(4);
        int v = CheerupWidgetView.x + CheerupWidgetView.w;
        CheerupWidgetView.x = v;
        int v1 = CheerupWidgetView.w;
        if(!cheerupWidgetView0.l) {
            if(CheerupWidgetView.v == 0) {
                ((p)cheerupWidgetView0.r).onReachLimitedHeartCount();
            }
            cheerupWidgetView0.h = true;
            Drawable drawable0 = cheerupWidgetView0.getContext().getResources().getDrawable(S0.shape_rectangle_solid_iconlywhite_radius_28);
            cheerupWidgetView0.b.setBackground(drawable0);
            cheerupWidgetView0.e.setVisibility(0);
            cheerupWidgetView0.d.setVisibility(4);
            j j0 = new j(cheerupWidgetView0.getContext());
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, z0.dp2px(42));
            linearLayout$LayoutParams0.leftMargin = z0.dp2px(15);
            j0.setLayoutParams(linearLayout$LayoutParams0);
            cheerupWidgetView0.c.addView(j0);
            if(cheerupWidgetView0.m || CheerupWidgetView.y > 1 || v1 != 0) {
                z = true;
            }
            j0.set(v, z);
            n n0 = new n(cheerupWidgetView0, j0, v1, 9);
            cheerupWidgetView0.s.postDelayed(n0, 1300L);
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
    }
}

