package U6;

import android.animation.Animator;
import com.kakao.emoticon.ui.GuideView;

public final class i extends j {
    public final GuideView b;

    public i(GuideView guideView0) {
        super();
        this.b = guideView0;
    }

    @Override  // U6.j
    public void onAnimationEnd(Animator animator0) {
        this.b.setVisibility(8);
    }
}

