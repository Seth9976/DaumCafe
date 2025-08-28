package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.a;
import java.util.concurrent.Executor;

public interface H {
    void registerLayoutChangeCallback(Activity arg1, Executor arg2, a arg3);

    void unregisterLayoutChangeCallback(a arg1);
}

