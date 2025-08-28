package com.kakao.adfit.q;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class c {
    class a implements Comparator {
        public a() {
            super();
        }

        public int a(byte[] arr_b, byte[] arr_b1) {
            return arr_b.length - arr_b1.length;
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.a(((byte[])object0), ((byte[])object1));
        }
    }

    private final List a;
    private final List b;
    private int c;
    private final int d;
    protected static final Comparator e;

    static {
        c.e = new a();
    }

    public c(int v) {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList(0x40);
        this.c = 0;
        this.d = v;
    }

    private void a() {
        __monitor_enter(this);
        while(this.c > this.d) {
            try {
                byte[] arr_b = (byte[])this.a.remove(0);
                this.b.remove(arr_b);
                this.c -= arr_b.length;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
    }

    public void a(byte[] arr_b) {
        __monitor_enter(this);
        try {
            if(arr_b != null && arr_b.length <= this.d) {
                this.a.add(arr_b);
                int v = Collections.binarySearch(this.b, arr_b, c.e);
                if(v < 0) {
                    v = -v - 1;
                }
                this.b.add(v, arr_b);
                this.c += arr_b.length;
                this.a();
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        return;
    label_15:
        __monitor_exit(this);
    }

    public byte[] a(int v) {
        byte[] arr_b1;
        byte[] arr_b;
        __monitor_enter(this);
        try {
            int v1 = 0;
            while(true) {
                if(v1 >= this.b.size()) {
                    goto label_12;
                }
                arr_b = (byte[])this.b.get(v1);
                if(arr_b.length >= v) {
                    this.c -= arr_b.length;
                    this.b.remove(v1);
                    this.a.remove(arr_b);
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
        return arr_b;
        try {
        label_12:
            arr_b1 = new byte[v];
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return arr_b1;
    }
}

