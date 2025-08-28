package kotlin.reflect.jvm.internal.impl.resolve.constants;

import U7.l;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class TypedArrayValue extends b {
    public final L c;

    public TypedArrayValue(List list0, L l0) {
        A.checkNotNullParameter(list0, "value");
        A.checkNotNullParameter(l0, "type");
        super(list0, new l() {
            final L $type;

            {
                this.$type = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U)object0));
            }

            public final L invoke(U u0) {
                A.checkNotNullParameter(u0, "it");
                return this.$type;
            }
        });
        this.c = l0;
    }

    public final L getType() {
        return this.c;
    }
}

