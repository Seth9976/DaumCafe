package i2;

import coil.memory.MemoryCache.Key;
import coil.util.c;
import java.util.Map;
import java.util.Set;
import kotlin.collections.U0;

public final class j implements g {
    public final q a;
    public final r b;

    public j(q q0, r r0) {
        super();
        this.a = q0;
        this.b = r0;
    }

    @Override  // i2.g
    public void clear() {
        this.a.clearMemory();
        this.b.clearMemory();
    }

    @Override  // i2.g
    public f get(MemoryCache.Key memoryCache$Key0) {
        f f0 = this.a.get(memoryCache$Key0);
        return f0 == null ? this.b.get(memoryCache$Key0) : f0;
    }

    @Override  // i2.g
    public Set getKeys() {
        return U0.plus(this.a.getKeys(), this.b.getKeys());
    }

    @Override  // i2.g
    public int getMaxSize() {
        return this.a.getMaxSize();
    }

    @Override  // i2.g
    public int getSize() {
        return this.a.getSize();
    }

    // 去混淆评级： 低(20)
    @Override  // i2.g
    public boolean remove(MemoryCache.Key memoryCache$Key0) {
        return this.a.remove(memoryCache$Key0) || this.b.remove(memoryCache$Key0);
    }

    @Override  // i2.g
    public void set(MemoryCache.Key memoryCache$Key0, f f0) {
        MemoryCache.Key memoryCache$Key1 = MemoryCache.Key.copy$default(memoryCache$Key0, null, c.toImmutableMap(memoryCache$Key0.getExtras()), 1, null);
        Map map0 = c.toImmutableMap(f0.getExtras());
        this.a.set(memoryCache$Key1, f0.getBitmap(), map0);
    }

    @Override  // i2.g
    public void trimMemory(int v) {
        this.a.trimMemory(v);
        this.b.trimMemory(v);
    }
}

