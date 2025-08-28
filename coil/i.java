package coil;

import coil.request.b;
import coil.request.d;
import coil.request.l;
import i2.g;

public interface i {
    d enqueue(l arg1);

    Object execute(l arg1, kotlin.coroutines.d arg2);

    c getComponents();

    b getDefaults();

    coil.disk.d getDiskCache();

    g getMemoryCache();

    ImageLoader.Builder newBuilder();

    void shutdown();
}

