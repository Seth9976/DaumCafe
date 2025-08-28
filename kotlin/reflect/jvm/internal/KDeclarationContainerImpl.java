package kotlin.reflect.jvm.internal;

import U7.l;
import U7.p;
import androidx.compose.ui.contentcapture.a;
import e8.e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.r;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;

public abstract class KDeclarationContainerImpl implements o {
    public static final w Companion;
    public static final Class b;
    public static final Regex c;

    static {
        KDeclarationContainerImpl.Companion = new w(null);
        KDeclarationContainerImpl.b = s.class;
        KDeclarationContainerImpl.c = new Regex("<v#(\\d+)>");
    }

    public KDeclarationContainerImpl() {
        super();
    }

    public final void a(ArrayList arrayList0, String s, boolean z) {
        ArrayList arrayList1 = this.d(s);
        arrayList0.addAll(arrayList1);
        int v = arrayList1.size();
        for(int v1 = 0; v1 < (v + 0x1F) / 0x20; ++v1) {
            Class class0 = Integer.TYPE;
            A.checkNotNullExpressionValue(class0, "TYPE");
            arrayList0.add(class0);
        }
        if(z) {
            arrayList0.remove(KDeclarationContainerImpl.b);
            A.checkNotNullExpressionValue(KDeclarationContainerImpl.b, "DEFAULT_CONSTRUCTOR_MARKER");
            arrayList0.add(KDeclarationContainerImpl.b);
            return;
        }
        arrayList0.add(Object.class);
    }

    public final Collection b(kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0, KDeclarationContainerImpl.MemberBelonginess kDeclarationContainerImpl$MemberBelonginess0) {
        A.checkNotNullParameter(o0, "scope");
        A.checkNotNullParameter(kDeclarationContainerImpl$MemberBelonginess0, "belonginess");
        x x0 = new x(this);  // 初始化器: Lkotlin/reflect/jvm/internal/e;-><init>(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V
        Iterable iterable0 = r.getContributedDescriptors$default(o0, null, null, 3, null);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            m m0 = (m)object0;
            KCallableImpl kCallableImpl0 = !(m0 instanceof c) || A.areEqual(((c)m0).getVisibility(), F.INVISIBLE_FAKE) || !kDeclarationContainerImpl$MemberBelonginess0.accept(((c)m0)) ? null : ((KCallableImpl)m0.accept(x0, L.INSTANCE));
            if(kCallableImpl0 != null) {
                arrayList0.add(kCallableImpl0);
            }
        }
        return s0.toList(arrayList0);
    }

    public Class c() {
        Class class0 = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass());
        return class0 == null ? this.getJClass() : class0;
    }

    public final ArrayList d(String s) {
        int v3;
        ArrayList arrayList0 = new ArrayList();
        for(int v = 1; s.charAt(v) != 41; v = v3) {
            int v1;
            for(v1 = v; s.charAt(v1) == 91; ++v1) {
            }
            int v2 = s.charAt(v1);
            if(T.contains$default("VZCBSIFJD", ((char)v2), false, 2, null)) {
                v3 = v1 + 1;
            }
            else {
                if(v2 != 76) {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + s);
                }
                v3 = T.indexOf$default(s, ';', v, false, 4, null) + 1;
            }
            arrayList0.add(this.f(v, v3, s));
        }
        return arrayList0;
    }

    public static Method e(Class class0, String s, Class[] arr_class, Class class1, boolean z) {
        if(z) {
            arr_class[0] = class0;
        }
        Method method0 = KDeclarationContainerImpl.h(class0, s, arr_class, class1);
        if(method0 != null) {
            return method0;
        }
        Class class2 = class0.getSuperclass();
        if(class2 != null) {
            Method method1 = KDeclarationContainerImpl.e(class2, s, arr_class, class1, z);
            if(method1 != null) {
                return method1;
            }
        }
        Class[] arr_class1 = class0.getInterfaces();
        A.checkNotNullExpressionValue(arr_class1, "interfaces");
        for(int v = 0; v < arr_class1.length; ++v) {
            Class class3 = arr_class1[v];
            A.checkNotNullExpressionValue(class3, "superInterface");
            Method method2 = KDeclarationContainerImpl.e(class3, s, arr_class, class1, z);
            if(method2 != null) {
                return method2;
            }
            if(z) {
                Class class4 = e.tryLoadClass(ReflectClassUtilKt.getSafeClassLoader(class3), class3.getName() + "$DefaultImpls");
                if(class4 != null) {
                    arr_class[0] = class3;
                    Method method3 = KDeclarationContainerImpl.h(class4, s, arr_class, class1);
                    if(method3 != null) {
                        return method3;
                    }
                }
            }
        }
        return null;
    }

    public final Class f(int v, int v1, String s) {
        Class class0;
        switch(s.charAt(v)) {
            case 66: {
                return Byte.TYPE;
            }
            case 67: {
                return Character.TYPE;
            }
            case 68: {
                return Double.TYPE;
            }
            case 70: {
                return Float.TYPE;
            }
            case 73: {
                return Integer.TYPE;
            }
            case 74: {
                return Long.TYPE;
            }
            case 76: {
                ClassLoader classLoader0 = ReflectClassUtilKt.getSafeClassLoader(this.getJClass());
                String s1 = s.substring(v + 1, v1 - 1);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                class0 = classLoader0.loadClass(N.replace$default(s1, '/', '.', false, 4, null));
                A.checkNotNullExpressionValue(class0, "jClass.safeClassLoader.l…d - 1).replace(\'/\', \'.\'))");
                return class0;
            }
            case 83: {
                return Short.TYPE;
            }
            case 86: {
                class0 = Void.TYPE;
                A.checkNotNullExpressionValue(class0, "TYPE");
                return class0;
            }
            case 90: {
                return Boolean.TYPE;
            }
            case 91: {
                return Z.createArrayType(this.f(v + 1, v1, s));
            }
            default: {
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + s);
            }
        }
    }

    public final Constructor findConstructorBySignature(String s) {
        A.checkNotNullParameter(s, "desc");
        return KDeclarationContainerImpl.g(this.getJClass(), this.d(s));
    }

    public final Constructor findDefaultConstructor(String s) {
        A.checkNotNullParameter(s, "desc");
        Class class0 = this.getJClass();
        ArrayList arrayList0 = new ArrayList();
        this.a(arrayList0, s, true);
        return KDeclarationContainerImpl.g(class0, arrayList0);
    }

    public final Method findDefaultMethod(String s, String s1, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "desc");
        if(A.areEqual(s, "<init>")) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        if(z) {
            arrayList0.add(this.getJClass());
        }
        this.a(arrayList0, s1, false);
        return KDeclarationContainerImpl.e(this.c(), s + "$default", ((Class[])arrayList0.toArray(new Class[0])), this.f(T.indexOf$default(s1, ')', 0, false, 6, null) + 1, s1.length(), s1), z);
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.L findFunctionDescriptor(String s, String s1) {
        Collection collection0;
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        if(A.areEqual(s, "<init>")) {
            collection0 = s0.toList(this.getConstructorDescriptors());
        }
        else {
            i i0 = i.identifier(s);
            A.checkNotNullExpressionValue(i0, "identifier(name)");
            collection0 = this.getFunctions(i0);
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: collection0) {
            if(A.areEqual(U.INSTANCE.mapSignature(((kotlin.reflect.jvm.internal.impl.descriptors.L)object0)).asString(), s1)) {
                arrayList0.add(object0);
            }
        }
        if(arrayList0.size() != 1) {
            String s2 = s0.joinToString$default(collection0, "\n", null, null, 0, null, kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1.INSTANCE, 30, null);
            StringBuilder stringBuilder0 = a.w("Function \'", s, "\' (JVM signature: ", s1, ") not resolved in ");
            stringBuilder0.append(this);
            stringBuilder0.append(':');
            stringBuilder0.append((s2.length() == 0 ? " no members found" : "\n" + s2));
            throw new KotlinReflectionInternalError(stringBuilder0.toString());
        }
        return (kotlin.reflect.jvm.internal.impl.descriptors.L)s0.single(arrayList0);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/L;", "descriptor", "", "invoke", "(Lkotlin/reflect/jvm/internal/impl/descriptors/L;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1.INSTANCE = new kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1();
            }

            public kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findFunctionDescriptor.allMembers.1() {
                super(1);
            }

            public final CharSequence invoke(kotlin.reflect.jvm.internal.impl.descriptors.L l0) {
                A.checkNotNullParameter(l0, "descriptor");
                return kotlin.reflect.jvm.internal.impl.renderer.i.DEBUG_TEXT.render(l0) + " | " + U.INSTANCE.mapSignature(l0).asString();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.reflect.jvm.internal.impl.descriptors.L)object0));
            }
        }

    }

    public final Method findMethodBySignature(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "desc");
        if(A.areEqual(s, "<init>")) {
            return null;
        }
        Class[] arr_class = (Class[])this.d(s1).toArray(new Class[0]);
        Class class0 = this.f(T.indexOf$default(s1, ')', 0, false, 6, null) + 1, s1.length(), s1);
        Method method0 = KDeclarationContainerImpl.e(this.c(), s, arr_class, class0, false);
        if(method0 != null) {
            return method0;
        }
        if(this.c().isInterface()) {
            Method method1 = KDeclarationContainerImpl.e(Object.class, s, arr_class, class0, false);
            return method1 == null ? null : method1;
        }
        return null;
    }

    public final h0 findPropertyDescriptor(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        kotlin.text.x x0 = KDeclarationContainerImpl.c.matchEntire(s1);
        if(x0 != null) {
            String s2 = (String)((kotlin.text.A)((kotlin.text.A)x0).getDestructured().getMatch()).getGroupValues().get(1);
            h0 h00 = this.getLocalProperty(Integer.parseInt(s2));
            if(h00 != null) {
                return h00;
            }
            StringBuilder stringBuilder0 = B.e.y("Local property #", s2, " not found in ");
            stringBuilder0.append(this.getJClass());
            throw new KotlinReflectionInternalError(stringBuilder0.toString());
        }
        i i0 = i.identifier(s);
        A.checkNotNullExpressionValue(i0, "identifier(name)");
        Iterable iterable0 = this.getProperties(i0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            if(A.areEqual(U.INSTANCE.mapPropertySignature(((h0)object0)).asString(), s1)) {
                arrayList0.add(object0);
            }
        }
        if(!arrayList0.isEmpty()) {
            if(arrayList0.size() != 1) {
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                for(Object object1: arrayList0) {
                    G g0 = ((h0)object1).getVisibility();
                    Object object2 = linkedHashMap0.get(g0);
                    if(object2 == null) {
                        object2 = new ArrayList();
                        linkedHashMap0.put(g0, object2);
                    }
                    ((List)object2).add(object1);
                }
                Collection collection0 = F0.toSortedMap(linkedHashMap0, new v(kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2.INSTANCE)).values();
                A.checkNotNullExpressionValue(collection0, "properties\n             …\n                }.values");
                List list0 = (List)s0.last(collection0);
                if(list0.size() == 1) {
                    A.checkNotNullExpressionValue(list0, "mostVisibleProperties");
                    return (h0)s0.first(list0);
                }
                i i1 = i.identifier(s);
                A.checkNotNullExpressionValue(i1, "identifier(name)");
                String s3 = s0.joinToString$default(this.getProperties(i1), "\n", null, null, 0, null, kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1.INSTANCE, 30, null);
                StringBuilder stringBuilder1 = a.w("Property \'", s, "\' (JVM signature: ", s1, ") not resolved in ");
                stringBuilder1.append(this);
                stringBuilder1.append(':');
                stringBuilder1.append((s3.length() == 0 ? " no members found" : "\n" + s3));
                throw new KotlinReflectionInternalError(stringBuilder1.toString());
            }
            return (h0)s0.single(arrayList0);
        }
        StringBuilder stringBuilder2 = a.w("Property \'", s, "\' (JVM signature: ", s1, ") not resolved in ");
        stringBuilder2.append(this);
        throw new KotlinReflectionInternalError(stringBuilder2.toString());

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/h0;", "descriptor", "", "invoke", "(Lkotlin/reflect/jvm/internal/impl/descriptors/h0;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1.INSTANCE = new kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1();
            }

            public kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.allMembers.1() {
                super(1);
            }

            public final CharSequence invoke(h0 h00) {
                A.checkNotNullParameter(h00, "descriptor");
                return kotlin.reflect.jvm.internal.impl.renderer.i.DEBUG_TEXT.render(h00) + " | " + U.INSTANCE.mapPropertySignature(h00).asString();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((h0)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u000E\u0010\u0002\u001A\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000E\u0010\u0003\u001A\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/impl/descriptors/G;", "kotlin.jvm.PlatformType", "first", "second", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2 extends Lambda implements p {
            public static final kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2.INSTANCE = new kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2();
            }

            public kotlin.reflect.jvm.internal.KDeclarationContainerImpl.findPropertyDescriptor.mostVisibleProperties.2() {
                super(2);
            }

            public final Integer invoke(G g0, G g1) {
                Integer integer0 = F.compare(g0, g1);
                return integer0 == null ? 0 : ((int)integer0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((G)object0), ((G)object1));
            }
        }

    }

    public static Constructor g(Class class0, ArrayList arrayList0) {
        try {
            Class[] arr_class = (Class[])arrayList0.toArray(new Class[0]);
            return class0.getDeclaredConstructor(((Class[])Arrays.copyOf(arr_class, arr_class.length)));
        }
        catch(NoSuchMethodException unused_ex) {
            return null;
        }
    }

    public abstract Collection getConstructorDescriptors();

    public abstract Collection getFunctions(i arg1);

    @Override  // kotlin.jvm.internal.o
    public abstract Class getJClass();

    public abstract h0 getLocalProperty(int arg1);

    @Override  // kotlin.jvm.internal.o
    public abstract Collection getMembers();

    public abstract Collection getProperties(i arg1);

    public static Method h(Class class0, String s, Class[] arr_class, Class class1) {
        try {
            Method method0 = class0.getDeclaredMethod(s, ((Class[])Arrays.copyOf(arr_class, arr_class.length)));
            if(A.areEqual(method0.getReturnType(), class1)) {
                return method0;
            }
            Method[] arr_method = class0.getDeclaredMethods();
            A.checkNotNullExpressionValue(arr_method, "declaredMethods");
            for(int v = 0; v < arr_method.length; ++v) {
                Method method1 = arr_method[v];
                if(A.areEqual(method1.getName(), s) && A.areEqual(method1.getReturnType(), class1) && Arrays.equals(method1.getParameterTypes(), arr_class)) {
                    return method1;
                }
            }
        }
        catch(NoSuchMethodException unused_ex) {
        }
        return null;
    }
}

