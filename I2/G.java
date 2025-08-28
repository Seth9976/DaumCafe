package i2;

import coil.memory.MemoryCache.Key;
import java.util.Set;

public interface g {
    void clear();

    f get(MemoryCache.Key arg1);

    Set getKeys();

    int getMaxSize();

    int getSize();

    boolean remove(MemoryCache.Key arg1);

    void set(MemoryCache.Key arg1, f arg2);

    void trimMemory(int arg1);
}

