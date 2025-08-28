package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.m;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class s extends i implements m {
    public final Enum b;

    public s(kotlin.reflect.jvm.internal.impl.name.i i0, Enum enum0) {
        A.checkNotNullParameter(enum0, "value");
        super(i0, null);
        this.b = enum0;
    }

    @Override  // i8.m
    public kotlin.reflect.jvm.internal.impl.name.i getEntryName() {
        return kotlin.reflect.jvm.internal.impl.name.i.identifier(this.b.name());
    }

    @Override  // i8.m
    public c getEnumClassId() {
        Class class0 = this.b.getClass();
        if(!class0.isEnum()) {
            class0 = class0.getEnclosingClass();
        }
        A.checkNotNullExpressionValue(class0, "enumClass");
        return ReflectClassUtilKt.getClassId(class0);
    }
}

