package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.load.java.components.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;

final class JvmBuiltInsCustomizer.getAdditionalFunctions.fakeJavaClassDescriptor.1 extends Lambda implements a {
    final LazyJavaClassDescriptor $javaAnalogueDescriptor;
    final f $kotlinMutableClassIfContainer;

    public JvmBuiltInsCustomizer.getAdditionalFunctions.fakeJavaClassDescriptor.1(LazyJavaClassDescriptor lazyJavaClassDescriptor0, f f0) {
        this.$javaAnalogueDescriptor = lazyJavaClassDescriptor0;
        this.$kotlinMutableClassIfContainer = f0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final f invoke() {
        A.checkNotNullExpressionValue(h.EMPTY, "EMPTY");
        return this.$javaAnalogueDescriptor.copy$descriptors_jvm(h.EMPTY, this.$kotlinMutableClassIfContainer);
    }
}

