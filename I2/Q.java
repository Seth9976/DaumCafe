package i2;

import android.graphics.Bitmap;
import coil.memory.MemoryCache.Key;
import java.util.Map;
import java.util.Set;

public interface q {
    void clearMemory();

    f get(MemoryCache.Key arg1);

    Set getKeys();

    int getMaxSize();

    int getSize();

    boolean remove(MemoryCache.Key arg1);

    void set(MemoryCache.Key arg1, Bitmap arg2, Map arg3);

    void trimMemory(int arg1);
}

