package cd;

import kotlin.jvm.internal.A;

public interface l {
    static String access$getContentType$jd(l l0) {
        return l0.super.getContentType();
    }

    default String getContentType() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        return s;
    }
}

