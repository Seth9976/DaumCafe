package v8;

import U7.l;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.g;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;

public final class d implements U {
    public static final d INSTANCE;
    public static final i b;
    public static final List c;
    public static final g d;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        i i0 = i.special(ErrorEntity.ERROR_MODULE.getDebugText());
        A.checkNotNullExpressionValue(i0, "special(ErrorEntity.ERROR_MODULE.debugText)");
        d.b = i0;
        d.c = h0.emptyList();
        d.d = g.Companion.getInstance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public Object accept(o o0, Object object0) {
        A.checkNotNullParameter(o0, "visitor");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations() {
        return kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public n getBuiltIns() {
        return d.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public Object getCapability(S s0) {
        A.checkNotNullParameter(s0, "capability");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public m getContainingDeclaration() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public List getExpectedByModules() {
        return d.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public i getName() {
        return this.getStableName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public m getOriginal() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public d0 getPackage(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    public i getStableName() {
        return d.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public Collection getSubPackagesOf(kotlin.reflect.jvm.internal.impl.name.d d0, l l0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(l0, "nameFilter");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.U
    public boolean shouldSeeInternalsOf(U u0) {
        A.checkNotNullParameter(u0, "targetModule");
        return false;
    }
}

