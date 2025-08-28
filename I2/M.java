package i2;

import android.graphics.Bitmap;
import coil.memory.MemoryCache.Key;
import coil.util.a;
import java.util.Map;
import java.util.Set;

public final class m implements q {
    public final r a;
    public final l b;

    public m(int v, r r0) {
        super();
        this.a = r0;
        this.b = new l(v, this);
    }

    public static final r access$getWeakMemoryCache$p(m m0) {
        return m0.a;
    }

    @Override  // i2.q
    public void clearMemory() {
        this.b.evictAll();
    }

    @Override  // i2.q
    public f get(MemoryCache.Key memoryCache$Key0) {
        k k0 = (k)this.b.get(memoryCache$Key0);
        return k0 == null ? null : new f(k0.getBitmap(), k0.getExtras());
    }

    @Override  // i2.q
    public Set getKeys() {
        return this.b.snapshot().keySet();
    }

    @Override  // i2.q
    public int getMaxSize() {
        return this.b.maxSize();
    }

    @Override  // i2.q
    public int getSize() {
        return this.b.size();
    }

    @Override  // i2.q
    public boolean remove(MemoryCache.Key memoryCache$Key0) {
        return this.b.remove(memoryCache$Key0) != null;
    }

    @Override  // i2.q
    public void set(MemoryCache.Key memoryCache$Key0, Bitmap bitmap0, Map map0) {
        int v = a.getAllocationByteCountCompat(bitmap0);
        int v1 = this.getMaxSize();
        l l0 = this.b;
        if(v <= v1) {
            l0.put(memoryCache$Key0, new k(bitmap0, map0, v));
            return;
        }
        l0.remove(memoryCache$Key0);
        this.a.set(memoryCache$Key0, bitmap0, map0, v);
    }

    @Override  // i2.q
    public void trimMemory(int v) {
        if(v >= 40) {
            this.clearMemory();
            return;
        }
        if(10 <= v && v < 20) {
            int v1 = this.getSize();
            this.b.trimToSize(v1 / 2);
        }
    }
}

