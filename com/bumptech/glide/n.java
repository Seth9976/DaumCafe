package com.bumptech.glide;

import D2.a;
import D2.s;
import D2.t;
import I2.Y;
import I2.b0;
import S2.b;
import S2.c;
import S2.d;
import S2.e;
import S2.g;
import S2.i;
import X2.h;
import com.bumptech.glide.load.data.f;
import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.engine.U;
import com.bumptech.glide.load.engine.X;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class n {
    public static final String BUCKET_ANIMATION = "Animation";
    public static final String BUCKET_BITMAP = "Bitmap";
    public static final String BUCKET_BITMAP_DRAWABLE = "BitmapDrawable";
    @Deprecated
    public static final String BUCKET_GIF = "Animation";
    public final b0 a;
    public final b b;
    public final g c;
    public final i d;
    public final j e;
    public final P2.g f;
    public final c g;
    public final e h;
    public final d i;
    public final androidx.core.util.i j;

    public n() {
        super();
        this.h = new e();
        this.i = new d();
        androidx.core.util.i i0 = h.threadSafeList();
        this.j = i0;
        this.a = new b0(i0);
        this.b = new b();
        this.c = new g();
        this.d = new i();
        this.e = new j();
        this.f = new P2.g();
        this.g = new c();
        this.setResourceDecoderBucketPriorityList(Arrays.asList(new String[]{"Animation", "Bitmap", "BitmapDrawable"}));
    }

    public n append(Class class0, a a0) {
        this.b.append(class0, a0);
        return this;
    }

    public n append(Class class0, t t0) {
        this.d.append(class0, t0);
        return this;
    }

    public n append(Class class0, Class class1, s s0) {
        this.append("legacy_append", class0, class1, s0);
        return this;
    }

    public n append(Class class0, Class class1, Y y0) {
        this.a.append(class0, class1, y0);
        return this;
    }

    public n append(String s, Class class0, Class class1, s s1) {
        this.c.append(s, s1, class0, class1);
        return this;
    }

    public List getImageHeaderParsers() {
        List list0 = this.g.getParsers();
        if(list0.isEmpty()) {
            throw new Registry.NoImageHeaderParserException();
        }
        return list0;
    }

    public U getLoadPath(Class class0, Class class1, Class class2) {
        d d0 = this.i;
        U u0 = d0.get(class0, class1, class2);
        if(d0.isEmptyLoadPath(u0)) {
            return null;
        }
        if(u0 == null) {
            ArrayList arrayList0 = new ArrayList();
            g g0 = this.c;
            for(Object object0: g0.getResourceClasses(class0, class1)) {
                Class class3 = (Class)object0;
                P2.g g1 = this.f;
                for(Object object1: g1.getTranscodeClasses(class3, class2)) {
                    arrayList0.add(new com.bumptech.glide.load.engine.t(class0, class3, ((Class)object1), g0.getDecoders(class0, class3), g1.get(class3, ((Class)object1)), this.j));
                }
            }
            u0 = arrayList0.isEmpty() ? null : new U(class0, class1, class2, arrayList0, this.j);
            d0.put(class0, class1, class2, u0);
        }
        return u0;
    }

    public List getModelLoaders(Object object0) {
        return this.a.getModelLoaders(object0);
    }

    public List getRegisteredResourceClasses(Class class0, Class class1, Class class2) {
        e e0 = this.h;
        List list0 = e0.get(class0, class1, class2);
        if(list0 == null) {
            list0 = new ArrayList();
            for(Object object0: this.a.getDataClasses(class0)) {
                for(Object object1: this.c.getResourceClasses(((Class)object0), class1)) {
                    Class class3 = (Class)object1;
                    if(!this.f.getTranscodeClasses(class3, class2).isEmpty() && !((ArrayList)list0).contains(class3)) {
                        ((ArrayList)list0).add(class3);
                    }
                }
            }
            e0.put(class0, class1, class2, Collections.unmodifiableList(list0));
        }
        return list0;
    }

    public t getResultEncoder(X x0) {
        Class class0 = x0.getResourceClass();
        t t0 = this.d.get(class0);
        if(t0 == null) {
            throw new Registry.NoResultEncoderAvailableException(x0.getResourceClass());
        }
        return t0;
    }

    public com.bumptech.glide.load.data.g getRewinder(Object object0) {
        return this.e.build(object0);
    }

    public a getSourceEncoder(Object object0) {
        Class class0 = object0.getClass();
        a a0 = this.b.getEncoder(class0);
        if(a0 == null) {
            throw new Registry.NoSourceEncoderAvailableException(object0.getClass());
        }
        return a0;
    }

    public boolean isResourceEncoderAvailable(X x0) {
        Class class0 = x0.getResourceClass();
        return this.d.get(class0) != null;
    }

    public n prepend(Class class0, a a0) {
        this.b.prepend(class0, a0);
        return this;
    }

    public n prepend(Class class0, t t0) {
        this.d.prepend(class0, t0);
        return this;
    }

    public n prepend(Class class0, Class class1, s s0) {
        this.prepend("legacy_prepend_all", class0, class1, s0);
        return this;
    }

    public n prepend(Class class0, Class class1, Y y0) {
        this.a.prepend(class0, class1, y0);
        return this;
    }

    public n prepend(String s, Class class0, Class class1, s s1) {
        this.c.prepend(s, s1, class0, class1);
        return this;
    }

    public n register(D2.c c0) {
        this.g.add(c0);
        return this;
    }

    public n register(f f0) {
        this.e.register(f0);
        return this;
    }

    @Deprecated
    public n register(Class class0, a a0) {
        return this.append(class0, a0);
    }

    @Deprecated
    public n register(Class class0, t t0) {
        return this.append(class0, t0);
    }

    public n register(Class class0, Class class1, P2.e e0) {
        this.f.register(class0, class1, e0);
        return this;
    }

    public n replace(Class class0, Class class1, Y y0) {
        this.a.replace(class0, class1, y0);
        return this;
    }

    public final n setResourceDecoderBucketPriorityList(List list0) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        arrayList0.add("legacy_prepend_all");
        for(Object object0: list0) {
            arrayList0.add(((String)object0));
        }
        arrayList0.add("legacy_append");
        this.c.setBucketPriorityList(arrayList0);
        return this;
    }
}

