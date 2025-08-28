package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.i;

final class MemberScope.Companion.ALL_NAME_FILTER.1 extends Lambda implements l {
    public static final MemberScope.Companion.ALL_NAME_FILTER.1 INSTANCE;

    static {
        MemberScope.Companion.ALL_NAME_FILTER.1.INSTANCE = new MemberScope.Companion.ALL_NAME_FILTER.1();
    }

    public MemberScope.Companion.ALL_NAME_FILTER.1() {
        super(1);
    }

    public final Boolean invoke(i i0) {
        A.checkNotNullParameter(i0, "it");
        return true;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }
}

