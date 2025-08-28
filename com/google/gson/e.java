package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.b;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;

public final class e {
    public Excluder a;
    public LongSerializationPolicy b;
    public c c;
    public final HashMap d;
    public final ArrayList e;
    public final ArrayList f;
    public boolean g;
    public String h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public u r;
    public u s;
    public final LinkedList t;

    public e() {
        super();
        this.a = Excluder.DEFAULT;
        this.b = LongSerializationPolicy.DEFAULT;
        this.c = FieldNamingPolicy.IDENTITY;
        this.d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = false;
        this.h = null;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = true;
        this.r = d.A;
        this.s = d.B;
        this.t = new LinkedList();
    }

    public e(d d0) {
        super();
        this.a = Excluder.DEFAULT;
        this.b = LongSerializationPolicy.DEFAULT;
        this.c = FieldNamingPolicy.IDENTITY;
        HashMap hashMap0 = new HashMap();
        this.d = hashMap0;
        ArrayList arrayList0 = new ArrayList();
        this.e = arrayList0;
        ArrayList arrayList1 = new ArrayList();
        this.f = arrayList1;
        this.g = false;
        this.h = null;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = true;
        this.r = d.A;
        this.s = d.B;
        LinkedList linkedList0 = new LinkedList();
        this.t = linkedList0;
        this.a = d0.f;
        this.c = d0.g;
        hashMap0.putAll(d0.h);
        this.g = d0.i;
        this.k = d0.j;
        this.o = d0.k;
        this.m = d0.l;
        this.n = d0.m;
        this.p = d0.n;
        this.l = d0.o;
        this.b = d0.t;
        this.h = d0.q;
        this.i = d0.r;
        this.j = d0.s;
        arrayList0.addAll(d0.u);
        arrayList1.addAll(d0.v);
        this.q = d0.p;
        this.r = d0.w;
        this.s = d0.x;
        linkedList0.addAll(d0.y);
    }

    public e addDeserializationExclusionStrategy(a a0) {
        Objects.requireNonNull(a0);
        this.a = this.a.withExclusionStrategy(a0, false, true);
        return this;
    }

    public e addReflectionAccessFilter(t t0) {
        Objects.requireNonNull(t0);
        this.t.addFirst(t0);
        return this;
    }

    public e addSerializationExclusionStrategy(a a0) {
        Objects.requireNonNull(a0);
        this.a = this.a.withExclusionStrategy(a0, true, false);
        return this;
    }

    public d create() {
        v v4;
        v v3;
        ArrayList arrayList0 = this.e;
        ArrayList arrayList1 = this.f;
        ArrayList arrayList2 = new ArrayList(arrayList1.size() + arrayList0.size() + 3);
        arrayList2.addAll(arrayList0);
        Collections.reverse(arrayList2);
        ArrayList arrayList3 = new ArrayList(arrayList1);
        Collections.reverse(arrayList3);
        arrayList2.addAll(arrayList3);
        String s = this.h;
        int v = this.i;
        int v1 = this.j;
        boolean z = b.SUPPORTS_SQL_TYPES;
        v v2 = null;
        if(s != null && !s.trim().isEmpty()) {
            v3 = com.google.gson.internal.bind.b.DATE.createAdapterFactory(s);
            if(z) {
                v2 = b.TIMESTAMP_DATE_TYPE.createAdapterFactory(s);
                v4 = b.DATE_DATE_TYPE.createAdapterFactory(s);
            }
            else {
                v4 = null;
            }
            goto label_30;
        }
        else if(v != 2 && v1 != 2) {
            v v5 = com.google.gson.internal.bind.b.DATE.createAdapterFactory(v, v1);
            if(z) {
                v2 = b.TIMESTAMP_DATE_TYPE.createAdapterFactory(v, v1);
                v3 = v5;
                v4 = b.DATE_DATE_TYPE.createAdapterFactory(v, v1);
            }
            else {
                v3 = v5;
                v4 = null;
            }
        label_30:
            arrayList2.add(v3);
            if(z) {
                arrayList2.add(v2);
                arrayList2.add(v4);
            }
        }
        return new d(this.a, this.c, new HashMap(this.d), this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.q, this.b, this.h, this.i, this.j, new ArrayList(arrayList0), new ArrayList(arrayList1), arrayList2, this.r, this.s, new ArrayList(this.t));
    }

    public e disableHtmlEscaping() {
        this.m = false;
        return this;
    }

    public e disableInnerClassSerialization() {
        this.a = this.a.disableInnerClassSerialization();
        return this;
    }

    public e disableJdkUnsafe() {
        this.q = false;
        return this;
    }

    public e enableComplexMapKeySerialization() {
        this.k = true;
        return this;
    }

    public e excludeFieldsWithModifiers(int[] arr_v) {
        Objects.requireNonNull(arr_v);
        this.a = this.a.withModifiers(arr_v);
        return this;
    }

    public e excludeFieldsWithoutExposeAnnotation() {
        this.a = this.a.excludeFieldsWithoutExposeAnnotation();
        return this;
    }

    public e generateNonExecutableJson() {
        this.o = true;
        return this;
    }

    public e registerTypeAdapter(Type type0, Object object0) {
        Objects.requireNonNull(type0);
        com.google.gson.internal.a.checkArgument(object0 instanceof h || object0 instanceof TypeAdapter);
        ArrayList arrayList0 = this.e;
        if(object0 instanceof h) {
            arrayList0.add(TreeTypeAdapter.newFactoryWithMatchRawType(u6.a.get(type0), object0));
        }
        if(object0 instanceof TypeAdapter) {
            arrayList0.add(TypeAdapters.newFactory(u6.a.get(type0), ((TypeAdapter)object0)));
        }
        return this;
    }

    public e registerTypeAdapterFactory(v v0) {
        Objects.requireNonNull(v0);
        this.e.add(v0);
        return this;
    }

    public e registerTypeHierarchyAdapter(Class class0, Object object0) {
        Objects.requireNonNull(class0);
        com.google.gson.internal.a.checkArgument(object0 instanceof h || object0 instanceof TypeAdapter);
        if(object0 instanceof h) {
            v v0 = TreeTypeAdapter.newTypeHierarchyFactory(class0, object0);
            this.f.add(v0);
        }
        if(object0 instanceof TypeAdapter) {
            v v1 = TypeAdapters.newTypeHierarchyFactory(class0, ((TypeAdapter)object0));
            this.e.add(v1);
        }
        return this;
    }

    public e serializeNulls() {
        this.g = true;
        return this;
    }

    public e serializeSpecialFloatingPointValues() {
        this.l = true;
        return this;
    }

    public e setDateFormat(int v) {
        this.i = v;
        this.h = null;
        return this;
    }

    public e setDateFormat(int v, int v1) {
        this.i = v;
        this.j = v1;
        this.h = null;
        return this;
    }

    public e setDateFormat(String s) {
        this.h = s;
        return this;
    }

    public e setExclusionStrategies(a[] arr_a) {
        Objects.requireNonNull(arr_a);
        for(int v = 0; v < arr_a.length; ++v) {
            this.a = this.a.withExclusionStrategy(arr_a[v], true, true);
        }
        return this;
    }

    public e setFieldNamingPolicy(FieldNamingPolicy fieldNamingPolicy0) {
        return this.setFieldNamingStrategy(fieldNamingPolicy0);
    }

    public e setFieldNamingStrategy(c c0) {
        Objects.requireNonNull(c0);
        this.c = c0;
        return this;
    }

    public e setLenient() {
        this.p = true;
        return this;
    }

    public e setLongSerializationPolicy(LongSerializationPolicy longSerializationPolicy0) {
        Objects.requireNonNull(longSerializationPolicy0);
        this.b = longSerializationPolicy0;
        return this;
    }

    public e setNumberToNumberStrategy(u u0) {
        Objects.requireNonNull(u0);
        this.s = u0;
        return this;
    }

    public e setObjectToNumberStrategy(u u0) {
        Objects.requireNonNull(u0);
        this.r = u0;
        return this;
    }

    public e setPrettyPrinting() {
        this.n = true;
        return this;
    }

    public e setVersion(double f) {
        if(Double.isNaN(f) || f < 0.0) {
            throw new IllegalArgumentException("Invalid version: " + f);
        }
        this.a = this.a.withVersion(f);
        return this;
    }
}

