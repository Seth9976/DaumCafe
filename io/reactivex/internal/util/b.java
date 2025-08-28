package io.reactivex.internal.util;

import A7.d;
import io.reactivex.internal.functions.M;
import oe.c;
import v7.H;

public final class b {
    public final int a;
    public final Object[] b;
    public Object[] c;
    public int d;

    public b(int v) {
        super();
        this.a = v;
        Object[] arr_object = new Object[v + 1];
        this.b = arr_object;
        this.c = arr_object;
    }

    public boolean accept(c c0) {
        for(Object[] arr_object = this.b; true; arr_object = (Object[])arr_object[v1]) {
            if(arr_object == null) {
                break;
            }
            for(int v = 0; true; ++v) {
                int v1 = this.a;
                if(v >= v1) {
                    break;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    break;
                }
                if(NotificationLite.acceptFull(object0, c0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean accept(H h0) {
        for(Object[] arr_object = this.b; true; arr_object = (Object[])arr_object[v1]) {
            if(arr_object == null) {
                break;
            }
            for(int v = 0; true; ++v) {
                int v1 = this.a;
                if(v >= v1) {
                    break;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    break;
                }
                if(NotificationLite.acceptFull(object0, h0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void add(Object object0) {
        int v = this.d;
        int v1 = this.a;
        if(v == v1) {
            Object[] arr_object = new Object[v1 + 1];
            this.c[v1] = arr_object;
            this.c = arr_object;
            v = 0;
        }
        this.c[v] = object0;
        this.d = v + 1;
    }

    public void forEachWhile(a a0) {
        for(Object[] arr_object = this.b; arr_object != null; arr_object = (Object[])arr_object[v1]) {
            for(int v = 0; true; ++v) {
                int v1 = this.a;
                if(v >= v1) {
                    break;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    break;
                }
                if(a0.test(object0)) {
                    return;
                }
            }
        }
    }

    public void forEachWhile(Object object0, d d0) {
        int v;
        Object[] arr_object;
        for(arr_object = this.b; true; arr_object = (Object[])arr_object[v1]) {
            v = 0;
        label_2:
            int v1 = this.a;
            if(v < v1) {
                break;
            }
        }
        Object object1 = arr_object[v];
        if(object1 == null) {
            return;
        }
        if(!((M)d0).test(object0, object1)) {
            ++v;
            goto label_2;
        }
    }

    public void setFirst(Object object0) {
        this.b[0] = object0;
    }
}

