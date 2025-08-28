package androidx.compose.material3.pulltorefresh;

import kotlin.coroutines.d;

public interface b {
    Object animateToHidden(d arg1);

    Object animateToThreshold(d arg1);

    float getDistanceFraction();

    default boolean isAnimating() {
        return false;
    }

    Object snapTo(float arg1, d arg2);
}

