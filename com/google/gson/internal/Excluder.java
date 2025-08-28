package com.google.gson.internal;

import com.google.gson.TypeAdapter;
import com.google.gson.a;
import com.google.gson.v;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r6.d;
import r6.e;
import v6.b;
import v6.c;

public final class Excluder implements v, Cloneable {
    public static final Excluder DEFAULT;
    public double b;
    public int c;
    public boolean d;
    public boolean e;
    public List f;
    public List g;

    static {
        Excluder.DEFAULT = new Excluder();
    }

    public Excluder() {
        super();
        this.b = -1.0;
        this.c = 0x88;
        this.d = true;
        this.f = Collections.emptyList();
        this.g = Collections.emptyList();
    }

    public final Excluder a() {
        try {
            return (Excluder)super.clone();
        }
        catch(CloneNotSupportedException cloneNotSupportedException0) {
            throw new AssertionError(cloneNotSupportedException0);
        }
    }

    public final boolean b(Class class0) {
        if(Double.compare(this.b, -1.0) != 0) {
            d d0 = (d)class0.getAnnotation(d.class);
            e e0 = (e)class0.getAnnotation(e.class);
            if(d0 != null) {
                double f = d0.value();
                if(this.b >= f) {
                    goto label_6;
                }
                return true;
            }
        label_6:
            if(e0 != null) {
                double f1 = e0.value();
                if(this.b >= f1) {
                    return true;
                }
            }
        }
        return this.d || !class0.isMemberClass() || (class0.getModifiers() & 8) != 0 ? Excluder.d(class0) : true;
    }

    public final boolean c(Class class0, boolean z) {
        for(Object object0: (z ? this.f : this.g)) {
            if(((a)object0).shouldSkipClass(class0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override
    public final Object clone() {
        return this.a();
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(com.google.gson.d d0, u6.a a0) {
        Class class0 = a0.getRawType();
        boolean z = this.b(class0);
        boolean z1 = z || this.c(class0, true);
        boolean z2 = z || this.c(class0, false);
        return !z1 && !z2 ? null : new TypeAdapter(z2, z1, d0, a0) {
            public TypeAdapter a;
            public final boolean b;
            public final boolean c;
            public final com.google.gson.d d;
            public final u6.a e;
            public final Excluder f;

            {
                this.f = excluder0;
                this.b = z;
                this.c = z1;
                this.d = d0;
                this.e = a0;
                super();
            }

            @Override  // com.google.gson.TypeAdapter
            public Object read(b b0) {
                if(this.b) {
                    b0.skipValue();
                    return null;
                }
                TypeAdapter typeAdapter0 = this.a;
                if(typeAdapter0 == null) {
                    typeAdapter0 = this.d.getDelegateAdapter(this.f, this.e);
                    this.a = typeAdapter0;
                }
                return typeAdapter0.read(b0);
            }

            @Override  // com.google.gson.TypeAdapter
            public void write(c c0, Object object0) {
                if(this.c) {
                    c0.nullValue();
                    return;
                }
                TypeAdapter typeAdapter0 = this.a;
                if(typeAdapter0 == null) {
                    typeAdapter0 = this.d.getDelegateAdapter(this.f, this.e);
                    this.a = typeAdapter0;
                }
                typeAdapter0.write(c0, object0);
            }
        };
    }

    // 去混淆评级： 低(30)
    public static boolean d(Class class0) {
        return !Enum.class.isAssignableFrom(class0) && (class0.getModifiers() & 8) == 0 && (class0.isAnonymousClass() || class0.isLocalClass());
    }

    public Excluder disableInnerClassSerialization() {
        Excluder excluder0 = this.a();
        excluder0.d = false;
        return excluder0;
    }

    // 去混淆评级： 低(20)
    public boolean excludeClass(Class class0, boolean z) {
        return this.b(class0) || this.c(class0, z);
    }

    public boolean excludeField(Field field0, boolean z) {
        if((this.c & field0.getModifiers()) != 0) {
            return true;
        }
        if(this.b != -1.0) {
            d d0 = (d)field0.getAnnotation(d.class);
            e e0 = (e)field0.getAnnotation(e.class);
            if(d0 != null) {
                double f = d0.value();
                if(this.b >= f) {
                    goto label_8;
                }
                return true;
            }
        label_8:
            if(e0 != null) {
                double f1 = e0.value();
                if(this.b >= f1) {
                    return true;
                }
            }
        }
        if(field0.isSynthetic()) {
            return true;
        }
        if(this.e) {
            r6.a a0 = (r6.a)field0.getAnnotation(r6.a.class);
            if(a0 == null) {
                return true;
            }
            if(z) {
                if(!a0.serialize()) {
                    return true;
                }
            }
            else if(!a0.deserialize()) {
                return true;
            }
        }
        if(!this.d) {
            Class class0 = field0.getType();
            if(class0.isMemberClass() && (class0.getModifiers() & 8) == 0) {
                return true;
            }
        }
        if(Excluder.d(field0.getType())) {
            return true;
        }
        List list0 = z ? this.f : this.g;
        if(!list0.isEmpty()) {
            com.google.gson.b b0 = new com.google.gson.b(field0);
            for(Object object0: list0) {
                if(((a)object0).shouldSkipField(b0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public Excluder excludeFieldsWithoutExposeAnnotation() {
        Excluder excluder0 = this.a();
        excluder0.e = true;
        return excluder0;
    }

    public Excluder withExclusionStrategy(a a0, boolean z, boolean z1) {
        Excluder excluder0 = this.a();
        if(z) {
            ArrayList arrayList0 = new ArrayList(this.f);
            excluder0.f = arrayList0;
            arrayList0.add(a0);
        }
        if(z1) {
            ArrayList arrayList1 = new ArrayList(this.g);
            excluder0.g = arrayList1;
            arrayList1.add(a0);
        }
        return excluder0;
    }

    public Excluder withModifiers(int[] arr_v) {
        Excluder excluder0 = this.a();
        excluder0.c = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            excluder0.c |= arr_v[v];
        }
        return excluder0;
    }

    public Excluder withVersion(double f) {
        Excluder excluder0 = this.a();
        excluder0.b = f;
        return excluder0;
    }
}

