package kotlin.reflect.jvm.internal;

import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class f extends KDeclarationContainerImpl {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getConstructorDescriptors() {
        throw new KotlinReflectionInternalError("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getFunctions(i i0) {
        A.checkNotNullParameter(i0, "name");
        throw new KotlinReflectionInternalError("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Class getJClass() {
        throw new KotlinReflectionInternalError("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public h0 getLocalProperty(int v) {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getMembers() {
        throw new KotlinReflectionInternalError("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }

    @Override  // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    public Collection getProperties(i i0) {
        A.checkNotNullParameter(i0, "name");
        throw new KotlinReflectionInternalError("Introspecting local functions, lambdas, anonymous functions, local variables and typealiases is not yet fully supported in Kotlin reflection");
    }
}

