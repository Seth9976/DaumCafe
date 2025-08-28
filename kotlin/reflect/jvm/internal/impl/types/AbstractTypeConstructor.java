package kotlin.reflect.jvm.internal.impl.types;

import U7.a;
import U7.l;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public abstract class AbstractTypeConstructor extends o {
    public final y b;

    public AbstractTypeConstructor(E e0) {
        A.checkNotNullParameter(e0, "storageManager");
        super();
        kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.1 abstractTypeConstructor$supertypes$10 = new a() {
            {
                AbstractTypeConstructor.this = abstractTypeConstructor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final i invoke() {
                return new i(AbstractTypeConstructor.this.b());
            }
        };
        kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3 abstractTypeConstructor$supertypes$30 = new l() {
            {
                AbstractTypeConstructor.this = abstractTypeConstructor0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((i)object0));
                return L.INSTANCE;
            }

            public final void invoke(i i0) {
                A.checkNotNullParameter(i0, "supertypes");
                t0 t00 = AbstractTypeConstructor.this.e();
                kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.resultWithoutCycles.1 abstractTypeConstructor$supertypes$3$resultWithoutCycles$10 = new l() {
                    {
                        AbstractTypeConstructor.this = abstractTypeConstructor0;
                        super(1);
                    }

                    public final Iterable invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "it");
                        return AbstractTypeConstructor.access$computeNeighbours(AbstractTypeConstructor.this, x00, false);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((x0)object0));
                    }
                };
                kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.resultWithoutCycles.2 abstractTypeConstructor$supertypes$3$resultWithoutCycles$20 = new l() {
                    {
                        AbstractTypeConstructor.this = abstractTypeConstructor0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((kotlin.reflect.jvm.internal.impl.types.L)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(kotlin.reflect.jvm.internal.impl.types.L l0) {
                        A.checkNotNullParameter(l0, "it");
                        AbstractTypeConstructor.this.g(l0);
                    }
                };
                Collection collection0 = ((s0)t00).findLoopsInSupertypesAndDisconnect(AbstractTypeConstructor.this, i0.getAllSupertypes(), abstractTypeConstructor$supertypes$3$resultWithoutCycles$10, abstractTypeConstructor$supertypes$3$resultWithoutCycles$20);
                List list0 = null;
                if(collection0.isEmpty()) {
                    kotlin.reflect.jvm.internal.impl.types.L l0 = AbstractTypeConstructor.this.c();
                    List list1 = l0 == null ? null : f0.listOf(l0);
                    if(list1 == null) {
                        list1 = h0.emptyList();
                    }
                    collection0 = list1;
                }
                AbstractTypeConstructor.this.getClass();
                AbstractTypeConstructor abstractTypeConstructor0 = AbstractTypeConstructor.this;
                if(collection0 instanceof List) {
                    list0 = (List)collection0;
                }
                if(list0 == null) {
                    list0 = kotlin.collections.s0.toList(collection0);
                }
                i0.setSupertypesWithoutCycles(abstractTypeConstructor0.f(list0));

                final class kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.2 extends Lambda implements l {
                    public kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.2(AbstractTypeConstructor abstractTypeConstructor0) {
                        AbstractTypeConstructor.this = abstractTypeConstructor0;
                        super(1);
                    }

                    public final Iterable invoke(x0 x00) {
                        A.checkNotNullParameter(x00, "it");
                        return AbstractTypeConstructor.access$computeNeighbours(AbstractTypeConstructor.this, x00, true);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((x0)object0));
                    }
                }


                final class kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.3 extends Lambda implements l {
                    public kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.3.3(AbstractTypeConstructor abstractTypeConstructor0) {
                        AbstractTypeConstructor.this = abstractTypeConstructor0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((kotlin.reflect.jvm.internal.impl.types.L)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(kotlin.reflect.jvm.internal.impl.types.L l0) {
                        A.checkNotNullParameter(l0, "it");
                        AbstractTypeConstructor.this.getClass();
                        A.checkNotNullParameter(l0, "type");
                    }
                }

            }
        };
        this.b = ((v)e0).createLazyValueWithPostCompute(abstractTypeConstructor$supertypes$10, kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2.INSTANCE, abstractTypeConstructor$supertypes$30);

        final class kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2();
            }

            public kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor.supertypes.2() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Boolean)object0).booleanValue());
            }

            public final i invoke(boolean z) {
                return new i(f0.listOf(v8.i.INSTANCE.getErrorTypeForLoopInSupertypes()));
            }
        }

    }

    public static final Collection access$computeNeighbours(AbstractTypeConstructor abstractTypeConstructor0, x0 x00, boolean z) {
        abstractTypeConstructor0.getClass();
        AbstractTypeConstructor abstractTypeConstructor1 = x00 instanceof AbstractTypeConstructor ? ((AbstractTypeConstructor)x00) : null;
        if(abstractTypeConstructor1 != null) {
            List list0 = kotlin.collections.s0.plus(((i)abstractTypeConstructor1.b.invoke()).getAllSupertypes(), abstractTypeConstructor1.d(z));
            if(list0 != null) {
                return list0;
            }
        }
        Collection collection0 = x00.getSupertypes();
        A.checkNotNullExpressionValue(collection0, "supertypes");
        return collection0;
    }

    public abstract Collection b();

    public kotlin.reflect.jvm.internal.impl.types.L c() {
        return null;
    }

    public Collection d(boolean z) {
        return h0.emptyList();
    }

    public abstract t0 e();

    public List f(List list0) {
        A.checkNotNullParameter(list0, "supertypes");
        return list0;
    }

    public void g(kotlin.reflect.jvm.internal.impl.types.L l0) {
        A.checkNotNullParameter(l0, "type");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public abstract n getBuiltIns();

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public abstract List getParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public Collection getSupertypes() {
        return this.getSupertypes();
    }

    public List getSupertypes() {
        return ((i)this.b.invoke()).getSupertypesWithoutCycles();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public abstract boolean isDenotable();

    @Override  // kotlin.reflect.jvm.internal.impl.types.o
    public x0 refine(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        return new AbstractTypeConstructor.ModuleViewTypeConstructor(this, k0);
    }
}

