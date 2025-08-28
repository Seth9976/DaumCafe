package i2;

import androidx.collection.K;
import coil.memory.MemoryCache.Key;

public final class l extends K {
    public final m j;

    public l(int v, m m0) {
        this.j = m0;
        super(v);
    }

    @Override  // androidx.collection.K
    public void entryRemoved(boolean z, Object object0, Object object1, Object object2) {
        k k0 = (k)object2;
        m.access$getWeakMemoryCache$p(this.j).set(((MemoryCache.Key)object0), ((k)object1).getBitmap(), ((k)object1).getExtras(), ((k)object1).getSize());
    }

    @Override  // androidx.collection.K
    public int sizeOf(Object object0, Object object1) {
        MemoryCache.Key memoryCache$Key0 = (MemoryCache.Key)object0;
        return ((k)object1).getSize();
    }
}

