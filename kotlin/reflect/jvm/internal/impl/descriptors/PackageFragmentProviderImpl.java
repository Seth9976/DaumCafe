package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.s0;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class PackageFragmentProviderImpl implements c0 {
    public final Collection a;

    public PackageFragmentProviderImpl(Collection collection0) {
        A.checkNotNullParameter(collection0, "packageFragments");
        super();
        this.a = collection0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public void collectPackageFragments(d d0, Collection collection0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(collection0, "packageFragments");
        for(Object object0: this.a) {
            if(A.areEqual(((Q)(((Z)object0))).getFqName(), d0)) {
                collection0.add(object0);
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    @f
    public List getPackageFragments(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        List list0 = new ArrayList();
        for(Object object0: this.a) {
            if(A.areEqual(((Q)(((Z)object0))).getFqName(), d0)) {
                list0.add(object0);
            }
        }
        return list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public Collection getSubPackagesOf(d d0, l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(s0.asSequence(this.a), kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1.INSTANCE), new l() {
            final d $fqName;

            {
                this.$fqName = d0;
                super(1);
            }

            public final Boolean invoke(d d0) {
                A.checkNotNullParameter(d0, "it");
                return d0.isRoot() || !A.areEqual(d0.parent(), this.$fqName) ? false : true;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }
        }));

        final class kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1();
            }

            public kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl.getSubPackagesOf.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Z)object0));
            }

            public final d invoke(Z z0) {
                A.checkNotNullParameter(z0, "it");
                return ((Q)z0).getFqName();
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c0
    public boolean isEmpty(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        Iterable iterable0 = this.a;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(A.areEqual(((Q)(((Z)object0))).getFqName(), d0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }
}

