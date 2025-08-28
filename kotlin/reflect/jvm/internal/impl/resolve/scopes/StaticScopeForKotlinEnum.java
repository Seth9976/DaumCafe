package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.a;
import U7.l;
import g8.b;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.e;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public final class StaticScopeForKotlinEnum extends p {
    public final f a;
    public final y b;
    public final y c;
    public static final z[] d;

    static {
        StaticScopeForKotlinEnum.d = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(StaticScopeForKotlinEnum.class), "properties", "getProperties()Ljava/util/List;"))};
    }

    public StaticScopeForKotlinEnum(E e0, f f0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(f0, "containingClass");
        super();
        this.a = f0;
        f0.getKind();
        this.b = ((v)e0).createLazyValue(new a() {
            {
                StaticScopeForKotlinEnum.this = staticScopeForKotlinEnum0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return h0.listOf(new m0[]{e.createEnumValueOfMethod(StaticScopeForKotlinEnum.access$getContainingClass$p(StaticScopeForKotlinEnum.this)), e.createEnumValuesMethod(StaticScopeForKotlinEnum.access$getContainingClass$p(StaticScopeForKotlinEnum.this))});
            }
        });
        this.c = ((v)e0).createLazyValue(new a() {
            {
                StaticScopeForKotlinEnum.this = staticScopeForKotlinEnum0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return h0.listOfNotNull(e.createEnumEntriesProperty(StaticScopeForKotlinEnum.access$getContainingClass$p(StaticScopeForKotlinEnum.this)));
            }
        });
    }

    public static final f access$getContainingClass$p(StaticScopeForKotlinEnum staticScopeForKotlinEnum0) {
        return staticScopeForKotlinEnum0.a;
    }

    public Void getContributedClassifier(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public h getContributedClassifier(i i0, b b0) {
        return (h)this.getContributedClassifier(i0, b0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        return this.getContributedDescriptors(i0, l0);
    }

    public List getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        A.checkNotNullParameter(i0, "kindFilter");
        A.checkNotNullParameter(l0, "nameFilter");
        return s0.plus(((List)D.getValue(this.b, this, StaticScopeForKotlinEnum.d[0])), ((List)D.getValue(this.c, this, StaticScopeForKotlinEnum.d[1])));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedFunctions(i i0, b b0) {
        return this.getContributedFunctions(i0, b0);
    }

    public kotlin.reflect.jvm.internal.impl.utils.p getContributedFunctions(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        Iterable iterable0 = (List)D.getValue(this.b, this, StaticScopeForKotlinEnum.d[0]);
        kotlin.reflect.jvm.internal.impl.utils.p p0 = new kotlin.reflect.jvm.internal.impl.utils.p();
        for(Object object0: iterable0) {
            if(A.areEqual(((r)(((m0)object0))).getName(), i0)) {
                p0.add(object0);
            }
        }
        return p0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedVariables(i i0, b b0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(b0, "location");
        Iterable iterable0 = (List)D.getValue(this.c, this, StaticScopeForKotlinEnum.d[1]);
        Collection collection0 = new kotlin.reflect.jvm.internal.impl.utils.p();
        for(Object object0: iterable0) {
            if(A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.h0)object0).getName(), i0)) {
                collection0.add(object0);
            }
        }
        return collection0;
    }
}

