package kotlin.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class n {
    public static final m Companion;
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public static final n h;

    static {
        n.Companion = new m(null);
        n.h = new n("", "", false, 1);
    }

    public n(String s, String s1, boolean z, int v) {
        A.checkNotNullParameter(s, "prefix");
        A.checkNotNullParameter(s1, "suffix");
        super();
        this.a = s;
        this.b = s1;
        this.c = z;
        this.d = v;
        boolean z1 = false;
        boolean z2 = s.length() == 0 && s1.length() == 0;
        this.e = z2;
        this.f = z2 && v == 1;
        if(p.access$isCaseSensitive(s) || p.access$isCaseSensitive(s1)) {
            z1 = true;
        }
        this.g = z1;
    }

    public static final n access$getDefault$cp() {
        return n.h;
    }

    public final StringBuilder appendOptionsTo$kotlin_stdlib(StringBuilder stringBuilder0, String s) {
        A.checkNotNullParameter(stringBuilder0, "sb");
        A.checkNotNullParameter(s, "indent");
        stringBuilder0.append(s);
        stringBuilder0.append("prefix = \"");
        stringBuilder0.append(this.a);
        stringBuilder0.append("\",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("suffix = \"");
        stringBuilder0.append(this.b);
        stringBuilder0.append("\",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("removeLeadingZeros = ");
        stringBuilder0.append(this.c);
        stringBuilder0.append(',');
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("minLength = ");
        stringBuilder0.append(this.d);
        return stringBuilder0;
    }

    public final boolean getIgnoreCase$kotlin_stdlib() {
        return this.g;
    }

    public final int getMinLength() {
        return this.d;
    }

    public static void getMinLength$annotations() {
    }

    public final String getPrefix() {
        return this.a;
    }

    public final boolean getRemoveLeadingZeros() {
        return this.c;
    }

    public final String getSuffix() {
        return this.b;
    }

    public final boolean isDigitsOnly$kotlin_stdlib() {
        return this.e;
    }

    public final boolean isDigitsOnlyAndNoPadding$kotlin_stdlib() {
        return this.f;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = j0.s("NumberHexFormat(\n");
        this.appendOptionsTo$kotlin_stdlib(stringBuilder0, "    ").append('\n');
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

