package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import U7.l;
import java.util.Collection;
import java.util.List;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.s;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.utils.a;

public abstract class AbstractDeserializedPackageFragmentProvider implements c0 {
    public final E a;
    public final y b;
    public final U c;
    public n d;
    public final x e;

    public AbstractDeserializedPackageFragmentProvider(E e0, y y0, U u0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(y0, "finder");
        A.checkNotNullParameter(u0, "moduleDescriptor");
        super();
        this.a = e0;
        this.b = y0;
        this.c = u0;
        this.e = ((v)e0).createMemoizedFunctionWithNullableValues(new l() {
            {
                AbstractDeserializedPackageFragmentProvider.this = abstractDeserializedPackageFragmentProvider0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Z invoke(d d0) {
                A.checkNotNullParameter(d0, "fqName");
                Z z0 = AbstractDeserializedPackageFragmentProvider.this.a(d0);
                n n0 = null;
                if(z0 != null) {
                    n n1 = AbstractDeserializedPackageFragmentProvider.this.d;
                    if(n1 == null) {
                        A.throwUninitializedPropertyAccessException("components");
                    }
                    else {
                        n0 = n1;
                    }
                    ((DeserializedPackageFragmentImpl)z0).initialize(n0);
                    return z0;
                }
                return null;
            }
        });
    }

    public abstract c a(d arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public void collectPackageFragments(d d0, Collection collection0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(collection0, "packageFragments");
        a.addIfNotNull(collection0, this.e.invoke(d0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    @f
    public List getPackageFragments(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return h0.listOfNotNull(this.e.invoke(d0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public Collection getSubPackagesOf(d d0, l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public boolean isEmpty(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return ((s)this.e).isComputed(d0) ? ((Z)this.e.invoke(d0)) == null : this.a(d0) == null;
    }
}

