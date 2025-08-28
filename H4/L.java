package h4;

import java.util.Arrays;

public final class l implements b {
    public final boolean a;
    public final int b;
    public final byte[] c;
    public final a[] d;
    public int e;
    public int f;
    public int g;
    public a[] h;

    public l(boolean z, int v) {
        this(z, v, 0);
    }

    public l(boolean z, int v, int v1) {
        super();
        j4.a.checkArgument(v > 0);
        j4.a.checkArgument(v1 >= 0);
        this.a = z;
        this.b = v;
        this.g = v1;
        this.h = new a[v1 + 100];
        if(v1 > 0) {
            this.c = new byte[v1 * v];
            for(int v2 = 0; v2 < v1; ++v2) {
                a[] arr_a = this.h;
                arr_a[v2] = new a(this.c, v2 * v);
            }
        }
        else {
            this.c = null;
        }
        this.d = new a[1];
    }

    @Override  // h4.b
    public a allocate() {
        a a0;
        __monitor_enter(this);
        try {
            ++this.f;
            int v = this.g;
            if(v > 0) {
                a[] arr_a = this.h;
                this.g = v - 1;
                a0 = arr_a[v - 1];
                arr_a[v - 1] = null;
            }
            else {
                a0 = new a(new byte[this.b], 0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return a0;
    }

    @Override  // h4.b
    public int getIndividualAllocationLength() {
        return this.b;
    }

    @Override  // h4.b
    public int getTotalBytesAllocated() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.f * this.b;
    }

    @Override  // h4.b
    public void release(a a0) {
        __monitor_enter(this);
        try {
            this.d[0] = a0;
            this.release(this.d);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // h4.b
    public void release(a[] arr_a) {
        __monitor_enter(this);
        try {
            int v = this.g;
            a[] arr_a1 = this.h;
            if(arr_a.length + v >= arr_a1.length) {
                this.h = (a[])Arrays.copyOf(arr_a1, Math.max(arr_a1.length * 2, v + arr_a.length));
            }
            for(int v1 = 0; v1 < arr_a.length; ++v1) {
                int v2 = this.g;
                this.g = v2 + 1;
                this.h[v2] = arr_a[v1];
            }
            this.f -= arr_a.length;
            this.notifyAll();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void reset() {
        __monitor_enter(this);
        try {
            if(this.a) {
                this.setTargetBufferSize(0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void setTargetBufferSize(int v) {
        __monitor_enter(this);
        try {
            boolean z = v < this.e;
            this.e = v;
            if(z) {
                this.trim();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // h4.b
    public void trim() {
        int v1;
        int v;
        __monitor_enter(this);
        try {
            v = 0;
            v1 = Math.max(0, (this.e + this.b - 1) / this.b - this.f);
            int v2 = this.g;
            if(v1 < v2) {
                if(this.c != null) {
                    int v3 = v2 - 1;
                    while(true) {
                        if(v > v3) {
                            goto label_23;
                        }
                        a[] arr_a = this.h;
                        a a0 = arr_a[v];
                        byte[] arr_b = this.c;
                        if(a0.data == arr_b) {
                            ++v;
                        }
                        else {
                            a a1 = arr_a[v3];
                            if(a1.data == arr_b) {
                                arr_a[v] = a1;
                                arr_a[v3] = a0;
                                --v3;
                                ++v;
                            }
                            else {
                                --v3;
                            }
                        }
                    }
                }
                goto label_27;
            }
            goto label_35;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_23:
        v1 = Math.max(v1, v);
        if(v1 >= this.g) {
            __monitor_exit(this);
            return;
        }
        try {
        label_27:
            Arrays.fill(this.h, v1, this.g, null);
            this.g = v1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return;
    label_35:
        __monitor_exit(this);
    }
}

