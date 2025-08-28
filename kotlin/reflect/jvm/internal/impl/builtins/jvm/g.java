package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class g {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final f convertMutableToReadOnly(f f0) {
        A.checkNotNullParameter(f0, "mutable");
        kotlin.reflect.jvm.internal.impl.name.f f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0);
        d d0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.mutableToReadOnly(f1);
        if(d0 == null) {
            throw new IllegalArgumentException("Given class " + f0 + " is not a mutable collection");
        }
        f f2 = DescriptorUtilsKt.getBuiltIns(f0).getBuiltInClassByFqName(d0);
        A.checkNotNullExpressionValue(f2, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
        return f2;
    }

    public final f convertReadOnlyToMutable(f f0) {
        A.checkNotNullParameter(f0, "readOnly");
        kotlin.reflect.jvm.internal.impl.name.f f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0);
        d d0 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.readOnlyToMutable(f1);
        if(d0 == null) {
            throw new IllegalArgumentException("Given class " + f0 + " is not a read-only collection");
        }
        f f2 = DescriptorUtilsKt.getBuiltIns(f0).getBuiltInClassByFqName(d0);
        A.checkNotNullExpressionValue(f2, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
        return f2;
    }

    public final boolean isMutable(f f0) {
        A.checkNotNullParameter(f0, "mutable");
        kotlin.reflect.jvm.internal.impl.name.f f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0);
        return kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.isMutable(f1);
    }

    public final boolean isReadOnly(f f0) {
        A.checkNotNullParameter(f0, "readOnly");
        kotlin.reflect.jvm.internal.impl.name.f f1 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(f0);
        return kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.isReadOnly(f1);
    }

    public final f mapJavaToKotlin(d d0, n n0, Integer integer0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(n0, "builtIns");
        c c0 = integer0 == null || !A.areEqual(d0, kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.getFUNCTION_N_FQ_NAME()) ? kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.mapJavaToKotlin(d0) : s.getFunctionClassId(((int)integer0));
        return c0 == null ? null : n0.getBuiltInClassByFqName(c0.asSingleFqName());
    }

    public static f mapJavaToKotlin$default(g g0, d d0, n n0, Integer integer0, int v, Object object0) {
        if((v & 4) != 0) {
            integer0 = null;
        }
        return g0.mapJavaToKotlin(d0, n0, integer0);
    }

    public final Collection mapPlatformClass(d d0, n n0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(n0, "builtIns");
        f f0 = g.mapJavaToKotlin$default(this, d0, n0, null, 4, null);
        if(f0 == null) {
            return T0.emptySet();
        }
        kotlin.reflect.jvm.internal.impl.name.f f1 = DescriptorUtilsKt.getFqNameUnsafe(f0);
        d d1 = kotlin.reflect.jvm.internal.impl.builtins.jvm.f.INSTANCE.readOnlyToMutable(f1);
        if(d1 == null) {
            return S0.setOf(f0);
        }
        f f2 = n0.getBuiltInClassByFqName(d1);
        A.checkNotNullExpressionValue(f2, "builtIns.getBuiltInClass…otlinMutableAnalogFqName)");
        return h0.listOf(new f[]{f0, f2});
    }
}

