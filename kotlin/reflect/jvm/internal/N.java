package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.E;

public final class n extends r {
    public final Field a;

    public n(Field field0) {
        A.checkNotNullParameter(field0, "field");
        super(null);
        this.a = field0;
    }

    @Override  // kotlin.reflect.jvm.internal.r
    public String asString() {
        String s = this.a.getName();
        A.checkNotNullExpressionValue(s, "field.name");
        Class class0 = this.a.getType();
        A.checkNotNullExpressionValue(class0, "field.type");
        return E.getterName(s) + "()" + ReflectClassUtilKt.getDesc(class0);
    }

    public final Field getField() {
        return this.a;
    }
}

