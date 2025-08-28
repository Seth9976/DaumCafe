package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

final class KotlinTypeFactory.EMPTY_REFINED_TYPE_FACTORY.1 extends Lambda implements l {
    public static final KotlinTypeFactory.EMPTY_REFINED_TYPE_FACTORY.1 INSTANCE;

    static {
        KotlinTypeFactory.EMPTY_REFINED_TYPE_FACTORY.1.INSTANCE = new KotlinTypeFactory.EMPTY_REFINED_TYPE_FACTORY.1();
    }

    public KotlinTypeFactory.EMPTY_REFINED_TYPE_FACTORY.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    public final Void invoke(k k0) {
        A.checkNotNullParameter(k0, "<anonymous parameter 0>");
        return null;
    }
}

