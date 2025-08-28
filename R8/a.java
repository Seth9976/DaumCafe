package r8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class a implements f {
    public final List a;

    public a(List list0) {
        A.checkNotNullParameter(list0, "inner");
        super();
        this.a = list0;
    }

    @Override  // r8.f
    public void generateConstructors(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, List list0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        A.checkNotNullParameter(list0, "result");
        for(Object object0: this.a) {
            ((a)(((f)object0))).generateConstructors(g0, f0, list0);
        }
    }

    @Override  // r8.f
    public void generateMethods(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, i i0, Collection collection0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(collection0, "result");
        for(Object object0: this.a) {
            ((a)(((f)object0))).generateMethods(g0, f0, i0, collection0);
        }
    }

    @Override  // r8.f
    public void generateNestedClass(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, i i0, List list0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(list0, "result");
        for(Object object0: this.a) {
            ((a)(((f)object0))).generateNestedClass(g0, f0, i0, list0);
        }
    }

    @Override  // r8.f
    public void generateStaticFunctions(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0, i i0, Collection collection0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(collection0, "result");
        for(Object object0: this.a) {
            ((a)(((f)object0))).generateStaticFunctions(g0, f0, i0, collection0);
        }
    }

    @Override  // r8.f
    public List getMethodNames(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        List list0 = new ArrayList();
        for(Object object0: this.a) {
            n0.addAll(list0, ((a)(((f)object0))).getMethodNames(g0, f0));
        }
        return list0;
    }

    @Override  // r8.f
    public List getNestedClassNames(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        List list0 = new ArrayList();
        for(Object object0: this.a) {
            n0.addAll(list0, ((a)(((f)object0))).getNestedClassNames(g0, f0));
        }
        return list0;
    }

    @Override  // r8.f
    public List getStaticFunctionNames(g g0, kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(g0, "_context_receiver_0");
        A.checkNotNullParameter(f0, "thisDescriptor");
        List list0 = new ArrayList();
        for(Object object0: this.a) {
            n0.addAll(list0, ((a)(((f)object0))).getStaticFunctionNames(g0, f0));
        }
        return list0;
    }
}

