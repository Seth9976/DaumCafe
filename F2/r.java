package F2;

import D2.m;
import com.bumptech.glide.load.engine.X;

public interface r {
    void clearMemory();

    long getCurrentSize();

    long getMaxSize();

    X put(m arg1, X arg2);

    X remove(m arg1);

    void setResourceRemovedListener(q arg1);

    void setSizeMultiplier(float arg1);

    void trimMemory(int arg1);
}

