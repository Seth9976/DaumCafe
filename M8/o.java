package m8;

import kotlin.jvm.internal.A;

public abstract class o {
    public static final boolean isKotlin1Dot4OrLater(b b0) {
        A.checkNotNullParameter(b0, "version");
        return b0.getMajor() == 1 && b0.getMinor() >= 4 || b0.getMajor() > 1;
    }

    public static final boolean isVersionRequirementTableWrittenCorrectly(b b0) {
        A.checkNotNullParameter(b0, "version");
        return o.isKotlin1Dot4OrLater(b0);
    }
}

