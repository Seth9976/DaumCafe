package Sb;

import java.io.CharArrayWriter;
import java.io.FilterReader;
import java.io.Reader;
import kotlin.jvm.internal.A;

public final class f extends FilterReader {
    public static final int $stable = 8;
    public final CharArrayWriter b;

    public f(Reader reader0) {
        super(reader0);
        this.b = new CharArrayWriter();
    }

    @Override
    public int read(char[] arr_c, int v, int v1) {
        A.checkNotNullParameter(arr_c, "buffer");
        int v2 = super.read(arr_c, v, v1);
        if(v2 > 0) {
            this.b.write(arr_c, v, v2);
        }
        return v2;
    }

    public final String recorded() {
        String s = this.b.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }
}

