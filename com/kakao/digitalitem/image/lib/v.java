package com.kakao.digitalitem.image.lib;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import java.util.LinkedList;

public final class v {
    public final LinkedList a;
    public final int b;
    public final Bitmap.Config c;

    public v(int v, Bitmap.Config bitmap$Config0) {
        super();
        this.b = v;
        this.c = bitmap$Config0;
        this.a = new LinkedList();
    }

    public void clear() {
        LinkedList linkedList0 = this.a;
        __monitor_enter(linkedList0);
        try {
            this.a.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(linkedList0);
            throw throwable0;
        }
        __monitor_exit(linkedList0);
    }

    public Bitmap getBitmap(int v, int v1) {
        Bitmap bitmap0;
        int v2;
        LinkedList linkedList0 = this.a;
        __monitor_enter(linkedList0);
        try {
            v2 = this.a.size() - 1;
            while(true) {
            label_3:
                if(v2 < 0) {
                    goto label_15;
                }
                bitmap0 = (Bitmap)this.a.get(v2);
                if(bitmap0.getWidth() == v && bitmap0.getHeight() == v1) {
                    this.a.remove(v2);
                    if(!bitmap0.isRecycled()) {
                        break;
                    }
                }
                --v2;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(linkedList0);
            throw throwable0;
        }
        __monitor_exit(linkedList0);
        return bitmap0;
        try {
            --v2;
            goto label_3;
        }
        catch(Throwable throwable0) {
            __monitor_exit(linkedList0);
            throw throwable0;
        }
    label_15:
        __monitor_exit(linkedList0);
        try {
            return Bitmap.createBitmap(v, v1, this.c);
        }
        catch(OutOfMemoryError unused_ex) {
            this.clear();
            F.gc();
            return null;
        }
    }

    public Bitmap getCleanBitmap(int v, int v1) {
        Bitmap bitmap0 = this.getBitmap(v, v1);
        if(bitmap0 != null) {
            bitmap0.eraseColor(0);
            return bitmap0;
        }
        return null;
    }

    public static v getInstance() {
        return u.a;
    }

    public static v newInstance(int v, Bitmap.Config bitmap$Config0) {
        if(v <= 0) {
            v = 10;
        }
        return new v(v, bitmap$Config0);
    }

    public void returnBitmap(Bitmap bitmap0) {
        if(bitmap0 != null && !bitmap0.isRecycled()) {
            LinkedList linkedList0 = this.a;
            __monitor_enter(linkedList0);
            try {
                if(this.a.size() >= this.b) {
                    this.a.removeFirst();
                }
                this.a.addLast(bitmap0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(linkedList0);
                throw throwable0;
            }
            __monitor_exit(linkedList0);
        }
    }
}

