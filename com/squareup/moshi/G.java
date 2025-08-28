package com.squareup.moshi;

import B.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;

public final class g implements B {
    public final ArrayList a;
    public final ArrayList b;

    public g(ArrayList arrayList0, ArrayList arrayList1) {
        super();
        this.a = arrayList0;
        this.b = arrayList1;
    }

    public static f a(ArrayList arrayList0, Type type0, Set set0) {
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            f f0 = (f)arrayList0.get(v1);
            if(y0.equals(f0.a, type0) && f0.b.equals(set0)) {
                return f0;
            }
        }
        return null;
    }

    @Override  // com.squareup.moshi.B
    public C create(Type type0, Set set0, h0 h00) {
        f f0 = g.a(this.a, type0, set0);
        f f1 = g.a(this.b, type0, set0);
        C c0 = null;
        if(f0 == null && f1 == null) {
            return null;
        }
        if(f0 == null || f1 == null) {
            try {
                c0 = h00.nextAdapter(this, type0, set0);
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                StringBuilder stringBuilder0 = e.y("No ", (f0 == null ? "@ToJson" : "@FromJson"), " adapter for ");
                stringBuilder0.append(e7.f.typeAnnotatedWithAnnotations(type0, set0));
                throw new IllegalArgumentException(stringBuilder0.toString(), illegalArgumentException0);
            }
        }
        if(f0 != null) {
            f0.bind(h00, this);
        }
        if(f1 != null) {
            f1.bind(h00, this);
        }
        return new a(f0, c0, h00, f1, set0, type0);
    }

    public static g get(Object object0) {
        com.squareup.moshi.e e0;
        b b0;
        Method method1;
        Class class2;
        int v4;
        Method[] arr_method1;
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        Class class0 = object0.getClass();
        while(class0 != Object.class) {
            Method[] arr_method = class0.getDeclaredMethods();
            int v = arr_method.length;
            int v1 = 0;
            while(v1 < v) {
                Method method0 = arr_method[v1];
                boolean z = method0.isAnnotationPresent(w0.class);
                Class class1 = C.class;
                if(z) {
                    method0.setAccessible(true);
                    Type type0 = method0.getGenericReturnType();
                    Type[] arr_type = method0.getGenericParameterTypes();
                    Annotation[][] arr2_annotation = method0.getParameterAnnotations();
                    if(arr_type.length < 2 || arr_type[0] != Q.class || type0 != Void.TYPE) {
                        arr_method1 = arr_method;
                    }
                    else {
                        int v2 = arr_type.length;
                        int v3 = 2;
                        while(v3 < v2) {
                            Type type1 = arr_type[v3];
                            arr_method1 = arr_method;
                            if(!(type1 instanceof ParameterizedType) || ((ParameterizedType)type1).getRawType() != class1) {
                                goto label_34;
                            }
                            ++v3;
                            arr_method = arr_method1;
                        }
                        arr_method1 = arr_method;
                        Set set0 = e7.f.jsonAnnotations(arr2_annotation[1]);
                        v4 = v;
                        class2 = class1;
                        method1 = method0;
                        b0 = new b(arr_type[1], set0, object0, method0, arr_type.length, 2, true);  // 初始化器: Lcom/squareup/moshi/f;-><init>(Ljava/lang/reflect/Type;Ljava/util/Set;Ljava/lang/Object;Ljava/lang/reflect/Method;IIZ)V
                        goto label_42;
                    }
                label_34:
                    v4 = v;
                    class2 = class1;
                    if(arr_type.length != 1 || type0 == Void.TYPE) {
                        throw new IllegalArgumentException("Unexpected signature for " + method0 + ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
                    }
                    Set set1 = e7.f.jsonAnnotations(method0);
                    Set set2 = e7.f.jsonAnnotations(arr2_annotation[0]);
                    boolean z1 = e7.f.hasNullable(arr2_annotation[0]);
                    method1 = method0;
                    b0 = new c(arr_type[0], set2, object0, method0, arr_type.length, z1, arr_type, type0, set2, set1);
                label_42:
                    f f0 = g.a(arrayList0, b0.a, b0.b);
                    if(f0 != null) {
                        throw new IllegalArgumentException("Conflicting @ToJson methods:\n    " + f0.d + "\n    " + b0.d);
                    }
                    arrayList0.add(b0);
                }
                else {
                    arr_method1 = arr_method;
                    v4 = v;
                    class2 = class1;
                    method1 = method0;
                }
                if(method1.isAnnotationPresent(v.class)) {
                    method1.setAccessible(true);
                    Type type2 = method1.getGenericReturnType();
                    Set set3 = e7.f.jsonAnnotations(method1);
                    Type[] arr_type1 = method1.getGenericParameterTypes();
                    Annotation[][] arr2_annotation1 = method1.getParameterAnnotations();
                    if(arr_type1.length >= 1 && arr_type1[0] == H.class && type2 != Void.TYPE) {
                        int v5 = arr_type1.length;
                        int v6 = 1;
                        while(v6 < v5) {
                            Type type3 = arr_type1[v6];
                            if(!(type3 instanceof ParameterizedType) || ((ParameterizedType)type3).getRawType() != class2) {
                                goto label_68;
                            }
                            ++v6;
                        }
                        e0 = new d(type2, set3, object0, method1, arr_type1.length, 1, true);  // 初始化器: Lcom/squareup/moshi/f;-><init>(Ljava/lang/reflect/Type;Ljava/util/Set;Ljava/lang/Object;Ljava/lang/reflect/Method;IIZ)V
                    }
                    else {
                    label_68:
                        if(arr_type1.length != 1 || type2 == Void.TYPE) {
                            throw new IllegalArgumentException("Unexpected signature for " + method1 + ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
                        }
                        Set set4 = e7.f.jsonAnnotations(arr2_annotation1[0]);
                        boolean z2 = e7.f.hasNullable(arr2_annotation1[0]);
                        e0 = new com.squareup.moshi.e(type2, set3, object0, method1, arr_type1.length, z2, arr_type1, type2, set4, set3);
                    }
                    f f1 = g.a(arrayList1, e0.a, e0.b);
                    if(f1 != null) {
                        throw new IllegalArgumentException("Conflicting @FromJson methods:\n    " + f1.d + "\n    " + e0.d);
                    }
                    arrayList1.add(e0);
                }
                ++v1;
                arr_method = arr_method1;
                v = v4;
            }
            class0 = class0.getSuperclass();
        }
        if(arrayList0.isEmpty() && arrayList1.isEmpty()) {
            throw new IllegalArgumentException("Expected at least one @ToJson or @FromJson method on " + object0.getClass().getName());
        }
        return new g(arrayList0, arrayList1);
    }
}

