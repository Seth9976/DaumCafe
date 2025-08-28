package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.a;
import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;
import kotlin.reflect.z;

public final class ScopesHolderForClass {
    public static final l0 Companion;
    public final f a;
    public final l b;
    public final k c;
    public final y d;
    public static final z[] e;

    static {
        ScopesHolderForClass.e = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(ScopesHolderForClass.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
        ScopesHolderForClass.Companion = new l0(null);
    }

    public ScopesHolderForClass(f f0, E e0, l l0, k k0, s s0) {
        super();
        this.a = f0;
        this.b = l0;
        this.c = k0;
        this.d = ((v)e0).createLazyValue(new ScopesHolderForClass.scopeForOwnerModule.2(this));
    }

    public static final k access$getKotlinTypeRefinerForOwnerModule$p(ScopesHolderForClass scopesHolderForClass0) {
        return scopesHolderForClass0.c;
    }

    public final o getScope(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        f f0 = this.a;
        boolean z = k0.isRefinementNeededForModule(DescriptorUtilsKt.getModule(f0));
        y y0 = this.d;
        z[] arr_z = ScopesHolderForClass.e;
        if(!z) {
            return (o)D.getValue(y0, this, arr_z[0]);
        }
        x0 x00 = f0.getTypeConstructor();
        A.checkNotNullExpressionValue(x00, "classDescriptor.typeConstructor");
        return k0.isRefinementNeededForTypeConstructor(x00) ? k0.getOrPutScopeForClass(f0, new a(k0) {
            final k $kotlinTypeRefiner;

            {
                ScopesHolderForClass.this = scopesHolderForClass0;
                this.$kotlinTypeRefiner = k0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                return (o)ScopesHolderForClass.this.b.invoke(this.$kotlinTypeRefiner);
            }
        }) : ((o)D.getValue(y0, this, arr_z[0]));
    }
}

