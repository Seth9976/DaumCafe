package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import d8.b;
import d8.c;
import i8.a;
import i8.g;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.H0;
import kotlin.reflect.jvm.internal.impl.descriptors.K0;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class ReflectJavaClass extends r implements g, k, x {
    public final Class a;

    public ReflectJavaClass(Class class0) {
        A.checkNotNullParameter(class0, "klass");
        super();
        this.a = class0;
    }

    public static final boolean access$isEnumValuesOrValueOf(ReflectJavaClass reflectJavaClass0, Method method0) {
        reflectJavaClass0.getClass();
        String s = method0.getName();
        if(A.areEqual(s, "values")) {
            Class[] arr_class = method0.getParameterTypes();
            A.checkNotNullExpressionValue(arr_class, "method.parameterTypes");
            return arr_class.length == 0;
        }
        return A.areEqual(s, "valueOf") ? Arrays.equals(method0.getParameterTypes(), new Class[]{String.class}) : false;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof ReflectJavaClass && A.areEqual(this.a, ((ReflectJavaClass)object0).a);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.g
    public a findAnnotation(d d0) {
        return this.findAnnotation(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        AnnotatedElement annotatedElement0 = this.getElement();
        if(annotatedElement0 != null) {
            Annotation[] arr_annotation = annotatedElement0.getDeclaredAnnotations();
            return arr_annotation == null ? null : l.findAnnotation(arr_annotation, d0);
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.g
    public Collection getAnnotations() {
        return this.getAnnotations();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public List getAnnotations() {
        AnnotatedElement annotatedElement0 = this.getElement();
        if(annotatedElement0 != null) {
            Annotation[] arr_annotation = annotatedElement0.getDeclaredAnnotations();
            if(arr_annotation != null) {
                List list0 = l.getAnnotations(arr_annotation);
                return list0 == null ? h0.emptyList() : list0;
            }
        }
        return h0.emptyList();
    }

    @Override  // i8.g
    public Collection getConstructors() {
        return this.getConstructors();
    }

    public List getConstructors() {
        Constructor[] arr_constructor = this.a.getDeclaredConstructors();
        A.checkNotNullExpressionValue(arr_constructor, "klass.declaredConstructors");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNot(b0.asSequence(arr_constructor), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2.INSTANCE));

        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1 extends FunctionReference implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.1() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "isSynthetic";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(Member.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "isSynthetic()Z";
            }

            public final Boolean invoke(Member member0) {
                A.checkNotNullParameter(member0, "p0");
                return Boolean.valueOf(member0.isSynthetic());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Member)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2 extends FunctionReference implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.constructors.2() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "<init>";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(q.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "<init>(Ljava/lang/reflect/Constructor;)V";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Constructor)object0));
            }

            public final q invoke(Constructor constructor0) {
                A.checkNotNullParameter(constructor0, "p0");
                return new q(constructor0);
            }
        }

    }

    public Class getElement() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k
    public AnnotatedElement getElement() {
        return this.getElement();
    }

    @Override  // i8.g
    public Collection getFields() {
        return this.getFields();
    }

    public List getFields() {
        Field[] arr_field = this.a.getDeclaredFields();
        A.checkNotNullExpressionValue(arr_field, "klass.declaredFields");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNot(b0.asSequence(arr_field), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2.INSTANCE));

        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1 extends FunctionReference implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.1() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "isSynthetic";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(Member.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "isSynthetic()Z";
            }

            public final Boolean invoke(Member member0) {
                A.checkNotNullParameter(member0, "p0");
                return Boolean.valueOf(member0.isSynthetic());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Member)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2 extends FunctionReference implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.fields.2() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "<init>";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(t.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "<init>(Ljava/lang/reflect/Field;)V";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Field)object0));
            }

            public final t invoke(Field field0) {
                A.checkNotNullParameter(field0, "p0");
                return new t(field0);
            }
        }

    }

    @Override  // i8.g
    public d getFqName() {
        d d0 = ReflectClassUtilKt.getClassId(this.a).asSingleFqName();
        A.checkNotNullExpressionValue(d0, "klass.classId.asSingleFqName()");
        return d0;
    }

    @Override  // i8.g
    public Collection getInnerClassNames() {
        return this.getInnerClassNames();
    }

    public List getInnerClassNames() {
        Class[] arr_class = this.a.getDeclaredClasses();
        A.checkNotNullExpressionValue(arr_class, "klass.declaredClasses");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(SequencesKt___SequencesKt.filterNot(b0.asSequence(arr_class), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1.INSTANCE), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2.INSTANCE));

        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1 extends Lambda implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.1() {
                super(1);
            }

            public final Boolean invoke(Class class0) {
                String s = class0.getSimpleName();
                A.checkNotNullExpressionValue(s, "it.simpleName");
                return s.length() == 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Class)object0));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2 extends Lambda implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.innerClassNames.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Class)object0));
            }

            public final i invoke(Class class0) {
                String s = class0.getSimpleName();
                if(!i.isValidIdentifier(s)) {
                    s = null;
                }
                return s == null ? null : i.identifier(s);
            }
        }

    }

    @Override  // i8.g
    public LightClassOriginKind getLightClassOriginKind() [...] // Inlined contents

    @Override  // i8.g
    public Collection getMethods() {
        return this.getMethods();
    }

    public List getMethods() {
        Method[] arr_method = this.a.getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "klass.declaredMethods");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(b0.asSequence(arr_method), new U7.l() {
            {
                ReflectJavaClass.this = reflectJavaClass0;
                super(1);
            }

            public final Boolean invoke(Method method0) {
                boolean z = false;
                if(!method0.isSynthetic()) {
                    if(ReflectJavaClass.this.isEnum()) {
                        A.checkNotNullExpressionValue(method0, "method");
                        return ReflectJavaClass.access$isEnumValuesOrValueOf(ReflectJavaClass.this, method0) ? false : true;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Method)object0));
            }
        }), kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2.INSTANCE));

        final class kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2 extends FunctionReference implements U7.l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass.methods.2() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "<init>";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final kotlin.reflect.g getOwner() {
                return G.getOrCreateKotlinClass(w.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "<init>(Ljava/lang/reflect/Method;)V";
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Method)object0));
            }

            public final w invoke(Method method0) {
                A.checkNotNullParameter(method0, "p0");
                return new w(method0);
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x
    public int getModifiers() {
        return this.a.getModifiers();
    }

    @Override  // i8.g
    public i getName() {
        i i0 = i.identifier(this.a.getSimpleName());
        A.checkNotNullExpressionValue(i0, "identifier(klass.simpleName)");
        return i0;
    }

    @Override  // i8.g
    public g getOuterClass() {
        return this.getOuterClass();
    }

    public ReflectJavaClass getOuterClass() {
        Class class0 = this.a.getDeclaringClass();
        return class0 == null ? null : new ReflectJavaClass(class0);
    }

    @Override  // i8.g
    public Collection getPermittedTypes() {
        Class[] arr_class = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.INSTANCE.loadGetPermittedSubclasses(this.a);
        if(arr_class != null) {
            Collection collection0 = new ArrayList(arr_class.length);
            for(int v = 0; v < arr_class.length; ++v) {
                collection0.add(new p(arr_class[v]));
            }
            return collection0;
        }
        return h0.emptyList();
    }

    @Override  // i8.g
    public Collection getRecordComponents() {
        Object[] arr_object = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.INSTANCE.loadGetRecordComponents(this.a);
        if(arr_object == null) {
            arr_object = new Object[0];
        }
        Collection collection0 = new ArrayList(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            collection0.add(new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.A(arr_object[v]));
        }
        return collection0;
    }

    @Override  // i8.g
    public Collection getSupertypes() {
        Class class0 = this.a;
        Type type0 = Object.class;
        if(A.areEqual(class0, type0)) {
            return h0.emptyList();
        }
        K k0 = new K(2);
        Type type1 = class0.getGenericSuperclass();
        if(type1 != null) {
            type0 = type1;
        }
        k0.add(type0);
        Type[] arr_type = class0.getGenericInterfaces();
        A.checkNotNullExpressionValue(arr_type, "klass.genericInterfaces");
        k0.addSpread(arr_type);
        Iterable iterable0 = h0.listOf(k0.toArray(new Type[k0.size()]));
        Collection collection0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            collection0.add(new p(((Type)object0)));
        }
        return collection0;
    }

    @Override  // i8.g
    public List getTypeParameters() {
        TypeVariable[] arr_typeVariable = this.a.getTypeParameters();
        A.checkNotNullExpressionValue(arr_typeVariable, "klass.typeParameters");
        List list0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            list0.add(new D(arr_typeVariable[v]));
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.g
    public N0 getVisibility() {
        int v = this.getModifiers();
        if(Modifier.isPublic(v)) {
            return K0.INSTANCE;
        }
        if(Modifier.isPrivate(v)) {
            return H0.INSTANCE;
        }
        if(Modifier.isProtected(v)) {
            return Modifier.isStatic(v) ? c.INSTANCE : b.INSTANCE;
        }
        return d8.a.INSTANCE;
    }

    @Override  // i8.g
    public boolean hasDefaultConstructor() {
        return false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.g
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }

    @Override  // i8.g
    public boolean isAnnotationType() {
        return this.a.isAnnotation();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k, i8.g
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    @Override  // i8.g
    public boolean isEnum() {
        return this.a.isEnum();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.g
    public boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }

    @Override  // i8.g
    public boolean isInterface() {
        return this.a.isInterface();
    }

    @Override  // i8.g
    public boolean isRecord() {
        Boolean boolean0 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.INSTANCE.loadIsRecord(this.a);
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    @Override  // i8.g
    public boolean isSealed() {
        Boolean boolean0 = kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.INSTANCE.loadIsSealed(this.a);
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.x, i8.g
    public boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }

    @Override
    public String toString() {
        return ReflectJavaClass.class.getName() + ": " + this.a;
    }
}

