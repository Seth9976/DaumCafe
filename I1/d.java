package I1;

import android.graphics.drawable.Animatable;

public interface d extends Animatable {
    void clearAnimationCallbacks();

    void registerAnimationCallback(c arg1);

    boolean unregisterAnimationCallback(c arg1);
}

