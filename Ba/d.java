package ba;

import kotlin.jvm.internal.A;

public final class d extends f {
    public static final int $stable;
    public static final c Companion;

    static {
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(e e0) {
        A.checkNotNullParameter(e0, "inputValidationListener");
        super("[ a-zA-Z0-9가-힣ㄱ-ㅎㅏ-ㅣ_+-.,!@#$%^&*();\\/|<>ㆍᆞᆢ•‥a·﹕]+$", e0);
    }
}

