package kotlin.reflect.jvm.internal;

import U7.a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.CallMode;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCaller.Origin;
import kotlin.reflect.jvm.internal.calls.D;
import kotlin.reflect.jvm.internal.calls.H;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.q;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/e;", "Ljava/lang/reflect/Executable;", "invoke", "()Lkotlin/reflect/jvm/internal/calls/e;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class KFunctionImpl.defaultCaller.2 extends Lambda implements a {
    public KFunctionImpl.defaultCaller.2(y y0) {
        y.this = y0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final e invoke() {
        D d0;
        Method method0;
        L l0 = y.this.getDescriptor();
        m m0 = U.INSTANCE.mapSignature(l0);
        if(m0 instanceof l) {
            String s = ((l)m0).getMethodName();
            String s1 = ((l)m0).getMethodDesc();
            Member member0 = y.this.getCaller().getMember();
            A.checkNotNull(member0);
            boolean z = Modifier.isStatic(member0.getModifiers());
            method0 = y.this.getContainer().findDefaultMethod(s, s1, !z);
        }
        else if(m0 instanceof k) {
            if(y.this.b()) {
                Class class0 = y.this.getContainer().getJClass();
                Iterable iterable0 = y.this.getParameters();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    String s2 = ((KParameterImpl)(((q)object0))).getName();
                    A.checkNotNull(s2);
                    arrayList0.add(s2);
                }
                return new kotlin.reflect.jvm.internal.calls.a(class0, arrayList0, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.KOTLIN, null, 16, null);
            }
            String s3 = ((k)m0).getConstructorDesc();
            method0 = y.this.getContainer().findDefaultConstructor(s3);
        }
        else {
            if(m0 instanceof JvmFunctionSignature.FakeJavaAnnotationConstructor) {
                List list0 = ((JvmFunctionSignature.FakeJavaAnnotationConstructor)m0).getMethods();
                Class class1 = y.this.getContainer().getJClass();
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object1: list0) {
                    arrayList1.add(((Method)object1).getName());
                }
                return new kotlin.reflect.jvm.internal.calls.a(class1, arrayList1, AnnotationConstructorCaller.CallMode.CALL_BY_NAME, AnnotationConstructorCaller.Origin.JAVA, list0);
            }
            method0 = null;
        }
        if(method0 instanceof Constructor) {
            L l1 = y.this.getDescriptor();
            d0 = y.access$createConstructorCaller(y.this, ((Constructor)method0), l1, true);
            return d0 == null ? null : H.createInlineClassAwareCallerIfNeeded(d0, y.this.getDescriptor(), true);
        }
        if(method0 instanceof Method) {
            if(((b)y.this.getDescriptor()).getAnnotations().findAnnotation(Z.getJVM_STATIC()) != null) {
                kotlin.reflect.jvm.internal.impl.descriptors.m m1 = y.this.getDescriptor().getContainingDeclaration();
                A.checkNotNull(m1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                if(!((f)m1).isCompanionObject()) {
                    d0 = y.access$createJvmStaticInObjectCaller(y.this, method0);
                    return d0 == null ? null : H.createInlineClassAwareCallerIfNeeded(d0, y.this.getDescriptor(), true);
                }
            }
            d0 = y.access$createStaticMethodCaller(y.this, method0);
            return d0 == null ? null : H.createInlineClassAwareCallerIfNeeded(d0, y.this.getDescriptor(), true);
        }
        return null;
    }
}

