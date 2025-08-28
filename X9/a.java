package x9;

import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import java.util.Timer;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;

public final class a implements Runnable {
    public final int b;
    public final CheerupWidgetView c;

    public a(CheerupWidgetView cheerupWidgetView0, int v) {
        this.b = v;
        this.c = cheerupWidgetView0;
        super();
    }

    @Override
    public final void run() {
        switch(this.b) {
            case 0: {
                CheerupWidgetView cheerupWidgetView0 = this.c;
                if(!cheerupWidgetView0.l) {
                    cheerupWidgetView0.f.setVisibility(4);
                    cheerupWidgetView0.c.removeAllViews();
                    CheerupWidgetView.w = 0;
                    CheerupWidgetView.y = 0;
                    cheerupWidgetView0.h = true;
                    a a0 = new a(cheerupWidgetView0, 2);
                    cheerupWidgetView0.s.postDelayed(a0, 650L);
                }
                return;
            }
            case 1: {
                CheerupWidgetView cheerupWidgetView1 = this.c;
                if(!cheerupWidgetView1.l) {
                    cheerupWidgetView1.g.setVisibility(0);
                    Animation animation0 = AnimationUtils.loadAnimation(cheerupWidgetView1.getContext(), N0.fadein_from_bottom_2per);
                    cheerupWidgetView1.g.setAnimation(animation0);
                    cheerupWidgetView1.g.setText(Integer.toString(CheerupWidgetView.v));
                    cheerupWidgetView1.q = System.currentTimeMillis();
                    cheerupWidgetView1.p = new Timer();
                    e e0 = new e(cheerupWidgetView1);
                    cheerupWidgetView1.p.schedule(e0, 0L, 1000L);
                }
                return;
            }
            case 2: {
                this.c.n = true;
                this.c.h = false;
                Drawable drawable0 = this.c.getContext().getResources().getDrawable(S0.shape_oval_stroke_lineonlywhite70_width_1);
                this.c.b.setBackground(drawable0);
                this.c.d.setVisibility(0);
                this.c.e.setVisibility(4);
                return;
            }
            default: {
                this.c.terminateCheerup();
            }
        }
    }
}

