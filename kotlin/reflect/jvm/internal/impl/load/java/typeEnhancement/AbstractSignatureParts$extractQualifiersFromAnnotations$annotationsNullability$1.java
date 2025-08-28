package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import x8.g;

final class AbstractSignatureParts.extractQualifiersFromAnnotations.annotationsNullability.1 extends Lambda implements l {
    final a $this_extractQualifiersFromAnnotations;

    public AbstractSignatureParts.extractQualifiersFromAnnotations.annotationsNullability.1(AbstractSignatureParts abstractSignatureParts0, a a0) {
        AbstractSignatureParts.this = abstractSignatureParts0;
        this.$this_extractQualifiersFromAnnotations = a0;
        super(1);
    }

    public final Boolean invoke(Object object0) {
        A.checkNotNullParameter(object0, "$this$extractNullability");
        g g0 = this.$this_extractQualifiersFromAnnotations.getType();
        return Boolean.valueOf(AbstractSignatureParts.this.forceWarning(object0, g0));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

