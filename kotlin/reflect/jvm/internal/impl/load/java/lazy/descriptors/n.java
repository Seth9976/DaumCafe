package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.utils.e;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class n implements e {
    public static final n INSTANCE;

    static {
        n.INSTANCE = new n();
    }

    public n() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        Collection collection0 = ((f)object0).getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "it.typeConstructor.supertypes");
        return SequencesKt___SequencesKt.asIterable(SequencesKt___SequencesKt.mapNotNull(s0.asSequence(collection0), LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1.INSTANCE));
    }
}

