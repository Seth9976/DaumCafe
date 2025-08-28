package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import androidx.compose.animation.j0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class u implements p {
    public final t a;
    public final h b;
    public final HashMap c;
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;

    static {
        Bitmap.Config[] arr_bitmap$Config = (Bitmap.Config[])Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        arr_bitmap$Config[arr_bitmap$Config.length - 1] = Bitmap.Config.RGBA_F16;
        u.d = arr_bitmap$Config;
        u.e = arr_bitmap$Config;
        u.f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        u.g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        u.h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public u() {
        super();
        this.a = new t();  // 初始化器: Lcom/bumptech/glide/load/engine/bitmap_recycle/c;-><init>()V
        this.b = new h();
        this.c = new HashMap();
    }

    public final void a(Integer integer0, Bitmap bitmap0) {
        NavigableMap navigableMap0 = this.c(bitmap0.getConfig());
        Integer integer1 = (Integer)navigableMap0.get(integer0);
        if(integer1 == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + integer0 + ", removed: " + this.logBitmap(bitmap0) + ", this: " + this);
        }
        if(((int)integer1) == 1) {
            navigableMap0.remove(integer0);
            return;
        }
        navigableMap0.put(integer0, ((int)(((int)integer1) - 1)));
    }

    public static String b(int v, Bitmap.Config bitmap$Config0) [...] // Inlined contents

    public final NavigableMap c(Bitmap.Config bitmap$Config0) {
        HashMap hashMap0 = this.c;
        NavigableMap navigableMap0 = (NavigableMap)hashMap0.get(bitmap$Config0);
        if(navigableMap0 == null) {
            navigableMap0 = new TreeMap();
            hashMap0.put(bitmap$Config0, navigableMap0);
        }
        return navigableMap0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public Bitmap get(int v, int v1, Bitmap.Config bitmap$Config0) {
        Bitmap.Config[] arr_bitmap$Config;
        int v2 = W2.t.getBitmapByteSize(v, v1, bitmap$Config0);
        t t0 = this.a;
        s s0 = t0.get(v2, bitmap$Config0);
        if(Bitmap.Config.RGBA_F16.equals(bitmap$Config0)) {
            arr_bitmap$Config = u.e;
        }
        else {
            switch(r.a[bitmap$Config0.ordinal()]) {
                case 1: {
                    arr_bitmap$Config = u.d;
                    break;
                }
                case 2: {
                    arr_bitmap$Config = u.f;
                    break;
                }
                case 3: {
                    arr_bitmap$Config = u.g;
                    break;
                }
                case 4: {
                    arr_bitmap$Config = u.h;
                    break;
                }
                default: {
                    arr_bitmap$Config = new Bitmap.Config[]{bitmap$Config0};
                }
            }
        }
        for(int v3 = 0; v3 < arr_bitmap$Config.length; ++v3) {
            Bitmap.Config bitmap$Config1 = arr_bitmap$Config[v3];
            Integer integer0 = (Integer)this.c(bitmap$Config1).ceilingKey(v2);
            if(integer0 != null && ((int)integer0) <= v2 * 8) {
                if(((int)integer0) == v2) {
                    if(bitmap$Config1 != null) {
                        if(!bitmap$Config1.equals(bitmap$Config0)) {
                            t0.offer(s0);
                            s0 = t0.get(((int)integer0), bitmap$Config1);
                            break;
                        }
                        break;
                    }
                    else if(bitmap$Config0 == null) {
                        break;
                    }
                }
                t0.offer(s0);
                s0 = t0.get(((int)integer0), bitmap$Config1);
                break;
            }
        }
        Bitmap bitmap0 = (Bitmap)this.b.get(s0);
        if(bitmap0 != null) {
            this.a(s0.b, bitmap0);
            bitmap0.reconfigure(v, v1, bitmap$Config0);
        }
        return bitmap0;
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public int getSize(Bitmap bitmap0) {
        return W2.t.getBitmapByteSize(bitmap0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public String logBitmap(int v, int v1, Bitmap.Config bitmap$Config0) {
        return u.b(W2.t.getBitmapByteSize(v, v1, bitmap$Config0), bitmap$Config0);
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public String logBitmap(Bitmap bitmap0) {
        return u.b(W2.t.getBitmapByteSize(bitmap0), bitmap0.getConfig());
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public void put(Bitmap bitmap0) {
        int v = W2.t.getBitmapByteSize(bitmap0);
        Bitmap.Config bitmap$Config0 = bitmap0.getConfig();
        s s0 = this.a.get(v, bitmap$Config0);
        this.b.put(s0, bitmap0);
        NavigableMap navigableMap0 = this.c(bitmap0.getConfig());
        Integer integer0 = (Integer)navigableMap0.get(s0.b);
        navigableMap0.put(s0.b, ((int)(integer0 == null ? 1 : ((int)integer0) + 1)));
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.p
    public Bitmap removeLast() {
        Bitmap bitmap0 = (Bitmap)this.b.removeLast();
        if(bitmap0 != null) {
            this.a(W2.t.getBitmapByteSize(bitmap0), bitmap0);
        }
        return bitmap0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = j0.s("SizeConfigStrategy{groupedMap=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", sortedSizes=(");
        HashMap hashMap0 = this.c;
        for(Object object0: hashMap0.entrySet()) {
            stringBuilder0.append(((Map.Entry)object0).getKey());
            stringBuilder0.append('[');
            stringBuilder0.append(((Map.Entry)object0).getValue());
            stringBuilder0.append("], ");
        }
        if(!hashMap0.isEmpty()) {
            stringBuilder0.replace(stringBuilder0.length() - 2, stringBuilder0.length(), "");
        }
        stringBuilder0.append(")}");
        return stringBuilder0.toString();
    }
}

