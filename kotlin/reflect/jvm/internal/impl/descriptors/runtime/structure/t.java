package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.n;
import i8.x;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import kotlin.jvm.internal.A;

public final class t extends v implements n {
    public final Field a;

    public t(Field field0) {
        A.checkNotNullParameter(field0, "member");
        super();
        this.a = field0;
    }

    @Override  // i8.n
    public boolean getHasConstantNotNullInitializer() {
        return false;
    }

    public Field getMember() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v
    public Member getMember() {
        return this.getMember();
    }

    @Override  // i8.n
    public x getType() {
        return this.getType();
    }

    public C getType() {
        Type type0 = this.getMember().getGenericType();
        A.checkNotNullExpressionValue(type0, "member.genericType");
        return C.Factory.create(type0);
    }

    @Override  // i8.n
    public boolean isEnumEntry() {
        return this.getMember().isEnumConstant();
    }
}

