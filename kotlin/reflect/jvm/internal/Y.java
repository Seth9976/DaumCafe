package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.w;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.calls.B;
import kotlin.reflect.jvm.internal.calls.C;
import kotlin.reflect.jvm.internal.calls.D;
import kotlin.reflect.jvm.internal.calls.E;
import kotlin.reflect.jvm.internal.calls.H;
import kotlin.reflect.jvm.internal.calls.e;
import kotlin.reflect.jvm.internal.calls.f;
import kotlin.reflect.jvm.internal.calls.g;
import kotlin.reflect.jvm.internal.calls.j;
import kotlin.reflect.jvm.internal.calls.x;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.z;
import r8.b;

public final class y extends KCallableImpl implements w, h, kotlin.reflect.jvm.internal.h {
    public final KDeclarationContainerImpl g;
    public final String h;
    public final Object i;
    public final N j;
    public final l k;
    public final l l;
    public static final z[] m;

    static {
        y.m = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(y.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};
    }

    public y(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, Object object0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "signature");
        this(kDeclarationContainerImpl0, s, s1, null, object0);
    }

    public y(KDeclarationContainerImpl kDeclarationContainerImpl0, String s, String s1, L l0, Object object0) {
        super();
        this.g = kDeclarationContainerImpl0;
        this.h = s1;
        this.i = object0;
        this.j = Q.lazySoft(l0, new KFunctionImpl.descriptor.2(this, s));
        KFunctionImpl.caller.2 kFunctionImpl$caller$20 = new KFunctionImpl.caller.2(this);
        this.k = n.lazy(LazyThreadSafetyMode.PUBLICATION, kFunctionImpl$caller$20);
        KFunctionImpl.defaultCaller.2 kFunctionImpl$defaultCaller$20 = new KFunctionImpl.defaultCaller.2(this);
        this.l = n.lazy(LazyThreadSafetyMode.PUBLICATION, kFunctionImpl$defaultCaller$20);
    }

    public y(KDeclarationContainerImpl kDeclarationContainerImpl0, L l0) {
        A.checkNotNullParameter(kDeclarationContainerImpl0, "container");
        A.checkNotNullParameter(l0, "descriptor");
        String s = ((r)l0).getName().asString();
        A.checkNotNullExpressionValue(s, "descriptor.name.asString()");
        this(kDeclarationContainerImpl0, s, U.INSTANCE.mapSignature(l0).asString(), l0, CallableReference.NO_RECEIVER);
    }

    public static final D access$createConstructorCaller(y y0, Constructor constructor0, L l0, boolean z) {
        if(!z) {
            y0.getClass();
            if(b.shouldHideConstructorDueToInlineClassTypeValueParameters(l0)) {
                if(y0.isBound()) {
                    L l1 = y0.getDescriptor();
                    return new f(constructor0, H.coerceToExpectedReceiverType(y0.i, l1));
                }
                return new g(constructor0);
            }
        }
        if(y0.isBound()) {
            L l2 = y0.getDescriptor();
            return new kotlin.reflect.jvm.internal.calls.h(constructor0, H.coerceToExpectedReceiverType(y0.i, l2));
        }
        return new j(constructor0);
    }

    public static final C access$createInstanceMethodCaller(y y0, Method method0) {
        if(y0.isBound()) {
            L l0 = y0.getDescriptor();
            return new kotlin.reflect.jvm.internal.calls.w(method0, H.coerceToExpectedReceiverType(y0.i, l0));
        }
        return new kotlin.reflect.jvm.internal.calls.z(method0);
    }

    public static final C access$createJvmStaticInObjectCaller(y y0, Method method0) {
        return y0.isBound() ? new x(method0) : new kotlin.reflect.jvm.internal.calls.A(method0);
    }

    public static final C access$createStaticMethodCaller(y y0, Method method0) {
        if(y0.isBound()) {
            L l0 = y0.getDescriptor();
            return new kotlin.reflect.jvm.internal.calls.y(method0, H.coerceToExpectedReceiverType(y0.i, l0));
        }
        return new B(method0);
    }

    public static final String access$getSignature$p(y y0) {
        return y0.h;
    }

    // 去混淆评级： 低(25)
    @Override
    public boolean equals(Object object0) {
        y y0 = Z.asKFunctionImpl(object0);
        return y0 == null ? false : A.areEqual(this.getContainer(), y0.getContainer()) && A.areEqual(this.getName(), y0.getName()) && A.areEqual(this.h, y0.h) && A.areEqual(this.i, y0.i);
    }

    @Override  // kotlin.jvm.internal.w
    public int getArity() {
        return E.getArity(this.getCaller());
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public e getCaller() {
        return (e)this.k.getValue();
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public KDeclarationContainerImpl getContainer() {
        return this.g;
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public e getDefaultCaller() {
        return (e)this.l.getValue();
    }

    public L getDescriptor() {
        Object object0 = this.j.getValue(this, y.m[0]);
        A.checkNotNullExpressionValue(object0, "<get-descriptor>(...)");
        return (L)object0;
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public c getDescriptor() {
        return this.getDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl, kotlin.reflect.h, kotlin.reflect.jvm.internal.h
    public String getName() {
        String s = ((r)this.getDescriptor()).getName().asString();
        A.checkNotNullExpressionValue(s, "descriptor.name.asString()");
        return s;
    }

    @Override
    public int hashCode() {
        int v = this.getName().hashCode();
        return this.h.hashCode() + (v + this.getContainer().hashCode() * 0x1F) * 0x1F;
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke() {
        return kotlin.reflect.jvm.internal.g.invoke(this);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19, Object object20) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19, object20);
    }

    @Override  // kotlin.reflect.jvm.internal.h
    public Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11, Object object12, Object object13, Object object14, Object object15, Object object16, Object object17, Object object18, Object object19, Object object20, Object object21) {
        return kotlin.reflect.jvm.internal.g.invoke(this, object0, object1, object2, object3, object4, object5, object6, object7, object8, object9, object10, object11, object12, object13, object14, object15, object16, object17, object18, object19, object20, object21);
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl
    public boolean isBound() {
        return !A.areEqual(this.i, CallableReference.NO_RECEIVER);
    }

    @Override  // kotlin.reflect.h
    public boolean isExternal() {
        return this.getDescriptor().isExternal();
    }

    @Override  // kotlin.reflect.h
    public boolean isInfix() {
        return this.getDescriptor().isInfix();
    }

    @Override  // kotlin.reflect.h
    public boolean isInline() {
        return this.getDescriptor().isInline();
    }

    @Override  // kotlin.reflect.h
    public boolean isOperator() {
        return this.getDescriptor().isOperator();
    }

    @Override  // kotlin.reflect.jvm.internal.KCallableImpl, kotlin.reflect.h, kotlin.reflect.jvm.internal.h
    public boolean isSuspend() {
        return this.getDescriptor().isSuspend();
    }

    @Override
    public String toString() {
        L l0 = this.getDescriptor();
        return ReflectionObjectRenderer.INSTANCE.renderFunction(l0);
    }
}

