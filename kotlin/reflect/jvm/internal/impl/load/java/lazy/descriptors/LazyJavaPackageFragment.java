package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.a;
import i8.u;
import j8.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.e;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.load.kotlin.M;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.load.kotlin.U;
import kotlin.reflect.jvm.internal.impl.load.kotlin.a0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.b0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.utils.j;
import kotlin.reflect.z;
import kotlin.t;
import o8.h;
import r8.d;

public final class LazyJavaPackageFragment extends Q {
    public final y h;
    public final g i;
    public final h j;
    public final kotlin.reflect.jvm.internal.impl.storage.y k;
    public final JvmPackageScope l;
    public final kotlin.reflect.jvm.internal.impl.storage.y m;
    public final i n;
    public static final z[] o;

    static {
        LazyJavaPackageFragment.o = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(LazyJavaPackageFragment.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};
    }

    public LazyJavaPackageFragment(g g0, u u0) {
        A.checkNotNullParameter(g0, "outerContext");
        A.checkNotNullParameter(u0, "jPackage");
        super(g0.getModule(), ((y)u0).getFqName());
        this.h = (y)u0;
        g g1 = ContextKt.childForClassOrPackage$default(g0, this, null, 0, 6, null);
        this.i = g1;
        this.j = j.jvmMetadataVersionOrDefault(g0.getComponents().getDeserializedDescriptorResolver().getComponents().getConfiguration());
        this.k = ((v)g1.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaPackageFragment.this = lazyJavaPackageFragment0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                b0 b00 = LazyJavaPackageFragment.access$getC$p(LazyJavaPackageFragment.this).getComponents().getPackagePartProvider();
                String s = LazyJavaPackageFragment.this.getFqName().asString();
                A.checkNotNullExpressionValue(s, "fqName.asString()");
                Iterable iterable0 = ((a0)b00).findPackageParts(s);
                LazyJavaPackageFragment lazyJavaPackageFragment0 = LazyJavaPackageFragment.this;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: iterable0) {
                    c c0 = c.topLevel(d.byInternalName(((String)object0)).getFqNameForTopLevelClassMaybeWithDollars());
                    A.checkNotNullExpressionValue(c0, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    T t0 = M.findKotlinClass(LazyJavaPackageFragment.access$getC$p(lazyJavaPackageFragment0).getComponents().getKotlinClassFinder(), c0, LazyJavaPackageFragment.access$getJvmMetadataVersion$p(lazyJavaPackageFragment0));
                    Pair pair0 = t0 == null ? null : t.to(((String)object0), t0);
                    if(pair0 != null) {
                        arrayList0.add(pair0);
                    }
                }
                return G0.toMap(arrayList0);
            }
        });
        this.l = new JvmPackageScope(g1, ((y)u0), this);
        this.m = ((v)g1.getStorageManager()).createRecursionTolerantLazyValue(new a() {
            {
                LazyJavaPackageFragment.this = lazyJavaPackageFragment0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                Iterable iterable0 = ((y)LazyJavaPackageFragment.access$getJPackage$p(LazyJavaPackageFragment.this)).getSubPackages();
                List list0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object0: iterable0) {
                    list0.add(((y)(((u)object0))).getFqName());
                }
                return list0;
            }
        }, h0.emptyList());
        this.n = g1.getComponents().getJavaTypeEnhancementState().getDisabledDefaultAnnotations() ? i.Companion.getEMPTY() : e.resolveAnnotations(g1, ((y)u0));
        ((v)g1.getStorageManager()).createLazyValue(new a() {
            {
                LazyJavaPackageFragment.this = lazyJavaPackageFragment0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final HashMap invoke() {
                HashMap hashMap0 = new HashMap();
                for(Object object0: LazyJavaPackageFragment.this.getBinaryClasses$descriptors_jvm().entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    T t0 = (T)((Map.Entry)object0).getValue();
                    d d0 = d.byInternalName(s);
                    A.checkNotNullExpressionValue(d0, "byInternalName(partInternalName)");
                    b b0 = ((e8.g)t0).getClassHeader();
                    switch(f.$EnumSwitchMapping$0[b0.getKind().ordinal()]) {
                        case 1: {
                            String s1 = b0.getMultifileClassName();
                            if(s1 == null) {
                                continue;
                            }
                            d d1 = d.byInternalName(s1);
                            A.checkNotNullExpressionValue(d1, "byInternalName(header.mu…: continue@kotlinClasses)");
                            hashMap0.put(d0, d1);
                            break;
                        }
                        case 2: {
                            hashMap0.put(d0, d0);
                        }
                    }
                }
                return hashMap0;
            }
        });
    }

    public static final g access$getC$p(LazyJavaPackageFragment lazyJavaPackageFragment0) {
        return lazyJavaPackageFragment0.i;
    }

    public static final u access$getJPackage$p(LazyJavaPackageFragment lazyJavaPackageFragment0) {
        return lazyJavaPackageFragment0.h;
    }

    public static final h access$getJvmMetadataVersion$p(LazyJavaPackageFragment lazyJavaPackageFragment0) {
        return lazyJavaPackageFragment0.j;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.f findClassifierByJavaClass$descriptors_jvm(i8.g g0) {
        A.checkNotNullParameter(g0, "jClass");
        return this.l.getJavaScope$descriptors_jvm().findClassifierByJavaClass$descriptors_jvm(g0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z, kotlin.reflect.jvm.internal.impl.descriptors.n, kotlin.reflect.jvm.internal.impl.descriptors.annotations.b, kotlin.reflect.jvm.internal.impl.descriptors.m
    public i getAnnotations() {
        return this.n;
    }

    public final Map getBinaryClasses$descriptors_jvm() {
        return (Map)D.getValue(this.k, this, LazyJavaPackageFragment.o[0]);
    }

    public JvmPackageScope getMemberScope() {
        return this.l;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public o getMemberScope() {
        return this.getMemberScope();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public o0 getSource() {
        return new U(this);
    }

    public final List getSubPackageFqNames$descriptors_jvm() {
        return (List)this.m.invoke();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public String toString() {
        return "Lazy Java package fragment: " + this.getFqName() + " of module " + this.i.getComponents().getModule();
    }
}

