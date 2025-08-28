package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;

public final class TypeIntersectionScope extends a {
    public static final t Companion;
    public final o a;

    static {
        TypeIntersectionScope.Companion = new t(null);
    }

    public TypeIntersectionScope(String s, o o0, s s1) {
        super();
        this.a = o0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.a
    public final o a() {
        return this.a;
    }

    public static final o create(String s, Collection collection0) {
        return TypeIntersectionScope.Companion.create(s, collection0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.a
    public Collection getContributedDescriptors(i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        Iterable iterable0 = super.getContributedDescriptors(i0, l0);
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: iterable0) {
            if(((m)object0) instanceof b) {
                arrayList0.add(object0);
            }
            else {
                arrayList1.add(object0);
            }
        }
        Pair pair0 = new Pair(arrayList0, arrayList1);
        List list0 = (List)pair0.component1();
        A.checkNotNull(list0, "null cannot be cast to non-null type kotlin.collections.Collection<org.jetbrains.kotlin.descriptors.CallableDescriptor>");
        return s0.plus(OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(list0, kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2.INSTANCE), ((List)pair0.component2()));

        final class kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedDescriptors.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }

            public final b invoke(b b0) {
                A.checkNotNullParameter(b0, "$this$selectMostSpecificInEachOverridableGroup");
                return b0;
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.a
    public Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedFunctions(i0, b0), kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedFunctions.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m0)object0));
            }

            public final b invoke(m0 m00) {
                A.checkNotNullParameter(m00, "$this$selectMostSpecificInEachOverridableGroup");
                return m00;
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.a
    public Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i i0, g8.b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedVariables(i0, b0), kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope.getContributedVariables.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((h0)object0));
            }

            public final b invoke(h0 h00) {
                A.checkNotNullParameter(h00, "$this$selectMostSpecificInEachOverridableGroup");
                return h00;
            }
        }

    }
}

