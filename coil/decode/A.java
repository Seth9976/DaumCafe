package coil.decode;

import kotlin.f;
import kotlin.text.T;

public final class a extends x {
    public final String a;

    public a(String s) {
        super();
        this.a = s;
    }

    public final String getFileName() {
        return T.substringAfterLast$default(this.a, '/', null, 2, null);
    }

    @f
    public static void getFileName$annotations() {
    }

    public final String getFilePath() {
        return this.a;
    }
}

