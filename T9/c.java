package t9;

import android.os.Handler;
import android.view.View.OnClickListener;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import gb.m;
import k1.b;
import l9.f;
import net.daum.android.cafe.util.z0;

public final class c {
    public static final int SHOW_DURATION = 200;
    public final View.OnClickListener a;
    public boolean b;
    public boolean c;
    public final b d;
    public int e;
    public final int f;
    public final int g;
    public final ImageView h;
    public final int i;
    public boolean j;
    public final Handler k;
    public Runnable runnable;

    public c(ImageView imageView0, View.OnClickListener view$OnClickListener0) {
        super();
        this.b = false;
        this.c = false;
        this.e = 0;
        this.h = null;
        this.k = new Handler();
        this.runnable = new m(this, 19);
        this.h = imageView0;
        this.a = view$OnClickListener0;
        imageView0.setOnClickListener(new f(this, 29));
        imageView0.setVisibility(8);
        this.f = z0.dp2px(10);
        this.g = z0.getContentsHeight() / 10;
        this.i = z0.dp2px(0x30);
        this.d = new b();
        this.hideView();
    }

    public final void a() {
        Runnable runnable0 = this.runnable;
        if(runnable0 != null) {
            this.k.removeCallbacks(runnable0);
        }
        this.h.animate().cancel();
        this.c = true;
        ViewPropertyAnimator viewPropertyAnimator0 = this.h.animate().alpha(1.0f).translationY(0.0f).setInterpolator(this.d).setDuration(200L);
        viewPropertyAnimator0.setListener(new t9.b(this));
        viewPropertyAnimator0.start();
    }

    public void hideView() {
        Runnable runnable0 = this.runnable;
        if(runnable0 != null) {
            this.k.removeCallbacks(runnable0);
        }
        this.h.animate().cancel();
        this.b = true;
        ViewPropertyAnimator viewPropertyAnimator0 = this.h.animate().alpha(0.0f).setInterpolator(this.d).setDuration(400L);
        viewPropertyAnimator0.setListener(new a(this));
        viewPropertyAnimator0.start();
    }

    public void noUseAutoHide() {
        this.j = true;
    }

    public void onScroll(int v, int v1) {
        int v2 = v - v1;
        int v3 = this.e + v2;
        this.e = v3;
        if(v == 0) {
            this.e = 0;
            this.hideView();
            return;
        }
        ImageView imageView0 = this.h;
        if((v2 > 0 && v3 < 0 || v2 < 0 && v3 > 0) && !this.b && !this.c) {
            this.e = 0;
            imageView0.animate().cancel();
            return;
        }
        if(v2 != 0 && v3 < -this.f && !this.c) {
            if(imageView0.getVisibility() == 0) {
                Runnable runnable0 = this.runnable;
                if(runnable0 != null) {
                    this.k.removeCallbacks(runnable0);
                }
                this.k.postDelayed(this.runnable, 4000L);
                return;
            }
            imageView0.setTranslationY(((float)this.i));
            this.a();
            return;
        }
        if(v3 > this.g && imageView0.getVisibility() == 0 && !this.b) {
            this.hideView();
        }
    }

    public void showViewWhenNotVisible() {
        if(this.h.getVisibility() != 0) {
            this.a();
        }
    }
}

