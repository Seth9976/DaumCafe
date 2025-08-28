package kotlin.reflect.jvm.internal.calls;

import T7.a;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.d;

public abstract class AnnotationConstructorCallerKt {
    public static final Void access$throwIllegalArgumentType(int v, String s, Class class0) {
        String s1;
        d d0;
        Class class1 = Class.class;
        if(A.areEqual(class0, class1)) {
            d0 = G.getOrCreateKotlinClass(d.class);
        }
        else {
            d0 = !class0.isArray() || !A.areEqual(class0.getComponentType(), class1) ? a.getKotlinClass(class0) : G.getOrCreateKotlinClass(d[].class);
        }
        if(A.areEqual(d0.getQualifiedName(), G.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
            Class class2 = a.getJavaClass(d0).getComponentType();
            A.checkNotNullExpressionValue(class2, "kotlinClass.java.componentType");
            s1 = d0.getQualifiedName() + '<' + a.getKotlinClass(class2).getQualifiedName() + '>';
        }
        else {
            s1 = d0.getQualifiedName();
        }
        throw new IllegalArgumentException("Argument #" + v + ' ' + s + " is not of the required type " + s1);
    }

    public static final Object access$transformKotlinToJvm(Object object0, Class class0) {
        if(!(object0 instanceof Class)) {
            if(object0 instanceof d) {
                object0 = a.getJavaClass(((d)object0));
                return class0.isInstance(object0) ? object0 : null;
            }
            boolean z = false;
            if(!(object0 instanceof Object[])) {
                z = true;
            }
            else if(!(((Object[])object0) instanceof Class[])) {
                z = true;
                if(((Object[])object0) instanceof d[]) {
                    A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                    d[] arr_d = (d[])object0;
                    ArrayList arrayList0 = new ArrayList(arr_d.length);
                    for(int v = 0; v < arr_d.length; ++v) {
                        arrayList0.add(a.getJavaClass(arr_d[v]));
                    }
                    object0 = arrayList0.toArray(new Class[0]);
                    return class0.isInstance(object0) ? object0 : null;
                }
                object0 = (Object[])object0;
            }
            if(z) {
                return class0.isInstance(object0) ? object0 : null;
            }
        }
        return null;
    }

    public static final Object createAnnotationInstance(Class class0, Map map0, List list0) {
        A.checkNotNullParameter(class0, "annotationClass");
        A.checkNotNullParameter(map0, "values");
        A.checkNotNullParameter(list0, "methods");
        l l0 = n.lazy(new U7.a(map0) {
            final Map $values;

            {
                this.$values = map0;
                super(0);
            }

            public final Integer invoke() {
                int v1;
                int v = 0;
                for(Object object0: this.$values.entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    Object object1 = ((Map.Entry)object0).getValue();
                    if(object1 instanceof boolean[]) {
                        v1 = Arrays.hashCode(((boolean[])object1));
                    }
                    else if(object1 instanceof char[]) {
                        v1 = Arrays.hashCode(((char[])object1));
                    }
                    else if(object1 instanceof byte[]) {
                        v1 = Arrays.hashCode(((byte[])object1));
                    }
                    else if(object1 instanceof short[]) {
                        v1 = Arrays.hashCode(((short[])object1));
                    }
                    else if(object1 instanceof int[]) {
                        v1 = Arrays.hashCode(((int[])object1));
                    }
                    else if(object1 instanceof float[]) {
                        v1 = Arrays.hashCode(((float[])object1));
                    }
                    else if(object1 instanceof long[]) {
                        v1 = Arrays.hashCode(((long[])object1));
                    }
                    else if(object1 instanceof double[]) {
                        v1 = Arrays.hashCode(((double[])object1));
                    }
                    else {
                        v1 = object1 instanceof Object[] ? Arrays.hashCode(((Object[])object1)) : object1.hashCode();
                    }
                    v += v1 ^ s.hashCode() * 0x7F;
                }
                return v;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        b b0 = new b(class0, map0, n.lazy(new U7.a(class0, map0) {
            final Class $annotationClass;
            final Map $values;

            {
                this.$annotationClass = class0;
                this.$values = map0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String invoke() {
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append('@');
                stringBuilder0.append(this.$annotationClass.getCanonicalName());
                s0.joinTo$default(this.$values.entrySet(), stringBuilder0, ", ", "(", ")", 0, null, kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1.INSTANCE, 0x30, null);
                String s = stringBuilder0.toString();
                A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
                return s;

                @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0012\u0010\u0004\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "T", "", "entry", "", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
                final class kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1 extends Lambda implements U7.l {
                    public static final kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1 INSTANCE;

                    static {
                        kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1.INSTANCE = new kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1();
                    }

                    public kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance.toString.2.1.1() {
                        super(1);
                    }

                    public final CharSequence invoke(Map.Entry map$Entry0) {
                        String s1;
                        A.checkNotNullParameter(map$Entry0, "entry");
                        String s = (String)map$Entry0.getKey();
                        Object object0 = map$Entry0.getValue();
                        if(object0 instanceof boolean[]) {
                            s1 = Arrays.toString(((boolean[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof char[]) {
                            s1 = Arrays.toString(((char[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof byte[]) {
                            s1 = Arrays.toString(((byte[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof short[]) {
                            s1 = Arrays.toString(((short[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof int[]) {
                            s1 = Arrays.toString(((int[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof float[]) {
                            s1 = Arrays.toString(((float[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof long[]) {
                            s1 = Arrays.toString(((long[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof double[]) {
                            s1 = Arrays.toString(((double[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        if(object0 instanceof Object[]) {
                            s1 = Arrays.toString(((Object[])object0));
                            A.checkNotNullExpressionValue(s1, "toString(this)");
                            return s + '=' + s1;
                        }
                        return s + '=' + object0.toString();
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((Map.Entry)object0));
                    }
                }

            }
        }), l0, list0);
        Object object0 = Proxy.newProxyInstance(class0.getClassLoader(), new Class[]{class0}, b0);
        A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return object0;
    }

    public static Object createAnnotationInstance$default(Class class0, Map map0, List list0, int v, Object object0) {
        if((v & 4) != 0) {
            Iterable iterable0 = map0.keySet();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object1: iterable0) {
                arrayList0.add(class0.getDeclaredMethod(((String)object1), null));
            }
            list0 = arrayList0;
        }
        return AnnotationConstructorCallerKt.createAnnotationInstance(class0, map0, list0);
    }
}

