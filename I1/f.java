package I1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;

public final class f extends AnimatorListenerAdapter {
    public final i b;

    public f(i i0) {
        this.b = i0;
        super();
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationEnd(Animator animator0) {
        i i0 = this.b;
        ArrayList arrayList0 = new ArrayList(i0.f);
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((c)arrayList0.get(v1)).onAnimationEnd(i0);
        }
    }

    @Override  // android.animation.AnimatorListenerAdapter
    public void onAnimationStart(Animator animator0) {
        i i0 = this.b;
        ArrayList arrayList0 = new ArrayList(i0.f);
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((c)arrayList0.get(v1)).onAnimationStart(i0);
        }
    }
}

