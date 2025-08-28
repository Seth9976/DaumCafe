package kotlin.reflect.jvm.internal.impl.utils;

import java.util.HashSet;
import java.util.Set;

public final class h implements g {
    public final Set a;

    public h() {
        this(new HashSet());
    }

    public h(Set set0) {
        if(set0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'visited\' of kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet.<init> must not be null");
        }
        super();
        this.a = set0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.g
    public boolean checkAndMarkVisited(Object object0) {
        return this.a.add(object0);
    }
}

