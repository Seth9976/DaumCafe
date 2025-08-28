package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class c implements d {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static String a(h h0) {
        String s1;
        i i0 = h0.getName();
        A.checkNotNullExpressionValue(i0, "descriptor.name");
        String s = s.render(i0);
        if(h0 instanceof v0) {
            return s;
        }
        m m0 = h0.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "descriptor.containingDeclaration");
        if(m0 instanceof f) {
            s1 = c.a(((h)m0));
            return s1 == null || A.areEqual(s1, "") ? s : s1 + '.' + s;
        }
        if(m0 instanceof Z) {
            kotlin.reflect.jvm.internal.impl.name.f f0 = ((Q)(((Z)m0))).getFqName().toUnsafe();
            A.checkNotNullExpressionValue(f0, "descriptor.fqName.toUnsafe()");
            s1 = s.render(f0);
            return s1 == null || A.areEqual(s1, "") ? s : s1 + '.' + s;
        }
        return s;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.d
    public String renderClassifier(h h0, kotlin.reflect.jvm.internal.impl.renderer.i i0) {
        A.checkNotNullParameter(h0, "classifier");
        A.checkNotNullParameter(i0, "renderer");
        return c.a(h0);
    }
}

