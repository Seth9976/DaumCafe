package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.collections.o0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public final class b implements d {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.d
    public String renderClassifier(h h0, i i0) {
        A.checkNotNullParameter(h0, "classifier");
        A.checkNotNullParameter(i0, "renderer");
        if(h0 instanceof v0) {
            kotlin.reflect.jvm.internal.impl.name.i i1 = ((v0)h0).getName();
            A.checkNotNullExpressionValue(i1, "classifier.name");
            return i0.renderName(i1, false);
        }
        ArrayList arrayList0 = new ArrayList();
        do {
            arrayList0.add(h0.getName());
            h0 = h0.getContainingDeclaration();
        }
        while(h0 instanceof f);
        return s.renderFqName(o0.asReversedMutable(arrayList0));
    }
}

