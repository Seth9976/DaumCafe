package kotlin.text;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class k {
    public static final j Companion;
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public static final k j;

    static {
        k.Companion = new j(null);
        k.j = new k(0x7FFFFFFF, 0x7FFFFFFF, "  ", "", "", "");
    }

    public k(int v, int v1, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "groupSeparator");
        A.checkNotNullParameter(s1, "byteSeparator");
        A.checkNotNullParameter(s2, "bytePrefix");
        A.checkNotNullParameter(s3, "byteSuffix");
        super();
        this.a = v;
        this.b = v1;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = s3;
        boolean z = false;
        this.g = v == 0x7FFFFFFF && v1 == 0x7FFFFFFF;
        this.h = s2.length() == 0 && s3.length() == 0 && s1.length() <= 1;
        if(p.access$isCaseSensitive(s) || p.access$isCaseSensitive(s1) || p.access$isCaseSensitive(s2) || p.access$isCaseSensitive(s3)) {
            z = true;
        }
        this.i = z;
    }

    public static final k access$getDefault$cp() {
        return k.j;
    }

    public final StringBuilder appendOptionsTo$kotlin_stdlib(StringBuilder stringBuilder0, String s) {
        A.checkNotNullParameter(stringBuilder0, "sb");
        A.checkNotNullParameter(s, "indent");
        stringBuilder0.append(s);
        stringBuilder0.append("bytesPerLine = ");
        stringBuilder0.append(this.a);
        stringBuilder0.append(",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("bytesPerGroup = ");
        stringBuilder0.append(this.b);
        stringBuilder0.append(",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("groupSeparator = \"");
        stringBuilder0.append(this.c);
        stringBuilder0.append("\",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("byteSeparator = \"");
        stringBuilder0.append(this.d);
        stringBuilder0.append("\",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("bytePrefix = \"");
        stringBuilder0.append(this.e);
        stringBuilder0.append("\",");
        stringBuilder0.append('\n');
        stringBuilder0.append(s);
        stringBuilder0.append("byteSuffix = \"");
        stringBuilder0.append(this.f);
        stringBuilder0.append("\"");
        return stringBuilder0;
    }

    public final String getBytePrefix() {
        return this.e;
    }

    public final String getByteSeparator() {
        return this.d;
    }

    public final String getByteSuffix() {
        return this.f;
    }

    public final int getBytesPerGroup() {
        return this.b;
    }

    public final int getBytesPerLine() {
        return this.a;
    }

    public final String getGroupSeparator() {
        return this.c;
    }

    public final boolean getIgnoreCase$kotlin_stdlib() {
        return this.i;
    }

    public final boolean getNoLineAndGroupSeparator$kotlin_stdlib() {
        return this.g;
    }

    public final boolean getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() {
        return this.h;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = j0.s("BytesHexFormat(\n");
        this.appendOptionsTo$kotlin_stdlib(stringBuilder0, "    ").append('\n');
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

