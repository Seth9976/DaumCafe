package kotlin.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class o {
    public static final l Companion;
    public final boolean a;
    public final k b;
    public final n c;
    public static final o d;
    public static final o e;

    static {
        o.Companion = new l(null);
        o.d = new o(false, k.Companion.getDefault$kotlin_stdlib(), n.Companion.getDefault$kotlin_stdlib());
        o.e = new o(true, k.Companion.getDefault$kotlin_stdlib(), n.Companion.getDefault$kotlin_stdlib());
    }

    public o(boolean z, k k0, n n0) {
        A.checkNotNullParameter(k0, "bytes");
        A.checkNotNullParameter(n0, "number");
        super();
        this.a = z;
        this.b = k0;
        this.c = n0;
    }

    public static final o access$getDefault$cp() {
        return o.d;
    }

    public static final o access$getUpperCase$cp() {
        return o.e;
    }

    public final k getBytes() {
        return this.b;
    }

    public final n getNumber() {
        return this.c;
    }

    public final boolean getUpperCase() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = j0.s("HexFormat(\n    upperCase = ");
        stringBuilder0.append(this.a);
        stringBuilder0.append(",\n    bytes = BytesHexFormat(\n");
        this.b.appendOptionsTo$kotlin_stdlib(stringBuilder0, "        ").append('\n');
        stringBuilder0.append("    ),");
        stringBuilder0.append('\n');
        stringBuilder0.append("    number = NumberHexFormat(");
        stringBuilder0.append('\n');
        this.c.appendOptionsTo$kotlin_stdlib(stringBuilder0, "        ").append('\n');
        stringBuilder0.append("    )");
        stringBuilder0.append('\n');
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

