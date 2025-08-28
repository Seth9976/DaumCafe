package kotlin.reflect.jvm.internal;

import U7.l;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

public final class JvmFunctionSignature.FakeJavaAnnotationConstructor extends m {
    public final List a;

    public JvmFunctionSignature.FakeJavaAnnotationConstructor(Class class0) {
        A.checkNotNullParameter(class0, "jClass");
        super(null);
        Method[] arr_method = class0.getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "jClass.declaredMethods");
        this.a = b0.sortedWith(arr_method, new i());
    }

    @Override  // kotlin.reflect.jvm.internal.m
    public String asString() {
        return s0.joinToString$default(this.a, "", "<init>(", ")V", 0, null, kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1.INSTANCE, 24, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u000E\u0010\u0002\u001A\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1.INSTANCE = new kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1();
            }

            public kotlin.reflect.jvm.internal.JvmFunctionSignature.FakeJavaAnnotationConstructor.asString.1() {
                super(1);
            }

            public final CharSequence invoke(Method method0) {
                Class class0 = method0.getReturnType();
                A.checkNotNullExpressionValue(class0, "it.returnType");
                return ReflectClassUtilKt.getDesc(class0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Method)object0));
            }
        }

    }

    public final List getMethods() {
        return this.a;
    }
}

