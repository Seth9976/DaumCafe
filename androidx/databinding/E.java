package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

public class e implements Cloneable {
    public ArrayList b;
    public long c;
    public long[] d;
    public int e;
    public final d f;

    public e(d d0) {
        super();
        this.b = new ArrayList();
        this.c = 0L;
        this.f = d0;
    }

    public final boolean a(int v) {
        if(v < 0x40) {
            return (1L << v & this.c) != 0L;
        }
        long[] arr_v = this.d;
        if(arr_v == null) {
            return false;
        }
        int v1 = v / 0x40 - 1;
        return v1 < arr_v.length ? (1L << v % 0x40 & arr_v[v1]) != 0L : false;
    }

    public void add(Object object0) {
        __monitor_enter(this);
        try {
            if(object0 == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int v = this.b.lastIndexOf(object0);
            if(v < 0 || this.a(v)) {
                this.b.add(object0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b(Object object0, int v, Object object1, int v1, int v2, long v3) {
        long v4 = 1L;
        while(v1 < v2) {
            if((v3 & v4) == 0L) {
                Object object2 = this.b.get(v1);
                this.f.onNotifyCallback(object2, object0, v, object1);
            }
            v4 <<= 1;
            ++v1;
        }
    }

    public final void c(int v, Object object0, int v1, Object object1) {
        if(v1 < 0) {
            this.b(object0, v, object1, 0, Math.min(0x40, this.b.size()), this.c);
            return;
        }
        long v2 = this.d[v1];
        int v3 = (v1 + 1) * 0x40;
        int v4 = Math.min(this.b.size(), v3 + 0x40);
        this.c(v, object0, v1 - 1, object1);
        this.b(object0, v, object1, v3, v4, v2);
    }

    public void clear() {
        __monitor_enter(this);
        try {
            if(this.e == 0) {
                this.b.clear();
            }
            else if(!this.b.isEmpty()) {
                for(int v = this.b.size() - 1; v >= 0; --v) {
                    this.e(v);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public e clone() {
        CloneNotSupportedException cloneNotSupportedException1;
        e e0;
        __monitor_enter(this);
        try {
            try {
                e0 = null;
                e0 = (e)super.clone();
            }
            catch(CloneNotSupportedException cloneNotSupportedException0) {
                cloneNotSupportedException1 = cloneNotSupportedException0;
                cloneNotSupportedException1.printStackTrace();
                __monitor_exit(this);
                return e0;
            }
            try {
                e0.c = 0L;
                e0.d = null;
                int v = 0;
                e0.e = 0;
                e0.b = new ArrayList();
                int v1 = this.b.size();
                while(true) {
                    if(v >= v1) {
                        goto label_24;
                    }
                    if(!this.a(v)) {
                        e0.b.add(this.b.get(v));
                    }
                    ++v;
                }
            }
            catch(CloneNotSupportedException cloneNotSupportedException1) {
            }
            cloneNotSupportedException1.printStackTrace();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_24:
        __monitor_exit(this);
        return e0;
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public ArrayList copyCallbacks() {
        ArrayList arrayList0;
        __monitor_enter(this);
        try {
            arrayList0 = new ArrayList(this.b.size());
            int v = this.b.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(!this.a(v1)) {
                    arrayList0.add(this.b.get(v1));
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arrayList0;
    }

    public void copyCallbacks(List list0) {
        __monitor_enter(this);
        try {
            list0.clear();
            int v = this.b.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(!this.a(v1)) {
                    list0.add(this.b.get(v1));
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void d(int v, long v1) {
        int v2 = v + 0x3F;
        long v3 = 0x8000000000000000L;
        while(v2 >= v) {
            if((v1 & v3) != 0L) {
                this.b.remove(v2);
            }
            v3 >>>= 1;
            --v2;
        }
    }

    public final void e(int v) {
        if(v < 0x40) {
            this.c |= 1L << v;
            return;
        }
        int v1 = v / 0x40 - 1;
        long[] arr_v = this.d;
        if(arr_v == null) {
            this.d = new long[this.b.size() / 0x40];
        }
        else if(arr_v.length <= v1) {
            long[] arr_v1 = new long[this.b.size() / 0x40];
            System.arraycopy(this.d, 0, arr_v1, 0, this.d.length);
            this.d = arr_v1;
        }
        this.d[v1] |= 1L << v % 0x40;
    }

    public boolean isEmpty() {
        int v1;
        __monitor_enter(this);
        try {
            if(this.b.isEmpty()) {
                goto label_2;
            }
            goto label_4;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_2:
        __monitor_exit(this);
        return true;
    label_4:
        if(this.e == 0) {
            __monitor_exit(this);
            return false;
        }
        try {
            int v = this.b.size();
            v1 = 0;
            while(true) {
                if(v1 >= v) {
                    goto label_19;
                }
                if(!this.a(v1)) {
                    break;
                }
                ++v1;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return false;
    label_19:
        __monitor_exit(this);
        return true;
    }

    public void notifyCallbacks(Object object0, int v, Object object1) {
        __monitor_enter(this);
        try {
            ++this.e;
            int v1 = this.b.size();
            int v2 = this.d == null ? -1 : this.d.length - 1;
            this.c(v, object0, v2, object1);
            this.b(object0, v, object1, (v2 + 2) * 0x40, v1, 0L);
            int v3 = this.e - 1;
            this.e = v3;
            if(v3 == 0) {
                long[] arr_v = this.d;
                if(arr_v != null) {
                    for(int v4 = arr_v.length - 1; v4 >= 0; --v4) {
                        long v5 = this.d[v4];
                        if(v5 != 0L) {
                            this.d((v4 + 1) * 0x40, v5);
                            this.d[v4] = 0L;
                        }
                    }
                }
                long v6 = this.c;
                if(v6 != 0L) {
                    this.d(0, v6);
                    this.c = 0L;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void remove(Object object0) {
        __monitor_enter(this);
        try {
            if(this.e == 0) {
                this.b.remove(object0);
            }
            else {
                int v = this.b.lastIndexOf(object0);
                if(v >= 0) {
                    this.e(v);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

