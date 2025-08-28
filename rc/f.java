package rc;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import net.daum.android.cafe.N0;
import net.daum.android.cafe.util.z0;

public final class f {
    public static final int ANIMATION_TIME_LONG = 800;
    public static final int ANIMATION_TIME_MEDIUM = 400;
    public static final int ANIMATION_TIME_SHORT = 200;
    public static final int ANIMATION_TIME_TOO_SHORT = 50;
    public int a;

    public f() {
        super();
        this.a = 400;
    }

    public static boolean a(View view0) {
        return view0 == null || view0.getVisibility() == 8;
    }

    public void fadeIn(View view0, boolean z) {
        if(view0 == null) {
            return;
        }
        view0.animate().alpha((z ? 1.0f : 0.0f)).setDuration(((long)this.a)).setListener(new e(view0, z)).start();
    }

    public void fadeInfromBottom(View view0, boolean z) {
        if(view0 == null) {
            return;
        }
        view0.animate().alpha((z ? 1.0f : 0.0f)).translationY(((float)z0.dp2px((z ? 0 : 7)))).setDuration(((long)this.a)).setListener(new d(view0, z)).start();
    }

    public void fadeOutHold(View view0, boolean z) {
        this.fadeOutHold(view0, z, null);
    }

    public void fadeOutHold(View view0, boolean z, a a0) {
        if(f.a(view0)) {
            return;
        }
        Animation animation0 = AnimationUtils.loadAnimation(view0.getContext(), (z ? N0.fadeout_to_invisiable : N0.fadein_from_invisiable));
        animation0.setDuration(((long)this.a));
        if(a0 != null) {
            animation0.setAnimationListener(new c());  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        view0.startAnimation(animation0);
    }

    public void fadeOutToBottom(View view0, boolean z) {
        this.fadeOutToBottom(view0, z, null);
    }

    public void fadeOutToBottom(View view0, boolean z, a a0) {
        if(f.a(view0)) {
            return;
        }
        Animation animation0 = AnimationUtils.loadAnimation(view0.getContext(), (z ? N0.fadeout_to_bottom : N0.fadein_from_bottom));
        animation0.setDuration(((long)this.a));
        if(a0 != null) {
            animation0.setAnimationListener(new b());  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        view0.startAnimation(animation0);
    }

    public void fadeOutToLeft(View view0, boolean z) {
        if(f.a(view0)) {
            return;
        }
        Animation animation0 = AnimationUtils.loadAnimation(view0.getContext(), (z ? N0.fadeout_to_left : N0.fadein_from_left));
        animation0.setDuration(((long)this.a));
        view0.startAnimation(animation0);
    }

    public void fadeOutToRight(View view0, boolean z) {
        if(f.a(view0)) {
            return;
        }
        Animation animation0 = AnimationUtils.loadAnimation(view0.getContext(), (z ? N0.fadeout_to_right : N0.fadein_from_right));
        animation0.setDuration(((long)this.a));
        view0.startAnimation(animation0);
    }

    public void scrollIn(View view0, boolean z) {
        if(view0 == null) {
            return;
        }
        view0.animate().translationY(((float)z0.dp2px((z ? -7 : 0)))).setDuration(((long)this.a)).start();
    }

    public void setCustomAnimationTime(int v) {
        this.a = v;
    }
}

