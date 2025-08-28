package W2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class o {
    public final LinkedHashMap a;
    public final long b;
    public long c;
    public long d;

    public o(long v) {
        super();
        this.a = new LinkedHashMap(100, 0.75f, true);
        this.b = v;
        this.c = v;
    }

    public int a(Object object0) {
        return 1;
    }

    public void b(Object object0, Object object1) {
    }

    public final void c(long v) {
        __monitor_enter(this);
        while(this.d > v) {
            try {
                Iterator iterator0 = this.a.entrySet().iterator();
                Object object0 = iterator0.next();
                n n0 = (n)((Map.Entry)object0).getValue();
                this.d -= (long)n0.b;
                Object object1 = ((Map.Entry)object0).getKey();
                iterator0.remove();
                this.b(object1, n0.a);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
    }

    public void clearMemory() {
        this.c(0L);
    }

    public boolean contains(Object object0) {
        boolean z;
        __monitor_enter(this);
        try {
            z = this.a.containsKey(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }

    public Object get(Object object0) {
        Object object1;
        __monitor_enter(this);
        try {
            n n0 = (n)this.a.get(object0);
            object1 = n0 == null ? null : n0.a;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object1;
    }

    public long getCurrentSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d;
    }

    public long getMaxSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.c;
    }

    public Object put(Object object0, Object object1) {
        Object object2;
        __monitor_enter(this);
        try {
            int v = this.a(object1);
            object2 = null;
            if(Long.compare(v, this.c) < 0) {
                if(object1 != null) {
                    this.d += (long)v;
                }
                n n0 = object1 == null ? null : new n(object1, v);
                n n1 = (n)this.a.put(object0, n0);
                if(n1 != null) {
                    this.d -= (long)n1.b;
                    if(!n1.a.equals(object1)) {
                        this.b(object0, n1.a);
                    }
                }
                this.c(this.c);
                if(n1 != null) {
                    object2 = n1.a;
                }
                goto label_15;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        return object2;
        try {
        label_17:
            this.b(object0, object1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return null;
    }

    public Object remove(Object object0) {
        n n0;
        __monitor_enter(this);
        try {
            n0 = (n)this.a.remove(object0);
            if(n0 != null) {
                this.d -= (long)n0.b;
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return n0.a;
    label_10:
        __monitor_exit(this);
        return null;
    }

    public void setSizeMultiplier(float f) {
        __monitor_enter(this);
        try {
            if(f < 0.0f) {
                throw new IllegalArgumentException("Multiplier must be >= 0");
            }
            long v = (long)Math.round(((float)this.b) * f);
            this.c = v;
            this.c(v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

