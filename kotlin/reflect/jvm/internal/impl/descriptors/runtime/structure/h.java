package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public final i create(Object object0, kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(object0, "value");
        if(ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(object0.getClass())) {
            return new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s(i0, ((Enum)object0));
        }
        if(object0 instanceof Annotation) {
            return new j(i0, ((Annotation)object0));
        }
        if(object0 instanceof Object[]) {
            return new m(i0, ((Object[])object0));
        }
        return object0 instanceof Class ? new o(i0, ((Class)object0)) : new u(i0, object0);
    }
}

