package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.Origin;
import kotlin.reflect.jvm.internal.calls.H;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.q;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/e;", "Ljava/lang/reflect/Executable;", "invoke", "()Lkotlin/reflect/jvm/internal/calls/e;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class KFunctionImpl.caller.2 extends Lambda implements a {
    public KFunctionImpl.caller.2(y y0) {
        y.this = y0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final e invoke() {
        Constructor constructor0;
        L l0 = y.this.getDescriptor();
        m m0 = U.INSTANCE.mapSignature(l0);
        if(m0 instanceof k) {
            if(y.this.b()) {
                Class class0 = y.this.getContainer().getJClass();
                Iterable iterable0 = y.this.getParameters();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    String s = ((KParameterImpl)(((q)object0))).getName();
                    A.checkNotNull(s);
                    arrayList0.add(s);
                }
                return new kotlin.reflect.jvm.internal.calls.a(class0, arrayList0, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            constructor0 = y.this.getContainer().findConstructorBySignature(((k)m0).getConstructorDesc());
            goto label_25;
        }
        if(m0 instanceof l) {
            constructor0 = y.this.getContainer().findMethodBySignature(((l)m0).getMethodName(), ((l)m0).getMethodDesc());
            goto label_25;
        }
        boolean z = false;
        if(m0 instanceof j) {
            z = true;
            constructor0 = ((j)m0).getMethod();
        }
        else if(m0 instanceof JvmFunctionSignature.JavaConstructor) {
            z = true;
            constructor0 = ((JvmFunctionSignature.JavaConstructor)m0).getConstructor();
        }
        if(z) {
        label_25:
            if(constructor0 instanceof Constructor) {
                L l1 = y.this.getDescriptor();
                return H.createInlineClassAwareCallerIfNeeded$default(y.access$createConstructorCaller(y.this, constructor0, l1, false), y.this.getDescriptor(), false, 2, null);
            }
            if(!(constructor0 instanceof Method)) {
                throw new KotlinReflectionInternalError("Could not compute caller for function: " + y.this.getDescriptor() + " (member = " + constructor0 + ')');
            }
            if(!Modifier.isStatic(((Method)constructor0).getModifiers())) {
                return H.createInlineClassAwareCallerIfNeeded$default(y.access$createInstanceMethodCaller(y.this, ((Method)constructor0)), y.this.getDescriptor(), false, 2, null);
            }
            return ((b)y.this.getDescriptor()).getAnnotations().findAnnotation(Z.getJVM_STATIC()) == null ? H.createInlineClassAwareCallerIfNeeded$default(y.access$createStaticMethodCaller(y.this, ((Method)constructor0)), y.this.getDescriptor(), false, 2, null) : H.createInlineClassAwareCallerIfNeeded$default(y.access$createJvmStaticInObjectCaller(y.this, ((Method)constructor0)), y.this.getDescriptor(), false, 2, null);
        }
        if(!(m0 instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor)) {
            throw new NoWhenBranchMatchedException();
        }
        List list0 = ((JvmFunctionSignature.FakeJavaAnnotationConstructor)m0).getMethods();
        Class class1 = y.this.getContainer().getJClass();
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object1: list0) {
            arrayList1.add(((Method)object1).getName());
        }
        return new kotlin.reflect.jvm.internal.calls.a(class1, arrayList1, AnnotationConstructorCaller.CallMode.POSITIONAL_CALL, AnnotationConstructorCaller.Origin.JAVA, list0);
    }
}

