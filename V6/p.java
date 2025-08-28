package V6;

import B6.b;
import B6.c;
import B6.e;
import B6.f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout.LayoutParams;
import com.kakao.emoticon.util.ActionTracker;
import u0.h;

public final class p implements t {
    public final Context a;
    public final ViewGroup b;
    public View c;
    public View d;
    public boolean e;
    public boolean f;
    public View g;
    public AnimatorSet h;
    public AnimatorSet i;
    public AnimatorSet j;
    public boolean k;

    public p(Context context0, ViewGroup viewGroup0) {
        super();
        this.a = context0;
        this.b = viewGroup0;
    }

    @Override  // V6.t
    public void onItemClear() {
        this.f = false;
        View view0 = this.c;
        if(view0 != null) {
            view0.setVisibility(8);
        }
        if(this.g != null && this.g.getParent() != null) {
            ((ViewGroup)this.g.getParent()).removeView(this.g);
        }
        this.g = null;
    }

    @Override  // V6.t
    public boolean onItemSelected() {
        this.f = true;
        this.e = false;
        Context context0 = this.a;
        if(this.g == null) {
            View view0 = LayoutInflater.from(context0).inflate(f.layout_tab_menu, null);
            this.g = view0;
            this.d = view0.findViewById(e.rl_emoticon_tab_trash);
            ValueAnimator valueAnimator0 = ValueAnimator.ofInt(new int[]{((int)context0.getResources().getDimension(c.emoticon_tab_trash_start)), ((int)context0.getResources().getDimension(c.emoticon_tab_trash_default))}).setDuration(200L);
            valueAnimator0.addUpdateListener(new n(this, 2));
            AnimatorSet animatorSet0 = new AnimatorSet();
            this.h = animatorSet0;
            animatorSet0.playTogether(new Animator[]{valueAnimator0});
            this.h.setInterpolator(new OvershootInterpolator());
            this.h.addListener(new o(this));
        }
        AnimatorSet animatorSet1 = this.h;
        if(animatorSet1 != null) {
            animatorSet1.cancel();
        }
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(((int)context0.getResources().getDimension(c.emoticon_tab_trash_area)), ((int)context0.getResources().getDimension(c.emoticon_tab_trash_area)));
        ViewGroup viewGroup0 = this.b;
        frameLayout$LayoutParams0.topMargin = (viewGroup0.getHeight() - context0.getResources().getDimensionPixelSize(c.emoticon_tab_trash_default)) / 2;
        frameLayout$LayoutParams0.gravity = 1;
        try {
            if(this.g.getParent() != null) {
                ((ViewGroup)this.g.getParent()).removeView(this.g);
            }
            viewGroup0.addView(this.g, 3, frameLayout$LayoutParams0);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return false;
        }
        this.h.start();
        View view1 = viewGroup0.findViewById(e.v_content_dim);
        this.c = view1;
        view1.setVisibility(0);
        ActionTracker.pushLog("A001", "12", null);
        return true;
    }

    @Override  // V6.t
    public void onTrashHover(boolean z) {
        if(this.f && this.k) {
            Context context0 = this.a;
            if(z && !this.e) {
                this.e = true;
                AnimatorSet animatorSet0 = this.i;
                if(animatorSet0 == null) {
                    int v = h.getColor(context0, b.emoticon_tab_trash_n);
                    int v1 = h.getColor(context0, b.emoticon_tab_trash_p);
                    ValueAnimator valueAnimator0 = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{v, v1});
                    valueAnimator0.setDuration(100L);
                    valueAnimator0.addUpdateListener(new n(this, 0));
                    AnimatorSet animatorSet1 = new AnimatorSet();
                    this.i = animatorSet1;
                    animatorSet1.playTogether(new Animator[]{valueAnimator0});
                    this.i.setInterpolator(new LinearInterpolator());
                }
                else {
                    animatorSet0.cancel();
                }
                this.i.start();
                return;
            }
            if(!z && this.e) {
                this.e = false;
                AnimatorSet animatorSet2 = this.j;
                if(animatorSet2 == null) {
                    int v2 = h.getColor(context0, b.emoticon_tab_trash_p);
                    int v3 = h.getColor(context0, b.emoticon_tab_trash_n);
                    ValueAnimator valueAnimator1 = ValueAnimator.ofObject(new ArgbEvaluator(), new Object[]{v2, v3});
                    valueAnimator1.setDuration(100L);
                    valueAnimator1.addUpdateListener(new n(this, 1));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    this.j = animatorSet3;
                    animatorSet3.playTogether(new Animator[]{valueAnimator1});
                    this.j.setInterpolator(new LinearInterpolator());
                }
                else {
                    animatorSet2.cancel();
                }
                this.j.start();
            }
        }
    }
}

