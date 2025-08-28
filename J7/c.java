package j7;

import dagger.hilt.android.lifecycle.a;
import dagger.hilt.android.lifecycle.b;

public interface c extends b {
    @Override  // dagger.hilt.android.lifecycle.b
    void addOnClearedListener(a arg1);

    @Override  // dagger.hilt.android.lifecycle.b
    void removeOnClearedListener(a arg1);
}

