package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class O implements N {
    public final List a;
    public final Set b;
    public final List c;

    public O(List list0, Set set0, List list1, Set set1) {
        A.checkNotNullParameter(list0, "allDependencies");
        A.checkNotNullParameter(set0, "modulesWhoseInternalsAreVisible");
        A.checkNotNullParameter(list1, "directExpectedByDependencies");
        A.checkNotNullParameter(set1, "allExpectedByDependencies");
        super();
        this.a = list0;
        this.b = set0;
        this.c = list1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.N
    public List getAllDependencies() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.N
    public List getDirectExpectedByDependencies() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.N
    public Set getModulesWhoseInternalsAreVisible() {
        return this.b;
    }
}

