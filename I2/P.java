package i2;

import android.graphics.Bitmap;
import coil.memory.MemoryCache.Key;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.s0;

public final class p implements r {
    public static final n Companion;
    public final LinkedHashMap a;
    public int b;

    static {
        p.Companion = new n(null);
    }

    public p() {
        super();
        this.a = new LinkedHashMap();
    }

    public final void cleanUp$coil_base_release() {
        Bitmap bitmap0;
        this.b = 0;
        Iterator iterator0 = this.a.values().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            ArrayList arrayList0 = (ArrayList)object0;
            if(arrayList0.size() <= 1) {
                o o0 = (o)s0.firstOrNull(arrayList0);
                if(o0 == null) {
                    bitmap0 = null;
                }
                else {
                    WeakReference weakReference0 = o0.getBitmap();
                    if(weakReference0 != null) {
                        bitmap0 = (Bitmap)weakReference0.get();
                    }
                }
                if(bitmap0 != null) {
                    continue;
                }
                iterator0.remove();
            }
            else {
                int v = arrayList0.size();
                int v2 = 0;
                for(int v1 = 0; v1 < v; ++v1) {
                    int v3 = v1 - v2;
                    if(((o)arrayList0.get(v3)).getBitmap().get() == null) {
                        arrayList0.remove(v3);
                        ++v2;
                    }
                }
                if(arrayList0.isEmpty()) {
                    iterator0.remove();
                }
            }
        }
    }

    @Override  // i2.r
    public void clearMemory() {
        __monitor_enter(this);
        try {
            this.b = 0;
            this.a.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // i2.r
    public f get(MemoryCache.Key memoryCache$Key0) {
        f f0;
        __monitor_enter(this);
        try {
            f0 = null;
            ArrayList arrayList0 = (ArrayList)this.a.get(memoryCache$Key0);
            if(arrayList0 != null) {
                int v = arrayList0.size();
                int v1 = 0;
                while(v1 < v) {
                    o o0 = (o)arrayList0.get(v1);
                    Bitmap bitmap0 = (Bitmap)o0.getBitmap().get();
                    f f1 = bitmap0 == null ? null : new f(bitmap0, o0.getExtras());
                    if(f1 == null) {
                        ++v1;
                    }
                    else {
                        f0 = f1;
                        if(true) {
                            break;
                        }
                    }
                }
                int v2 = this.b;
                this.b = v2 + 1;
                if(v2 >= 10) {
                    this.cleanUp$coil_base_release();
                }
                goto label_23;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_23:
        __monitor_exit(this);
        return f0;
    label_25:
        __monitor_exit(this);
        return null;
    }

    public final LinkedHashMap getCache$coil_base_release() {
        return this.a;
    }

    public static void getCache$coil_base_release$annotations() {
    }

    @Override  // i2.r
    public Set getKeys() {
        Set set0;
        __monitor_enter(this);
        try {
            set0 = s0.toSet(this.a.keySet());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return set0;
    }

    @Override  // i2.r
    public boolean remove(MemoryCache.Key memoryCache$Key0) {
        __monitor_enter(this);
        try {
            if(this.a.remove(memoryCache$Key0) == null) {
                goto label_8;
            }
            else {
                goto label_6;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        boolean z = true;
        goto label_9;
    label_8:
        z = false;
    label_9:
        __monitor_exit(this);
        return z;
    }

    @Override  // i2.r
    public void set(MemoryCache.Key memoryCache$Key0, Bitmap bitmap0, Map map0, int v) {
        __monitor_enter(this);
        try {
            LinkedHashMap linkedHashMap0 = this.a;
            Object object0 = linkedHashMap0.get(memoryCache$Key0);
            if(object0 == null) {
                object0 = new ArrayList();
                linkedHashMap0.put(memoryCache$Key0, object0);
            }
            int v1 = System.identityHashCode(bitmap0);
            o o0 = new o(v1, new WeakReference(bitmap0), map0, v);
            int v2 = ((ArrayList)object0).size();
            int v3 = 0;
            while(v3 < v2) {
                o o1 = (o)((ArrayList)object0).get(v3);
                if(v < o1.getSize()) {
                    ++v3;
                    continue;
                }
                if(o1.getIdentityHashCode() != v1 || o1.getBitmap().get() != bitmap0) {
                    ((ArrayList)object0).add(v3, o0);
                }
                else {
                    ((ArrayList)object0).set(v3, o0);
                }
                goto label_21;
            }
            ((ArrayList)object0).add(o0);
        label_21:
            int v4 = this.b;
            this.b = v4 + 1;
            if(v4 >= 10) {
                this.cleanUp$coil_base_release();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // i2.r
    public void trimMemory(int v) {
        __monitor_enter(this);
        try {
            if(v >= 10 && v != 20) {
                this.cleanUp$coil_base_release();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

