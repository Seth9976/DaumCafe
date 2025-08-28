package kotlin.reflect.jvm.internal.impl.types.checker;

import U7.a;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.Lambda;

final class TypeIntersector.intersectTypesWithoutIntersectionType.errorMessage.1 extends Lambda implements a {
    final Set $inputTypes;

    public TypeIntersector.intersectTypesWithoutIntersectionType.errorMessage.1(Set set0) {
        this.$inputTypes = set0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final String invoke() {
        return "This collections cannot be empty! input types: " + s0.joinToString$default(this.$inputTypes, null, null, null, 0, null, null, 0x3F, null);
    }
}

