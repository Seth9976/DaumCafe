package net.daum.android.cafe.activity.cafe.home.view.fancafe;

import F9.r;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.e;
import com.airbnb.lottie.i;
import java.util.Timer;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import v9.p;
import x9.a;
import x9.c;
import x9.d;
import x9.f;
import x9.g;
import x9.h;

public class CheerupWidgetView extends RelativeLayout {
    public final FrameLayout b;
    public final LinearLayout c;
    public final View d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public Timer o;
    public Timer p;
    public long q;
    public h r;
    public final Handler s;
    public final c t;
    public final f u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;

    public CheerupWidgetView(Context context0) {
        super(context0);
        this.s = new Handler();
        this.t = new c(this);
        this.u = new f(this, Looper.myLooper());
    }

    public CheerupWidgetView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.s = new Handler();
        this.t = new c(this);
        this.u = new f(this, Looper.myLooper());
        LayoutInflater.from(context0).inflate(V0.view_cheerup_widget, this);
        FrameLayout frameLayout0 = (FrameLayout)this.findViewById(T0.view_cheerup_btn);
        this.b = frameLayout0;
        frameLayout0.clearAnimation();
        this.b.setHapticFeedbackEnabled(false);
        this.d = this.findViewById(T0.btn_heart_image_white);
        this.e = this.findViewById(T0.btn_heart_image_pink);
        LinearLayout linearLayout0 = (LinearLayout)this.findViewById(T0.view_cheerup_btn_counter_view);
        this.c = linearLayout0;
        linearLayout0.removeAllViews();
        this.c.getLayoutTransition().enableTransitionType(4);
        Drawable drawable0 = this.getContext().getResources().getDrawable(S0.shape_oval_stroke_lineonlywhite70_width_1);
        this.b.setBackground(drawable0);
        this.g = (TextView)this.findViewById(T0.view_cheerup_remain_count_text_view);
        this.f = (TextView)this.findViewById(T0.view_cheerup_plus_count_text_view);
        this.k = false;
        r r0 = new r(this, 8);
        this.b.setOnTouchListener(r0);
    }

    public final void a() {
        Timer timer0 = this.p;
        if(timer0 != null) {
            timer0.cancel();
        }
        int v = CheerupWidgetView.w;
        if(v > 0) {
            ((p)this.r).onEndCheerUp(v);
        }
        if(this.getAlpha() == 1.0f) {
            this.h = true;
            if(!this.l) {
                this.h = true;
                Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.fadeout_from_top_2per);
                this.g.startAnimation(animation0);
                animation0.setAnimationListener(new d(this));
            }
        }
        else {
            this.b();
        }
    }

    public final void b() {
        this.n = true;
        this.m = true;
        this.i = false;
        this.h = false;
        CheerupWidgetView.v = 0;
        CheerupWidgetView.y = 0;
        CheerupWidgetView.w = 0;
        this.q = 0L;
        this.j = false;
        this.k = false;
        this.l = true;
        this.c.removeAllViews();
        this.g.setVisibility(4);
    }

    public final void c() {
        FrameLayout frameLayout0 = (FrameLayout)this.findViewById(T0.view_cheerup_heart_animation_area);
        frameLayout0.setLayoutParams(((e)frameLayout0.getLayoutParams()));
        if(frameLayout0.getChildCount() >= 5) {
            return;
        }
        i i0 = new i(this.getContext());
        i0.setImageAssetsFolder("images");
        i0.setAnimation(new String[]{"heart_C_AND.json", "heart_L.json", "heart_L1.json", "heart_R.json", "heart_R1.json"}[((int)(Math.random() * 4.0))]);
        i0.addAnimatorListener(new g(frameLayout0, i0));
        frameLayout0.addView(i0);
        i0.playAnimation();
    }

    public void onFailCharge() {
        this.h = false;
        this.i = false;
        this.j = false;
    }

    public void onPause() {
        this.s.removeCallbacksAndMessages(null);
        this.a();
        this.b.clearAnimation();
        Drawable drawable0 = this.getContext().getResources().getDrawable(S0.shape_oval_stroke_lineonlywhite70_width_1);
        this.b.setBackground(drawable0);
        this.c.removeAllViews();
        this.f.clearAnimation();
        this.g.clearAnimation();
        this.f.setVisibility(4);
        this.g.setVisibility(4);
        ((FrameLayout)this.findViewById(T0.view_cheerup_heart_animation_area)).removeAllViews();
    }

    public void onResume() {
        this.b();
    }

    public void onSuccessCharge(int v, int v1) {
        CheerupWidgetView.v = v;
        CheerupWidgetView.x = v1;
        CheerupWidgetView.w = 0;
        this.n = true;
        this.j = false;
        this.h = false;
        this.i = true;
        this.n = false;
        a a0 = new a(this, 1);
        this.s.postDelayed(a0, 200L);
    }

    public void onSuccessCheerup(int v, int v1) {
        CheerupWidgetView.x = v;
        CheerupWidgetView.w = v1;
        this.j = false;
    }

    public void setListener(h h0) {
        this.r = h0;
    }

    public void showCheerupCountBubble() {
        if(this.l) {
            return;
        }
        this.f.setVisibility(0);
        this.f.setTranslationY(0.0f);
        this.f.setAlpha(1.0f);
        this.f.setText(String.format("+%d", CheerupWidgetView.w));
        Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.fadein_from_bottom_2per);
        animation0.setDuration(100L);
        this.f.setAnimation(animation0);
    }

    public void terminateCheerup() {
        if(this.l) {
            return;
        }
        this.h = true;
        if(this.f.getVisibility() == 0) {
            Animation animation0 = AnimationUtils.loadAnimation(this.getContext(), N0.fadeout_from_top_2per);
            animation0.setFillAfter(true);
            animation0.setDuration(0xFAL);
            this.f.startAnimation(animation0);
        }
        a a0 = new a(this, 0);
        this.s.postDelayed(a0, 300L);
        this.s.removeCallbacks(null);
    }
}

