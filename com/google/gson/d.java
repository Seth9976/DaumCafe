package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.H;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.O;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.bind.e;
import com.google.gson.internal.bind.g;
import com.google.gson.internal.sql.b;
import com.google.gson.internal.u;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import u6.a;

public final class d {
    public static final ToNumberPolicy A;
    public static final ToNumberPolicy B;
    public final ThreadLocal a;
    public final ConcurrentHashMap b;
    public final u c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;
    public final List e;
    public final Excluder f;
    public final c g;
    public final Map h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final String q;
    public final int r;
    public final int s;
    public final LongSerializationPolicy t;
    public final List u;
    public final List v;
    public final com.google.gson.u w;
    public final com.google.gson.u x;
    public final List y;
    public static final FieldNamingPolicy z;

    static {
        d.z = FieldNamingPolicy.IDENTITY;
        d.A = ToNumberPolicy.DOUBLE;
        d.B = ToNumberPolicy.LAZILY_PARSED_NUMBER;
    }

    public d() {
        Map map0 = Collections.emptyMap();
        List list0 = Collections.emptyList();
        List list1 = Collections.emptyList();
        List list2 = Collections.emptyList();
        List list3 = Collections.emptyList();
        this(Excluder.DEFAULT, d.z, map0, false, false, false, true, false, false, false, true, LongSerializationPolicy.DEFAULT, null, 2, 2, list0, list1, list2, d.A, d.B, list3);
    }

    public d(Excluder excluder0, c c0, Map map0, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy0, String s, int v, int v1, List list0, List list1, List list2, com.google.gson.u u0, com.google.gson.u u1, List list3) {
        super();
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        this.f = excluder0;
        this.g = c0;
        this.h = map0;
        u u2 = new u(map0, z7, list3);
        this.c = u2;
        this.i = z;
        this.j = z1;
        this.k = z2;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        this.o = z6;
        this.p = z7;
        this.t = longSerializationPolicy0;
        this.q = s;
        this.r = v;
        this.s = v1;
        this.u = list0;
        this.v = list1;
        this.w = u0;
        this.x = u1;
        this.y = list3;
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(TypeAdapters.JSON_ELEMENT_FACTORY);
        arrayList0.add(ObjectTypeAdapter.getFactory(u0));
        arrayList0.add(excluder0);
        arrayList0.addAll(list2);
        arrayList0.add(TypeAdapters.STRING_FACTORY);
        arrayList0.add(TypeAdapters.INTEGER_FACTORY);
        arrayList0.add(TypeAdapters.BOOLEAN_FACTORY);
        arrayList0.add(TypeAdapters.BYTE_FACTORY);
        arrayList0.add(TypeAdapters.SHORT_FACTORY);
        TypeAdapter typeAdapter0 = longSerializationPolicy0 == LongSerializationPolicy.DEFAULT ? TypeAdapters.LONG : new Gson.3();
        arrayList0.add(TypeAdapters.newFactory(Long.TYPE, Long.class, typeAdapter0));
        Class class0 = Double.TYPE;
        TypeAdapter typeAdapter1 = z6 ? TypeAdapters.DOUBLE : new Gson.1();  // 初始化器: Lcom/google/gson/TypeAdapter;-><init>()V
        arrayList0.add(TypeAdapters.newFactory(class0, Double.class, typeAdapter1));
        Class class1 = Float.TYPE;
        TypeAdapter typeAdapter2 = z6 ? TypeAdapters.FLOAT : new Gson.2();  // 初始化器: Lcom/google/gson/TypeAdapter;-><init>()V
        arrayList0.add(TypeAdapters.newFactory(class1, Float.class, typeAdapter2));
        arrayList0.add(NumberTypeAdapter.getFactory(u1));
        arrayList0.add(TypeAdapters.ATOMIC_INTEGER_FACTORY);
        arrayList0.add(TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        TypeAdapter typeAdapter3 = new Gson.4(typeAdapter0).nullSafe();
        arrayList0.add(TypeAdapters.newFactory(AtomicLong.class, typeAdapter3));
        TypeAdapter typeAdapter4 = new Gson.5(typeAdapter0).nullSafe();
        arrayList0.add(TypeAdapters.newFactory(AtomicLongArray.class, typeAdapter4));
        arrayList0.add(TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        arrayList0.add(TypeAdapters.CHARACTER_FACTORY);
        arrayList0.add(TypeAdapters.STRING_BUILDER_FACTORY);
        arrayList0.add(TypeAdapters.STRING_BUFFER_FACTORY);
        arrayList0.add(TypeAdapters.newFactory(BigDecimal.class, TypeAdapters.BIG_DECIMAL));
        arrayList0.add(TypeAdapters.newFactory(BigInteger.class, TypeAdapters.BIG_INTEGER));
        arrayList0.add(TypeAdapters.newFactory(LazilyParsedNumber.class, TypeAdapters.LAZILY_PARSED_NUMBER));
        arrayList0.add(TypeAdapters.URL_FACTORY);
        arrayList0.add(TypeAdapters.URI_FACTORY);
        arrayList0.add(TypeAdapters.UUID_FACTORY);
        arrayList0.add(TypeAdapters.CURRENCY_FACTORY);
        arrayList0.add(TypeAdapters.LOCALE_FACTORY);
        arrayList0.add(TypeAdapters.INET_ADDRESS_FACTORY);
        arrayList0.add(TypeAdapters.BIT_SET_FACTORY);
        arrayList0.add(DateTypeAdapter.FACTORY);
        arrayList0.add(TypeAdapters.CALENDAR_FACTORY);
        if(b.SUPPORTS_SQL_TYPES) {
            arrayList0.add(b.TIME_FACTORY);
            arrayList0.add(b.DATE_FACTORY);
            arrayList0.add(b.TIMESTAMP_FACTORY);
        }
        arrayList0.add(ArrayTypeAdapter.FACTORY);
        arrayList0.add(TypeAdapters.CLASS_FACTORY);
        arrayList0.add(new CollectionTypeAdapterFactory(u2));
        arrayList0.add(new MapTypeAdapterFactory(u2, z1));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory0 = new JsonAdapterAnnotationTypeAdapterFactory(u2);
        this.d = jsonAdapterAnnotationTypeAdapterFactory0;
        arrayList0.add(jsonAdapterAnnotationTypeAdapterFactory0);
        arrayList0.add(TypeAdapters.ENUM_FACTORY);
        arrayList0.add(new ReflectiveTypeAdapterFactory(u2, c0, excluder0, jsonAdapterAnnotationTypeAdapterFactory0, list3));
        this.e = Collections.unmodifiableList(arrayList0);
    }

    public static void a(double f) {
        if(Double.isNaN(f) || Double.isInfinite(f)) {
            throw new IllegalArgumentException(f + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    @Deprecated
    public Excluder excluder() {
        return this.f;
    }

    public c fieldNamingStrategy() {
        return this.g;
    }

    public Object fromJson(i i0, Class class0) {
        return H.wrap(class0).cast(this.fromJson(i0, a.get(class0)));
    }

    public Object fromJson(i i0, Type type0) {
        return this.fromJson(i0, a.get(type0));
    }

    public Object fromJson(i i0, a a0) {
        return i0 == null ? null : this.fromJson(new e(i0), a0);
    }

    public Object fromJson(Reader reader0, Class class0) {
        return H.wrap(class0).cast(this.fromJson(reader0, a.get(class0)));
    }

    public Object fromJson(Reader reader0, Type type0) {
        return this.fromJson(reader0, a.get(type0));
    }

    public Object fromJson(Reader reader0, a a0) {
        v6.b b0 = this.newJsonReader(reader0);
        Object object0 = this.fromJson(b0, a0);
        if(object0 == null) {
            return object0;
        }
        else {
            try {
                if(b0.peek() != JsonToken.END_DOCUMENT) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
                return object0;
            }
            catch(MalformedJsonException malformedJsonException0) {
            }
            catch(IOException iOException0) {
                throw new JsonIOException(iOException0);
            }
        }
        throw new JsonSyntaxException(malformedJsonException0);
    }

    public Object fromJson(String s, Class class0) {
        return H.wrap(class0).cast(this.fromJson(s, a.get(class0)));
    }

    public Object fromJson(String s, Type type0) {
        return this.fromJson(s, a.get(type0));
    }

    public Object fromJson(String s, a a0) {
        return s == null ? null : this.fromJson(new StringReader(s), a0);
    }

    public Object fromJson(v6.b b0, Type type0) {
        return this.fromJson(b0, a.get(type0));
    }

    public Object fromJson(v6.b b0, a a0) {
        Object object0;
        boolean z = b0.isLenient();
        boolean z1 = true;
        b0.setLenient(true);
        try {
            b0.peek();
            z1 = false;
            object0 = this.getAdapter(a0).read(b0);
            goto label_21;
        }
        catch(EOFException eOFException0) {
        }
        catch(IllegalStateException illegalStateException0) {
            throw new JsonSyntaxException(illegalStateException0);
        }
        catch(IOException iOException0) {
            throw new JsonSyntaxException(iOException0);
        }
        catch(AssertionError assertionError0) {
            throw new AssertionError("AssertionError (GSON 2.10.1): " + assertionError0.getMessage(), assertionError0);
        }
        catch(Throwable throwable0) {
            b0.setLenient(z);
            throw throwable0;
        }
        if(z1) {
            b0.setLenient(z);
            return null;
        }
        try {
            throw new JsonSyntaxException(eOFException0);
        }
        catch(Throwable throwable0) {
            b0.setLenient(z);
            throw throwable0;
        }
    label_21:
        b0.setLenient(z);
        return object0;
    }

    public TypeAdapter getAdapter(Class class0) {
        return this.getAdapter(a.get(class0));
    }

    public TypeAdapter getAdapter(a a0) {
        TypeAdapter typeAdapter2;
        boolean z;
        Objects.requireNonNull(a0, "type must not be null");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        TypeAdapter typeAdapter0 = (TypeAdapter)concurrentHashMap0.get(a0);
        if(typeAdapter0 != null) {
            return typeAdapter0;
        }
        ThreadLocal threadLocal0 = this.a;
        Map map0 = (Map)threadLocal0.get();
        if(map0 == null) {
            map0 = new HashMap();
            threadLocal0.set(map0);
            z = true;
        }
        else {
            TypeAdapter typeAdapter1 = (TypeAdapter)map0.get(a0);
            if(typeAdapter1 != null) {
                return typeAdapter1;
            }
            z = false;
        }
        try {
            Gson.FutureTypeAdapter gson$FutureTypeAdapter0 = new Gson.FutureTypeAdapter();
            map0.put(a0, gson$FutureTypeAdapter0);
            typeAdapter2 = null;
            Iterator iterator0 = this.e.iterator();
            while(true) {
            label_20:
                if(!iterator0.hasNext()) {
                    goto label_32;
                }
                Object object0 = iterator0.next();
                typeAdapter2 = ((v)object0).create(this, a0);
                if(typeAdapter2 != null) {
                    gson$FutureTypeAdapter0.setDelegate(typeAdapter2);
                    map0.put(a0, typeAdapter2);
                    goto label_32;
                }
            }
        }
        catch(Throwable throwable0) {
            if(z) {
                threadLocal0.remove();
            }
            throw throwable0;
        }
        goto label_20;
    label_32:
        if(z) {
            threadLocal0.remove();
        }
        if(typeAdapter2 == null) {
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + a0);
        }
        if(z) {
            concurrentHashMap0.putAll(map0);
        }
        return typeAdapter2;
    }

    public TypeAdapter getDelegateAdapter(v v0, a a0) {
        List list0 = this.e;
        if(!list0.contains(v0)) {
            v0 = this.d;
        }
        boolean z = false;
        for(Object object0: list0) {
            v v1 = (v)object0;
            if(z) {
                TypeAdapter typeAdapter0 = v1.create(this, a0);
                if(typeAdapter0 != null) {
                    return typeAdapter0;
                }
                if(false) {
                    break;
                }
            }
            else {
                if(v1 != v0) {
                    continue;
                }
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + a0);
    }

    public boolean htmlSafe() {
        return this.l;
    }

    public com.google.gson.e newBuilder() {
        return new com.google.gson.e(this);
    }

    public v6.b newJsonReader(Reader reader0) {
        v6.b b0 = new v6.b(reader0);
        b0.setLenient(this.n);
        return b0;
    }

    public v6.c newJsonWriter(Writer writer0) {
        if(this.k) {
            writer0.write(")]}\'\n");
        }
        v6.c c0 = new v6.c(writer0);
        if(this.m) {
            c0.setIndent("  ");
        }
        c0.setHtmlSafe(this.l);
        c0.setLenient(this.n);
        c0.setSerializeNulls(this.i);
        return c0;
    }

    public boolean serializeNulls() {
        return this.i;
    }

    public String toJson(i i0) {
        StringWriter stringWriter0 = new StringWriter();
        this.toJson(i0, stringWriter0);
        return stringWriter0.toString();
    }

    public String toJson(Object object0) {
        return object0 == null ? this.toJson(j.INSTANCE) : this.toJson(object0, object0.getClass());
    }

    public String toJson(Object object0, Type type0) {
        StringWriter stringWriter0 = new StringWriter();
        this.toJson(object0, type0, stringWriter0);
        return stringWriter0.toString();
    }

    public void toJson(i i0, Appendable appendable0) {
        try {
            this.toJson(i0, this.newJsonWriter(O.writerForAppendable(appendable0)));
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
    }

    public void toJson(i i0, v6.c c0) {
        boolean z = c0.isLenient();
        c0.setLenient(true);
        boolean z1 = c0.isHtmlSafe();
        c0.setHtmlSafe(this.l);
        boolean z2 = c0.getSerializeNulls();
        c0.setSerializeNulls(this.i);
        try {
            try {
                O.write(i0, c0);
            }
            catch(IOException iOException0) {
                throw new JsonIOException(iOException0);
            }
            catch(AssertionError assertionError0) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + assertionError0.getMessage(), assertionError0);
            }
        }
        catch(Throwable throwable0) {
            c0.setLenient(z);
            c0.setHtmlSafe(z1);
            c0.setSerializeNulls(z2);
            throw throwable0;
        }
        c0.setLenient(z);
        c0.setHtmlSafe(z1);
        c0.setSerializeNulls(z2);
    }

    public void toJson(Object object0, Appendable appendable0) {
        if(object0 != null) {
            this.toJson(object0, object0.getClass(), appendable0);
            return;
        }
        this.toJson(j.INSTANCE, appendable0);
    }

    public void toJson(Object object0, Type type0, Appendable appendable0) {
        try {
            this.toJson(object0, type0, this.newJsonWriter(O.writerForAppendable(appendable0)));
        }
        catch(IOException iOException0) {
            throw new JsonIOException(iOException0);
        }
    }

    public void toJson(Object object0, Type type0, v6.c c0) {
        TypeAdapter typeAdapter0 = this.getAdapter(a.get(type0));
        boolean z = c0.isLenient();
        c0.setLenient(true);
        boolean z1 = c0.isHtmlSafe();
        c0.setHtmlSafe(this.l);
        boolean z2 = c0.getSerializeNulls();
        c0.setSerializeNulls(this.i);
        try {
            try {
                typeAdapter0.write(c0, object0);
            }
            catch(IOException iOException0) {
                throw new JsonIOException(iOException0);
            }
            catch(AssertionError assertionError0) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + assertionError0.getMessage(), assertionError0);
            }
        }
        catch(Throwable throwable0) {
            c0.setLenient(z);
            c0.setHtmlSafe(z1);
            c0.setSerializeNulls(z2);
            throw throwable0;
        }
        c0.setLenient(z);
        c0.setHtmlSafe(z1);
        c0.setSerializeNulls(z2);
    }

    public i toJsonTree(Object object0) {
        return object0 == null ? j.INSTANCE : this.toJsonTree(object0, object0.getClass());
    }

    public i toJsonTree(Object object0, Type type0) {
        g g0 = new g();
        this.toJson(object0, type0, g0);
        return g0.get();
    }

    @Override
    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}

