package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Map;
import kotlin.jvm.internal.A;

public final class a extends e {
    public final Map a;
    public final Map b;
    public final Map c;

    public a(Map map0, Map map1, Map map2) {
        A.checkNotNullParameter(map0, "memberAnnotations");
        A.checkNotNullParameter(map1, "propertyConstants");
        A.checkNotNullParameter(map2, "annotationParametersDefaultValues");
        super();
        this.a = map0;
        this.b = map1;
        this.c = map2;
    }

    public final Map getAnnotationParametersDefaultValues() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.e
    public Map getMemberAnnotations() {
        return this.a;
    }

    public final Map getPropertyConstants() {
        return this.b;
    }
}

