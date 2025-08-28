package Pd;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.Animation;
import android.widget.ListView;
import net.daum.android.cafe.widget.slideexpandablelistview.b;

public final class c implements Animation.AnimationListener {
    public final int a;
    public final View b;
    public final b c;

    public c(int v, View view0, b b0) {
        super();
        this.c = b0;
        this.a = v;
        this.b = view0;
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation0) {
        if(this.a == 0) {
            b b0 = this.c;
            ViewGroup viewGroup0 = b0.h;
            if(viewGroup0 instanceof ListView) {
                int v = this.b.getBottom();
                Rect rect0 = new Rect();
                boolean z = this.b.getGlobalVisibleRect(rect0);
                Rect rect1 = new Rect();
                ((ListView)viewGroup0).getGlobalVisibleRect(rect1);
                if(!z) {
                    ((ListView)viewGroup0).smoothScrollBy(v, b0.getAnimationDuration());
                    return;
                }
                if(rect1.bottom == rect0.bottom) {
                    ((ListView)viewGroup0).smoothScrollBy(v, b0.getAnimationDuration());
                }
            }
        }
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation0) {
    }

    @Override  // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation0) {
    }
}

