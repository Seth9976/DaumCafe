package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.f;

public final class a implements d {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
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
        f f0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(h0);
        A.checkNotNullExpressionValue(f0, "getFqName(classifier)");
        return i0.renderFqName(f0);
    }
}

