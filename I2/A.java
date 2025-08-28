package i2;

import android.graphics.Bitmap;
import coil.memory.MemoryCache.Key;
import java.util.Map;
import java.util.Set;
import kotlin.collections.T0;

public final class a implements q {
    public final r a;

    public a(r r0) {
        super();
        this.a = r0;
    }

    @Override  // i2.q
    public void clearMemory() {
    }

    @Override  // i2.q
    public f get(MemoryCache.Key memoryCache$Key0) {
        return null;
    }

    @Override  // i2.q
    public Set getKeys() {
        return T0.emptySet();
    }

    @Override  // i2.q
    public int getMaxSize() {
        return 0;
    }

    @Override  // i2.q
    public int getSize() {
        return 0;
    }

    @Override  // i2.q
    public boolean remove(MemoryCache.Key memoryCache$Key0) {
        return false;
    }

    @Override  // i2.q
    public void set(MemoryCache.Key memoryCache$Key0, Bitmap bitmap0, Map map0) {
        int v = coil.util.a.getAllocationByteCountCompat(bitmap0);
        this.a.set(memoryCache$Key0, bitmap0, map0, v);
    }

    @Override  // i2.q
    public void trimMemory(int v) {
    }
}

