package kotlinx.serialization.json.internal;

import kotlin.I;
import kotlin.jvm.internal.A;
import kotlin.v;

public final class n extends l {
    public final boolean b;

    public n(u u0, boolean z) {
        A.checkNotNullParameter(u0, "writer");
        super(u0);
        this.b = z;
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void print(byte b) {
        String s = v.toString-impl(b);
        if(this.b) {
            this.printQuoted(s);
            return;
        }
        this.print(s);
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void print(int v) {
        String s = Integer.toUnsignedString(v);
        if(this.b) {
            this.printQuoted(s);
            return;
        }
        this.print(s);
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void print(long v) {
        String s = Long.toUnsignedString(v);
        if(this.b) {
            this.printQuoted(s);
            return;
        }
        this.print(s);
    }

    @Override  // kotlinx.serialization.json.internal.l
    public void print(short v) {
        String s = I.toString-impl(v);
        if(this.b) {
            this.printQuoted(s);
            return;
        }
        this.print(s);
    }
}

