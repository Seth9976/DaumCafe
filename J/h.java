package j;

import kotlin.jvm.internal.A;

public final class h implements j {
    public final String a;

    public h(String s) {
        A.checkNotNullParameter(s, "mimeType");
        super();
        this.a = s;
    }

    public final String getMimeType() {
        return this.a;
    }
}

