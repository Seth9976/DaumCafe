package kotlin.io;

import U7.l;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;

public abstract class x {
    public static final long copyTo(Reader reader0, Writer writer0, int v) {
        A.checkNotNullParameter(reader0, "<this>");
        A.checkNotNullParameter(writer0, "out");
        char[] arr_c = new char[v];
        int v1 = reader0.read(arr_c);
        long v2 = 0L;
        while(v1 >= 0) {
            writer0.write(arr_c, 0, v1);
            v2 += (long)v1;
            v1 = reader0.read(arr_c);
        }
        return v2;
    }

    public static long copyTo$default(Reader reader0, Writer writer0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0x2000;
        }
        return x.copyTo(reader0, writer0, v);
    }

    public static final void forEachLine(Reader reader0, l l0) {
        A.checkNotNullParameter(reader0, "<this>");
        A.checkNotNullParameter(l0, "action");
        BufferedReader bufferedReader0 = reader0 instanceof BufferedReader ? ((BufferedReader)reader0) : new BufferedReader(reader0, 0x2000);
        try {
            for(Object object0: x.lineSequence(bufferedReader0)) {
                l0.invoke(object0);
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(bufferedReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(bufferedReader0, null);
    }

    public static final t lineSequence(BufferedReader bufferedReader0) {
        A.checkNotNullParameter(bufferedReader0, "<this>");
        return SequencesKt__SequencesKt.constrainOnce(new w(bufferedReader0));
    }

    public static final byte[] readBytes(URL uRL0) {
        byte[] arr_b;
        A.checkNotNullParameter(uRL0, "<this>");
        InputStream inputStream0 = uRL0.openStream();
        try {
            A.checkNotNull(inputStream0);
            arr_b = b.readBytes(inputStream0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(inputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(inputStream0, null);
        return arr_b;
    }

    public static final List readLines(Reader reader0) {
        A.checkNotNullParameter(reader0, "<this>");
        List list0 = new ArrayList();
        x.forEachLine(reader0, new p(((ArrayList)list0), 1));
        return list0;
    }

    public static final String readText(Reader reader0) {
        A.checkNotNullParameter(reader0, "<this>");
        StringWriter stringWriter0 = new StringWriter();
        x.copyTo$default(reader0, stringWriter0, 0, 2, null);
        String s = stringWriter0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public static final Object useLines(Reader reader0, l l0) {
        Object object0;
        A.checkNotNullParameter(reader0, "<this>");
        A.checkNotNullParameter(l0, "block");
        BufferedReader bufferedReader0 = reader0 instanceof BufferedReader ? ((BufferedReader)reader0) : new BufferedReader(reader0, 0x2000);
        try {
            object0 = l0.invoke(x.lineSequence(bufferedReader0));
        }
        catch(Throwable throwable0) {
            c.closeFinally(bufferedReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(bufferedReader0, null);
        return object0;
    }
}

