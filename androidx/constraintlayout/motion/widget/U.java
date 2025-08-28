package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import java.util.HashMap;

public interface u extends G, a {
    @Override  // androidx.constraintlayout.motion.widget.a
    float getProgress();

    boolean isDecorator();

    boolean isUseOnHide();

    boolean isUsedOnShow();

    void onFinishedMotionScene(H arg1);

    void onPostDraw(Canvas arg1);

    void onPreDraw(Canvas arg1);

    void onPreSetup(H arg1, HashMap arg2);

    @Override  // androidx.constraintlayout.motion.widget.G
    void onTransitionChange(H arg1, int arg2, int arg3, float arg4);

    @Override  // androidx.constraintlayout.motion.widget.G
    void onTransitionCompleted(H arg1, int arg2);

    @Override  // androidx.constraintlayout.motion.widget.G
    void onTransitionStarted(H arg1, int arg2, int arg3);

    @Override  // androidx.constraintlayout.motion.widget.G
    void onTransitionTrigger(H arg1, int arg2, boolean arg3, float arg4);

    @Override  // androidx.constraintlayout.motion.widget.a
    void setProgress(float arg1);
}

