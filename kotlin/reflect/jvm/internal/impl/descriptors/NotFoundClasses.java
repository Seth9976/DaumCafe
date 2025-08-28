package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.u;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;

public final class NotFoundClasses {
    public final E a;
    public final U b;
    public final w c;
    public final w d;

    public NotFoundClasses(E e0, U u0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        super();
        this.a = e0;
        this.b = u0;
        this.c = ((v)e0).createMemoizedFunction(new l() {
            {
                NotFoundClasses.this = notFoundClasses0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Z invoke(d d0) {
                A.checkNotNullParameter(d0, "fqName");
                return new u(NotFoundClasses.access$getModule$p(NotFoundClasses.this), d0);
            }
        });
        this.d = ((v)e0).createMemoizedFunction(new l() {
            {
                NotFoundClasses.this = notFoundClasses0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((X)object0));
            }

            public final f invoke(X x0) {
                g g0;
                A.checkNotNullParameter(x0, "<name for destructuring parameter 0>");
                c c0 = x0.component1();
                List list0 = x0.component2();
                if(c0.isLocal()) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c0);
                }
                c c1 = c0.getOuterClassId();
                if(c1 == null) {
                label_9:
                    d d0 = c0.getPackageFqName();
                    A.checkNotNullExpressionValue(d0, "classId.packageFqName");
                    g0 = (g)((t)NotFoundClasses.access$getPackageFragments$p(NotFoundClasses.this)).invoke(d0);
                }
                else {
                    List list1 = s0.drop(list0, 1);
                    g0 = NotFoundClasses.this.getClass(c1, list1);
                    if(g0 == null) {
                        goto label_9;
                    }
                }
                boolean z = c0.isNestedClass();
                E e0 = NotFoundClasses.access$getStorageManager$p(NotFoundClasses.this);
                i i0 = c0.getShortClassName();
                A.checkNotNullExpressionValue(i0, "classId.shortClassName");
                Integer integer0 = (Integer)s0.firstOrNull(list0);
                return integer0 == null ? new Y(e0, g0, i0, z, 0) : new Y(e0, g0, i0, z, ((int)integer0));
            }
        });
    }

    public static final U access$getModule$p(NotFoundClasses notFoundClasses0) {
        return notFoundClasses0.b;
    }

    public static final w access$getPackageFragments$p(NotFoundClasses notFoundClasses0) {
        return notFoundClasses0.c;
    }

    public static final E access$getStorageManager$p(NotFoundClasses notFoundClasses0) {
        return notFoundClasses0.a;
    }

    public final f getClass(c c0, List list0) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(list0, "typeParametersCount");
        X x0 = new X(c0, list0);
        return (f)((t)this.d).invoke(x0);
    }
}

