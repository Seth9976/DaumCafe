package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Y;
import kotlin.reflect.jvm.internal.impl.utils.c;

public final class o extends c {
    public final String a;
    public final Ref.ObjectRef b;

    public o(String s, Ref.ObjectRef ref$ObjectRef0) {
        this.a = s;
        this.b = ref$ObjectRef0;
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public boolean beforeChildren(Object object0) {
        return this.beforeChildren(((f)object0));
    }

    public boolean beforeChildren(f f0) {
        A.checkNotNullParameter(f0, "javaClassDescriptor");
        String s = Y.signature(SignatureBuildingComponents.INSTANCE, f0, this.a);
        r r0 = r.INSTANCE;
        boolean z = r0.getHIDDEN_METHOD_SIGNATURES().contains(s);
        Ref.ObjectRef ref$ObjectRef0 = this.b;
        if(z) {
            ref$ObjectRef0.element = JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN;
            return ref$ObjectRef0.element == null;
        }
        if(r0.getVISIBLE_METHOD_SIGNATURES().contains(s)) {
            ref$ObjectRef0.element = JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE;
            return ref$ObjectRef0.element == null;
        }
        if(r0.getDROP_LIST_METHOD_SIGNATURES().contains(s)) {
            ref$ObjectRef0.element = JvmBuiltInsCustomizer.JDKMemberStatus.DROP;
        }
        return ref$ObjectRef0.element == null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.c
    public Object result() {
        return this.result();
    }

    public JvmBuiltInsCustomizer.JDKMemberStatus result() {
        JvmBuiltInsCustomizer.JDKMemberStatus jvmBuiltInsCustomizer$JDKMemberStatus0 = (JvmBuiltInsCustomizer.JDKMemberStatus)this.b.element;
        return jvmBuiltInsCustomizer$JDKMemberStatus0 == null ? JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED : jvmBuiltInsCustomizer$JDKMemberStatus0;
    }
}

