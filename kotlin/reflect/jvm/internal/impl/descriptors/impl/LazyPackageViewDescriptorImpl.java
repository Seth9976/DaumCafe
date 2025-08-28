package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class LazyPackageViewDescriptorImpl extends r implements d0 {
    public final ModuleDescriptorImpl d;
    public final d e;
    public final y f;
    public final y g;
    public final LazyScopeAdapter h;
    public static final z[] i;

    static {
        LazyPackageViewDescriptorImpl.i = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};
    }

    public LazyPackageViewDescriptorImpl(ModuleDescriptorImpl moduleDescriptorImpl0, d d0, E e0) {
        A.checkNotNullParameter(moduleDescriptorImpl0, "module");
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(e0, "storageManager");
        i i0 = d0.shortNameOrSpecial();
        super(kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0);
        this.d = moduleDescriptorImpl0;
        this.e = d0;
        this.f = ((v)e0).createLazyValue(new a() {
            {
                LazyPackageViewDescriptorImpl.this = lazyPackageViewDescriptorImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return b0.packageFragments(LazyPackageViewDescriptorImpl.this.getModule().getPackageFragmentProvider(), LazyPackageViewDescriptorImpl.this.getFqName());
            }
        });
        this.g = ((v)e0).createLazyValue(new a() {
            {
                LazyPackageViewDescriptorImpl.this = lazyPackageViewDescriptorImpl0;
                super(0);
            }

            public final Boolean invoke() {
                return Boolean.valueOf(b0.isEmpty(LazyPackageViewDescriptorImpl.this.getModule().getPackageFragmentProvider(), LazyPackageViewDescriptorImpl.this.getFqName()));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.h = new LazyScopeAdapter(((v)e0), new a() {
            {
                LazyPackageViewDescriptorImpl.this = lazyPackageViewDescriptorImpl0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                if(LazyPackageViewDescriptorImpl.this.isEmpty()) {
                    return n.INSTANCE;
                }
                Iterable iterable0 = LazyPackageViewDescriptorImpl.this.getFragments();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    arrayList0.add(((Z)object0).getMemberScope());
                }
                List list0 = s0.plus(arrayList0, new c0(LazyPackageViewDescriptorImpl.this.getModule(), LazyPackageViewDescriptorImpl.this.getFqName()));
                return c.Companion.create("package view scope for " + LazyPackageViewDescriptorImpl.this.getFqName() + " in " + LazyPackageViewDescriptorImpl.this.getModule().getName(), list0);
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r, kotlin.reflect.jvm.internal.impl.descriptors.d0
    public Object accept(kotlin.reflect.jvm.internal.impl.descriptors.o o0, Object object0) {
        A.checkNotNullParameter(o0, "visitor");
        return o0.visitPackageViewDescriptor(this, object0);
    }

    // 去混淆评级： 低(25)
    @Override
    public boolean equals(Object object0) {
        d0 d00 = object0 instanceof d0 ? ((d0)object0) : null;
        return d00 == null ? false : A.areEqual(this.getFqName(), ((LazyPackageViewDescriptorImpl)d00).getFqName()) && A.areEqual(this.getModule(), ((LazyPackageViewDescriptorImpl)d00).getModule());
    }

    public d0 getContainingDeclaration() {
        if(this.getFqName().isRoot()) {
            return null;
        }
        d d0 = this.getFqName().parent();
        A.checkNotNullExpressionValue(d0, "fqName.parent()");
        return this.getModule().getPackage(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.r, kotlin.reflect.jvm.internal.impl.descriptors.d0
    public m getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public d getFqName() {
        return this.e;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public List getFragments() {
        return (List)D.getValue(this.f, this, LazyPackageViewDescriptorImpl.i[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public o getMemberScope() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public U getModule() {
        return this.getModule();
    }

    public ModuleDescriptorImpl getModule() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.getFqName().hashCode() + this.getModule().hashCode() * 0x1F;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.d0
    public boolean isEmpty() {
        return ((Boolean)D.getValue(this.g, this, LazyPackageViewDescriptorImpl.i[1])).booleanValue();
    }
}

