package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

public final class a implements e {
    public final Class a;
    public final List b;
    public final AnnotationConstructorCaller.CallMode c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public a(Class class0, List list0, AnnotationConstructorCaller.CallMode annotationConstructorCaller$CallMode0, AnnotationConstructorCaller.Origin annotationConstructorCaller$Origin0, List list1) {
        A.checkNotNullParameter(class0, "jClass");
        A.checkNotNullParameter(list0, "parameterNames");
        A.checkNotNullParameter(annotationConstructorCaller$CallMode0, "callMode");
        A.checkNotNullParameter(annotationConstructorCaller$Origin0, "origin");
        A.checkNotNullParameter(list1, "methods");
        super();
        this.a = class0;
        this.b = list0;
        this.c = annotationConstructorCaller$CallMode0;
        this.d = list1;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
        for(Object object0: list1) {
            arrayList0.add(((Method)object0).getGenericReturnType());
        }
        this.e = arrayList0;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.d, 10));
        for(Object object1: this.d) {
            Class class1 = ((Method)object1).getReturnType();
            A.checkNotNullExpressionValue(class1, "it");
            Class class2 = ReflectClassUtilKt.getWrapperByPrimitive(class1);
            if(class2 != null) {
                class1 = class2;
            }
            arrayList1.add(class1);
        }
        this.f = arrayList1;
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(this.d, 10));
        for(Object object2: this.d) {
            arrayList2.add(((Method)object2).getDefaultValue());
        }
        this.g = arrayList2;
        if(this.c == AnnotationConstructorCaller.CallMode.POSITIONAL_CALL && annotationConstructorCaller$Origin0 == AnnotationConstructorCaller.Origin.JAVA && !s0.minus(this.b, "value").isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    public a(Class class0, List list0, AnnotationConstructorCaller.CallMode annotationConstructorCaller$CallMode0, AnnotationConstructorCaller.Origin annotationConstructorCaller$Origin0, List list1, int v, s s0) {
        List list2;
        if((v & 16) == 0) {
            list2 = list1;
        }
        else {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(class0.getDeclaredMethod(((String)object0), null));
            }
            list2 = arrayList0;
        }
        this(class0, list0, annotationConstructorCaller$CallMode0, annotationConstructorCaller$Origin0, list2);
    }

    @Override  // kotlin.reflect.jvm.internal.calls.e
    public Object call(Object[] arr_object) {
        List list0;
        A.checkNotNullParameter(arr_object, "args");
        this.checkArguments(arr_object);
        ArrayList arrayList0 = new ArrayList(arr_object.length);
        int v = 0;
        int v1 = 0;
        while(true) {
            list0 = this.b;
            if(v >= arr_object.length) {
                break;
            }
            Object object0 = arr_object[v];
            ArrayList arrayList1 = this.f;
            Object object1 = object0 != null || this.c != AnnotationConstructorCaller.CallMode.CALL_BY_NAME ? AnnotationConstructorCallerKt.access$transformKotlinToJvm(object0, ((Class)arrayList1.get(v1))) : this.g.get(v1);
            if(object1 != null) {
                arrayList0.add(object1);
                ++v;
                ++v1;
                continue;
            }
            AnnotationConstructorCallerKt.access$throwIllegalArgumentType(v1, ((String)list0.get(v1)), ((Class)arrayList1.get(v1)));
            throw null;
        }
        Map map0 = G0.toMap(s0.zip(list0, arrayList0));
        return AnnotationConstructorCallerKt.createAnnotationInstance(this.a, map0, this.d);
    }

    public void checkArguments(Object[] arr_object) {
        d.checkArguments(this, arr_object);
    }

    public Void getMember() [...] // Inlined contents

    @Override  // kotlin.reflect.jvm.internal.calls.e
    public Member getMember() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.e
    public List getParameterTypes() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.calls.e
    public Type getReturnType() {
        return this.a;
    }
}

