package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;

public final class g implements h {
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.h
    public void appendAfterValueParameter(z0 z00, int v, int v1, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(z00, "parameter");
        A.checkNotNullParameter(stringBuilder0, "builder");
        if(v != v1 - 1) {
            stringBuilder0.append(", ");
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.h
    public void appendAfterValueParameters(int v, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(stringBuilder0, "builder");
        stringBuilder0.append(")");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.h
    public void appendBeforeValueParameter(z0 z00, int v, int v1, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(z00, "parameter");
        A.checkNotNullParameter(stringBuilder0, "builder");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.renderer.h
    public void appendBeforeValueParameters(int v, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(stringBuilder0, "builder");
        stringBuilder0.append("(");
    }
}

