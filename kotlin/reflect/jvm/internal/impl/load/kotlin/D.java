package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.HashMap;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class d implements Q {
    public final AbstractBinaryClassAnnotationAndConstantLoader a;
    public final HashMap b;
    public final HashMap c;

    public d(AbstractBinaryClassAnnotationAndConstantLoader abstractBinaryClassAnnotationAndConstantLoader0, HashMap hashMap0, HashMap hashMap1) {
        super();
        this.a = abstractBinaryClassAnnotationAndConstantLoader0;
        this.b = hashMap0;
        this.c = hashMap1;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.Q
    public P visitField(i i0, String s, Object object0) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(s, "desc");
        String s1 = i0.asString();
        A.checkNotNullExpressionValue(s1, "name.asString()");
        X x0 = X.Companion.fromFieldNameAndDesc(s1, s);
        if(object0 != null) {
            Object object1 = this.a.loadConstant(s, object0);
            if(object1 != null) {
                this.c.put(x0, object1);
            }
        }
        return new c(this, x0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.Q
    public S visitMethod(i i0, String s) {
        A.checkNotNullParameter(i0, "name");
        A.checkNotNullParameter(s, "desc");
        String s1 = i0.asString();
        A.checkNotNullExpressionValue(s1, "name.asString()");
        return new b(this, X.Companion.fromMethodNameAndDesc(s1, s));
    }
}

