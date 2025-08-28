package com.google.gson.internal.bind;

import B.e;
import androidx.compose.ui.contentcapture.a;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ReflectionAccessFilter.FilterResult;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.F;
import com.google.gson.internal.H;
import com.google.gson.internal.L;
import com.google.gson.internal.u;
import com.google.gson.stream.JsonToken;
import com.google.gson.v;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import t6.d;
import v6.b;
import v6.c;

public final class ReflectiveTypeAdapterFactory implements v {
    public static abstract class Adapter extends TypeAdapter {
        public final LinkedHashMap a;

        public Adapter(LinkedHashMap linkedHashMap0) {
            super();
            this.a = linkedHashMap0;
        }

        public abstract Object a();

        public abstract Object b(Object arg1);

        public abstract void c(Object arg1, b arg2, j arg3);

        @Override  // com.google.gson.TypeAdapter
        public Object read(b b0) {
            if(b0.peek() == JsonToken.NULL) {
                b0.nextNull();
                return null;
            }
            Object object0 = this.a();
            try {
                b0.beginObject();
                while(true) {
                    if(!b0.hasNext()) {
                        goto label_18;
                    }
                    String s = b0.nextName();
                    j j0 = (j)this.a.get(s);
                    if(j0 != null && j0.e) {
                        this.c(object0, b0, j0);
                    }
                    else {
                        b0.skipValue();
                    }
                }
            }
            catch(IllegalStateException illegalStateException0) {
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw d.createExceptionForUnexpectedIllegalAccess(illegalAccessException0);
            }
            throw new JsonSyntaxException(illegalStateException0);
        label_18:
            b0.endObject();
            return this.b(object0);
        }

        @Override  // com.google.gson.TypeAdapter
        public void write(c c0, Object object0) {
            if(object0 == null) {
                c0.nullValue();
                return;
            }
            c0.beginObject();
            try {
                for(Object object1: this.a.values()) {
                    ((j)object1).a(c0, object0);
                }
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw d.createExceptionForUnexpectedIllegalAccess(illegalAccessException0);
            }
            c0.endObject();
        }
    }

    static final class FieldReflectionAdapter extends Adapter {
        public final F b;

        public FieldReflectionAdapter(F f0, LinkedHashMap linkedHashMap0) {
            super(linkedHashMap0);
            this.b = f0;
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final Object a() {
            return this.b.construct();
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final Object b(Object object0) {
            return object0;
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final void c(Object object0, b b0, j j0) {
            Object object1 = j0.i.read(b0);
            if(object1 != null || !j0.l) {
                Field field0 = j0.b;
                if(j0.f) {
                    ReflectiveTypeAdapterFactory.a(field0, object0);
                    field0.set(object0, object1);
                    return;
                }
                if(j0.m) {
                    throw new JsonIOException(a.D("Cannot set value of \'static final\' ", d.getAccessibleObjectDescription(field0, false)));
                }
                field0.set(object0, object1);
            }
        }
    }

    static final class RecordAdapter extends Adapter {
        public final Constructor b;
        public final Object[] c;
        public final HashMap d;
        public static final HashMap e;

        static {
            HashMap hashMap0 = new HashMap();
            hashMap0.put(Byte.TYPE, ((byte)0));
            hashMap0.put(Short.TYPE, ((short)0));
            hashMap0.put(Integer.TYPE, 0);
            hashMap0.put(Long.TYPE, 0L);
            hashMap0.put(Float.TYPE, 0.0f);
            hashMap0.put(Double.TYPE, 0.0);
            hashMap0.put(Character.TYPE, Character.valueOf('\u0000'));
            hashMap0.put(Boolean.TYPE, Boolean.FALSE);
            RecordAdapter.e = hashMap0;
        }

        public RecordAdapter(Class class0, LinkedHashMap linkedHashMap0, boolean z) {
            super(linkedHashMap0);
            this.d = new HashMap();
            Constructor constructor0 = d.getCanonicalRecordConstructor(class0);
            this.b = constructor0;
            if(z) {
                ReflectiveTypeAdapterFactory.a(constructor0, null);
            }
            else {
                d.makeAccessible(constructor0);
            }
            String[] arr_s = d.getRecordComponentNames(class0);
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                this.d.put(arr_s[v1], v1);
            }
            Class[] arr_class = this.b.getParameterTypes();
            this.c = new Object[arr_class.length];
            for(int v = 0; v < arr_class.length; ++v) {
                this.c[v] = RecordAdapter.e.get(arr_class[v]);
            }
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final Object a() {
            return (Object[])this.c.clone();
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final Object b(Object object0) {
            Object[] arr_object = (Object[])object0;
            Constructor constructor0 = this.b;
            try {
                return constructor0.newInstance(arr_object);
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw d.createExceptionForUnexpectedIllegalAccess(illegalAccessException0);
            }
            catch(InstantiationException | IllegalArgumentException instantiationException0) {
                throw new RuntimeException("Failed to invoke constructor \'" + d.constructorToString(constructor0) + "\' with args " + Arrays.toString(arr_object), instantiationException0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                throw new RuntimeException("Failed to invoke constructor \'" + d.constructorToString(constructor0) + "\' with args " + Arrays.toString(arr_object), invocationTargetException0.getCause());
            }
        }

        @Override  // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$Adapter
        public final void c(Object object0, b b0, j j0) {
            String s = j0.c;
            Integer integer0 = (Integer)this.d.get(s);
            if(integer0 == null) {
                throw new IllegalStateException("Could not find the index in the constructor \'" + d.constructorToString(this.b) + "\' for field with name \'" + s + "\', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
            }
            int v = (int)integer0;
            Object object1 = j0.i.read(b0);
            if(object1 == null && j0.l) {
                StringBuilder stringBuilder0 = e.y("null is not allowed as value for record component \'", s, "\' of primitive type; at path ");
                stringBuilder0.append(b0.getPath());
                throw new JsonParseException(stringBuilder0.toString());
            }
            ((Object[])object0)[v] = object1;
        }
    }

    public final u b;
    public final com.google.gson.c c;
    public final Excluder d;
    public final JsonAdapterAnnotationTypeAdapterFactory e;
    public final List f;

    public ReflectiveTypeAdapterFactory(u u0, com.google.gson.c c0, Excluder excluder0, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory0, List list0) {
        super();
        this.b = u0;
        this.c = c0;
        this.d = excluder0;
        this.e = jsonAdapterAnnotationTypeAdapterFactory0;
        this.f = list0;
    }

    public static void a(AccessibleObject accessibleObject0, Object object0) {
        if(Modifier.isStatic(((Member)accessibleObject0).getModifiers())) {
            object0 = null;
        }
        if(!L.canAccess(accessibleObject0, object0)) {
            throw new JsonIOException(a.p(d.getAccessibleObjectDescription(accessibleObject0, true), " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    public final LinkedHashMap b(com.google.gson.d d0, u6.a a0, Class class0, boolean z, boolean z1) {
        Class class3;
        Field[] arr_field1;
        int v3;
        int v2;
        TypeAdapter typeAdapter0;
        List list0;
        Method method1;
        boolean z6;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        if(class0.isInterface()) {
            return linkedHashMap0;
        }
        u6.a a1 = a0;
        boolean z2 = z;
        Class class1 = class0;
        while(class1 != Object.class) {
            Field[] arr_field = class1.getDeclaredFields();
            if(class1 != class0 && arr_field.length > 0) {
                ReflectionAccessFilter.FilterResult reflectionAccessFilter$FilterResult0 = L.getFilterResult(this.f, class1);
                if(reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
                    throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + class1 + " (supertype of " + class0 + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z2 = reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
            }
            boolean z3 = z2;
            int v = arr_field.length;
            int v1 = 0;
            while(v1 < v) {
                Field field0 = arr_field[v1];
                Class class2 = field0.getType();
                boolean z4 = !this.d.excludeClass(class2, ((boolean)1)) && !this.d.excludeField(field0, ((boolean)1));
                boolean z5 = !this.d.excludeClass(field0.getType(), false) && !this.d.excludeField(field0, false);
                if(z4 || z5) {
                    Class class4 = r6.c.class;
                    if(z1) {
                        if(Modifier.isStatic(field0.getModifiers())) {
                            z6 = false;
                            goto label_42;
                        }
                        else {
                            Method method0 = d.getAccessor(class1, field0);
                            if(!z3) {
                                d.makeAccessible(method0);
                            }
                            if(method0.getAnnotation(class4) != null && field0.getAnnotation(class4) == null) {
                                throw new JsonIOException(e.o("@SerializedName on ", d.getAccessibleObjectDescription(method0, false), " is not supported"));
                            }
                            z6 = z5;
                            method1 = method0;
                            goto label_43;
                        }
                        goto label_41;
                    }
                    else {
                    label_41:
                        z6 = z5;
                    }
                label_42:
                    method1 = null;
                label_43:
                    if(!z3 && method1 == null) {
                        d.makeAccessible(field0);
                    }
                    Type type0 = com.google.gson.internal.b.resolve(a1.getType(), class1, field0.getGenericType());
                    r6.c c0 = (r6.c)field0.getAnnotation(class4);
                    if(c0 == null) {
                        list0 = Collections.singletonList(this.c.translateName(field0));
                    }
                    else {
                        String s = c0.value();
                        String[] arr_s = c0.alternate();
                        if(arr_s.length == 0) {
                            list0 = Collections.singletonList(s);
                        }
                        else {
                            ArrayList arrayList0 = new ArrayList(arr_s.length + 1);
                            arrayList0.add(s);
                            Collections.addAll(arrayList0, arr_s);
                            list0 = arrayList0;
                        }
                    }
                    int v4 = list0.size();
                    int v5 = false;
                    j j0 = null;
                    while(v5 < v4) {
                        Object object0 = list0.get(v5);
                        boolean z7 = v5 == 0 ? z4 : false;
                        u6.a a2 = u6.a.get(type0);
                        boolean z8 = H.isPrimitive(a2.getRawType());
                        int v6 = field0.getModifiers();
                        boolean z9 = Modifier.isStatic(v6) && Modifier.isFinal(v6);
                        r6.b b0 = (r6.b)field0.getAnnotation(r6.b.class);
                        if(b0 == null) {
                            typeAdapter0 = null;
                        }
                        else {
                            this.e.getClass();
                            typeAdapter0 = JsonAdapterAnnotationTypeAdapterFactory.a(this.b, d0, a2, b0);
                        }
                        boolean z10 = typeAdapter0 != null;
                        if(typeAdapter0 == null) {
                            typeAdapter0 = d0.getAdapter(a2);
                        }
                        j j1 = j0;
                        j0 = (j)linkedHashMap0.put(((String)object0), new j(((String)object0), field0, z7, z6, z3, method1, z10, typeAdapter0, d0, a2, z8, z9));
                        if(j1 != null) {
                            j0 = j1;
                        }
                        ++v5;
                        z4 = z7;
                    }
                    v2 = v1;
                    v3 = v;
                    arr_field1 = arr_field;
                    class3 = class1;
                    if(j0 != null) {
                        throw new IllegalArgumentException("Class " + class0.getName() + " declares multiple JSON fields named \'" + j0.a + "\'; conflict is caused by fields " + d.fieldToString(j0.b) + " and " + d.fieldToString(field0));
                    }
                }
                else {
                    v2 = v1;
                    v3 = v;
                    arr_field1 = arr_field;
                    class3 = class1;
                }
                v1 = v2 + 1;
                class1 = class3;
                v = v3;
                arr_field = arr_field1;
            }
            a1 = u6.a.get(com.google.gson.internal.b.resolve(a1.getType(), class1, class1.getGenericSuperclass()));
            class1 = a1.getRawType();
        }
        return linkedHashMap0;
    }

    @Override  // com.google.gson.v
    public TypeAdapter create(com.google.gson.d d0, u6.a a0) {
        Class class0 = a0.getRawType();
        if(!Object.class.isAssignableFrom(class0)) {
            return null;
        }
        ReflectionAccessFilter.FilterResult reflectionAccessFilter$FilterResult0 = L.getFilterResult(this.f, class0);
        if(reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.BLOCK_ALL) {
            throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + class0 + ". Register a TypeAdapter for this type or adjust the access filter.");
        }
        boolean z = reflectionAccessFilter$FilterResult0 == ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
        return d.isRecord(class0) ? new RecordAdapter(class0, this.b(d0, a0, class0, z, true), z) : new FieldReflectionAdapter(this.b.get(a0), this.b(d0, a0, class0, z, false));
    }
}

