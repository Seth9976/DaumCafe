package kotlin.reflect.jvm.internal;

import U7.a;
import e8.g;
import j8.b;
import java.util.Collection;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.n;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.z;
import o8.i;

public final class KPackageImpl.Data extends KDeclarationContainerImpl.Data {
    public final N c;
    public final N d;
    public final O e;
    public final O f;
    public final N g;
    public static final z[] h;

    static {
        KPackageImpl.Data.h = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPackageImpl.Data.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPackageImpl.Data.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPackageImpl.Data.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPackageImpl.Data.class), "metadata", "getMetadata()Lkotlin/Triple;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(KPackageImpl.Data.class), "members", "getMembers()Ljava/util/Collection;"))};
    }

    public KPackageImpl.Data(KPackageImpl kPackageImpl0) {
        super(kPackageImpl0);
        this.c = Q.lazySoft(new a() {
            {
                KPackageImpl.this = kPackageImpl0;
                super(0);
            }

            public final g invoke() {
                Class class0 = KPackageImpl.this.getJClass();
                return g.Factory.create(class0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.d = Q.lazySoft(new a() {
            {
                KPackageImpl.Data.this = kPackageImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                g g0 = KPackageImpl.Data.access$getKotlinClass(KPackageImpl.Data.this);
                return g0 != null ? KPackageImpl.Data.this.getModuleData().getPackagePartScopeCache().getPackagePartScope(g0) : n.INSTANCE;
            }
        });
        this.e = Q.lazy(new a(kPackageImpl0) {
            {
                KPackageImpl.Data.this = kPackageImpl$Data0;
                KPackageImpl.this = kPackageImpl0;
                super(0);
            }

            public final Class invoke() {
                String s;
                g g0 = KPackageImpl.Data.access$getKotlinClass(KPackageImpl.Data.this);
                if(g0 == null) {
                    s = null;
                }
                else {
                    b b0 = g0.getClassHeader();
                    s = b0 == null ? null : b0.getMultifileClassName();
                }
                if(s != null && s.length() > 0) {
                    String s1 = kotlin.text.N.replace$default(s, '/', '.', false, 4, null);
                    return KPackageImpl.this.getJClass().getClassLoader().loadClass(s1);
                }
                return null;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.f = Q.lazy(new a() {
            {
                KPackageImpl.Data.this = kPackageImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Triple invoke() {
                g g0 = KPackageImpl.Data.access$getKotlinClass(KPackageImpl.Data.this);
                if(g0 != null) {
                    b b0 = g0.getClassHeader();
                    if(b0 != null) {
                        String[] arr_s = b0.getData();
                        String[] arr_s1 = b0.getStrings();
                        if(arr_s != null && arr_s1 != null) {
                            Pair pair0 = o8.n.readPackageDataFrom(arr_s, arr_s1);
                            return new Triple(((i)pair0.component1()), ((ProtoBuf.Package)pair0.component2()), b0.getMetadataVersion());
                        }
                    }
                }
                return null;
            }
        });
        this.g = Q.lazySoft(new a(this) {
            {
                KPackageImpl.this = kPackageImpl0;
                KPackageImpl.Data.this = kPackageImpl$Data0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                o o0 = KPackageImpl.Data.this.getScope();
                return KPackageImpl.this.b(o0, KDeclarationContainerImpl.MemberBelonginess.DECLARED);
            }
        });
    }

    public static final g access$getKotlinClass(KPackageImpl.Data kPackageImpl$Data0) {
        kPackageImpl$Data0.getClass();
        return (g)kPackageImpl$Data0.c.getValue(kPackageImpl$Data0, KPackageImpl.Data.h[0]);
    }

    public final Collection getMembers() {
        Object object0 = this.g.getValue(this, KPackageImpl.Data.h[4]);
        A.checkNotNullExpressionValue(object0, "<get-members>(...)");
        return (Collection)object0;
    }

    public final Triple getMetadata() {
        return (Triple)this.f.getValue(this, KPackageImpl.Data.h[3]);
    }

    public final Class getMultifileFacade() {
        return (Class)this.e.getValue(this, KPackageImpl.Data.h[2]);
    }

    public final o getScope() {
        Object object0 = this.d.getValue(this, KPackageImpl.Data.h[1]);
        A.checkNotNullExpressionValue(object0, "<get-scope>(...)");
        return (o)object0;
    }
}

