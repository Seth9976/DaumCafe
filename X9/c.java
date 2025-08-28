package x9;

import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import bc.a;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.home.view.fancafe.CheerupWidgetView;
import net.daum.android.cafe.util.z0;
import v9.p;

public final class c extends Handler {
    public final CheerupWidgetView a;

    public c(CheerupWidgetView cheerupWidgetView0) {
        this.a = cheerupWidgetView0;
        super();
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        CheerupWidgetView cheerupWidgetView0 = this.a;
        cheerupWidgetView0.l = false;
        a.i("CheerupWidget", new Object[]{"CHEER UP START"});
        RelativeLayout relativeLayout0 = (RelativeLayout)cheerupWidgetView0.findViewById(T0.view_cheerup_btn_animated_effect);
        View view0 = new View(cheerupWidgetView0.getContext());
        view0.setBackgroundResource(S0.shape_oval_stroke_lineonlywhite70_width_1);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(z0.dp2px(45), z0.dp2px(45));
        relativeLayout$LayoutParams0.addRule(13);
        view0.setLayoutParams(relativeLayout$LayoutParams0);
        relativeLayout0.addView(view0);
        view0.setAnimation(AnimationUtils.loadAnimation(cheerupWidgetView0.getContext(), N0.scale_up_x1_5_with_fade_out));
        if(!cheerupWidgetView0.j) {
            if(cheerupWidgetView0.i && cheerupWidgetView0.n) {
                cheerupWidgetView0.n = false;
                x9.a a0 = new x9.a(cheerupWidgetView0, 1);
                cheerupWidgetView0.s.postDelayed(a0, 200L);
            }
            if(!cheerupWidgetView0.i) {
                cheerupWidgetView0.c();
                cheerupWidgetView0.j = true;
                ((p)cheerupWidgetView0.r).onStartCheerUp();
                return;
            }
            int v = CheerupWidgetView.v - 1;
            if(v >= 0) {
                CheerupWidgetView.v = v;
                ++CheerupWidgetView.w;
            }
            ++CheerupWidgetView.y;
            cheerupWidgetView0.q = System.currentTimeMillis();
            cheerupWidgetView0.c();
            Animation animation0 = AnimationUtils.loadAnimation(cheerupWidgetView0.getContext(), N0.scale_up_x1_to_x1_1);
            animation0.setRepeatCount(1);
            animation0.setRepeatMode(2);
            cheerupWidgetView0.g.setText(Integer.toString(CheerupWidgetView.v));
            cheerupWidgetView0.g.setAnimation(animation0);
        }
    }
}

