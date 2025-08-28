package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.A;

public final class m extends l {
    public final boolean b;

    public m(u u0, boolean z) {
        A.checkNotNullParameter(u0, "writer");
        super(u0);
        this.b = z;
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void printQuoted(String s) {
        A.checkNotNullParameter(s, "value");
        if(this.b) {
            super.printQuoted(s);
            return;
        }
        this.print(s);
    }
}

