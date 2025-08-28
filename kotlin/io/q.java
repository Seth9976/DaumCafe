package kotlin.io;

import U7.l;
import U7.p;
import Z7.B;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.text.e;

public class q extends o {
    public q() {
        super();
    }

    public static final void appendBytes(File file0, byte[] arr_b) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(arr_b, "array");
        FileOutputStream fileOutputStream0 = new FileOutputStream(file0, true);
        try {
            fileOutputStream0.write(arr_b);
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileOutputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileOutputStream0, null);
    }

    public static final void appendText(File file0, String s, Charset charset0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(charset0, "charset");
        FileOutputStream fileOutputStream0 = new FileOutputStream(file0, true);
        try {
            q.writeTextImpl(fileOutputStream0, s, charset0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileOutputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileOutputStream0, null);
    }

    public static void appendText$default(File file0, String s, Charset charset0, int v, Object object0) {
        if((v & 2) != 0) {
            charset0 = e.UTF_8;
        }
        q.appendText(file0, s, charset0);
    }

    public static ByteBuffer byteBufferForEncoding(int v, CharsetEncoder charsetEncoder0) {
        A.checkNotNullParameter(charsetEncoder0, "encoder");
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(v * ((int)(((float)Math.ceil(charsetEncoder0.maxBytesPerChar())))));
        A.checkNotNullExpressionValue(byteBuffer0, "allocate(...)");
        return byteBuffer0;
    }

    public static final void forEachBlock(File file0, int v, p p0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(p0, "action");
        byte[] arr_b = new byte[B.coerceAtLeast(v, 0x200)];
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            int v1;
            while((v1 = fileInputStream0.read(arr_b)) > 0) {
                p0.invoke(arr_b, v1);
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileInputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileInputStream0, null);
    }

    public static final void forEachBlock(File file0, p p0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(p0, "action");
        q.forEachBlock(file0, 0x1000, p0);
    }

    public static final void forEachLine(File file0, Charset charset0, l l0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        A.checkNotNullParameter(l0, "action");
        x.forEachLine(new BufferedReader(new InputStreamReader(new FileInputStream(file0), charset0)), l0);
    }

    public static void forEachLine$default(File file0, Charset charset0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        q.forEachLine(file0, charset0, l0);
    }

    public static CharsetEncoder newReplaceEncoder(Charset charset0) {
        A.checkNotNullParameter(charset0, "<this>");
        CharsetEncoder charsetEncoder0 = charset0.newEncoder();
        CodingErrorAction codingErrorAction0 = CodingErrorAction.REPLACE;
        return charsetEncoder0.onMalformedInput(codingErrorAction0).onUnmappableCharacter(codingErrorAction0);
    }

    public static byte[] readBytes(File file0) {
        byte[] arr_b;
        A.checkNotNullParameter(file0, "<this>");
        FileInputStream fileInputStream0 = new FileInputStream(file0);
        try {
            long v = file0.length();
            if(Long.compare(v, 0x7FFFFFFFL) > 0) {
                throw new OutOfMemoryError("File " + file0 + " is too big (" + v + " bytes) to fit in memory.");
            }
            arr_b = new byte[((int)v)];
            int v1 = (int)v;
            int v2;
            for(v2 = 0; v1 > 0; v2 += v3) {
                int v3 = fileInputStream0.read(arr_b, v2, v1);
                if(v3 < 0) {
                    break;
                }
                v1 -= v3;
            }
            if(v1 > 0) {
                arr_b = Arrays.copyOf(arr_b, v2);
                A.checkNotNullExpressionValue(arr_b, "copyOf(...)");
            }
            else {
                int v4 = fileInputStream0.read();
                if(v4 != -1) {
                    kotlin.io.e e0 = new kotlin.io.e(0x2001);
                    e0.write(v4);
                    b.copyTo$default(fileInputStream0, e0, 0, 2, null);
                    int v5 = e0.size() + ((int)v);
                    if(v5 < 0) {
                        throw new OutOfMemoryError("File " + file0 + " is too big to fit in memory.");
                    }
                    byte[] arr_b1 = e0.getBuffer();
                    byte[] arr_b2 = Arrays.copyOf(arr_b, v5);
                    A.checkNotNullExpressionValue(arr_b2, "copyOf(...)");
                    arr_b = G.copyInto(arr_b1, arr_b2, ((int)v), 0, e0.size());
                }
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileInputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileInputStream0, null);
        return arr_b;
    }

    public static final List readLines(File file0, Charset charset0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        List list0 = new ArrayList();
        q.forEachLine(file0, charset0, new kotlin.io.p(((ArrayList)list0), 0));
        return list0;
    }

    public static List readLines$default(File file0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        return q.readLines(file0, charset0);
    }

    public static final String readText(File file0, Charset charset0) {
        String s;
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        InputStreamReader inputStreamReader0 = new InputStreamReader(new FileInputStream(file0), charset0);
        try {
            s = x.readText(inputStreamReader0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(inputStreamReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(inputStreamReader0, null);
        return s;
    }

    public static String readText$default(File file0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        return q.readText(file0, charset0);
    }

    public static final Object useLines(File file0, Charset charset0, l l0) {
        Object object0;
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        A.checkNotNullParameter(l0, "block");
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(new FileInputStream(file0), charset0), 0x2000);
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

    public static Object useLines$default(File file0, Charset charset0, l l0, int v, Object object0) {
        Object object1;
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        A.checkNotNullParameter(l0, "block");
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(new FileInputStream(file0), charset0), 0x2000);
        try {
            object1 = l0.invoke(x.lineSequence(bufferedReader0));
        }
        catch(Throwable throwable0) {
            c.closeFinally(bufferedReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(bufferedReader0, null);
        return object1;
    }

    public static final void writeBytes(File file0, byte[] arr_b) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(arr_b, "array");
        FileOutputStream fileOutputStream0 = new FileOutputStream(file0);
        try {
            fileOutputStream0.write(arr_b);
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileOutputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileOutputStream0, null);
    }

    public static final void writeText(File file0, String s, Charset charset0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(charset0, "charset");
        FileOutputStream fileOutputStream0 = new FileOutputStream(file0);
        try {
            q.writeTextImpl(fileOutputStream0, s, charset0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(fileOutputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(fileOutputStream0, null);
    }

    public static void writeText$default(File file0, String s, Charset charset0, int v, Object object0) {
        if((v & 2) != 0) {
            charset0 = e.UTF_8;
        }
        q.writeText(file0, s, charset0);
    }

    public static void writeTextImpl(OutputStream outputStream0, String s, Charset charset0) {
        A.checkNotNullParameter(outputStream0, "<this>");
        A.checkNotNullParameter(s, "text");
        A.checkNotNullParameter(charset0, "charset");
        if(s.length() < 0x4000) {
            byte[] arr_b = s.getBytes(charset0);
            A.checkNotNullExpressionValue(arr_b, "getBytes(...)");
            outputStream0.write(arr_b);
            return;
        }
        CharsetEncoder charsetEncoder0 = q.newReplaceEncoder(charset0);
        CharBuffer charBuffer0 = CharBuffer.allocate(0x2000);
        A.checkNotNull(charsetEncoder0);
        ByteBuffer byteBuffer0 = q.byteBufferForEncoding(0x2000, charsetEncoder0);
        int v1 = 0;
        for(int v = 0; v < s.length(); v = v3) {
            int v2 = Math.min(0x2000 - v1, s.length() - v);
            int v3 = v + v2;
            A.checkNotNullExpressionValue(charBuffer0.array(), "array(...)");
            charBuffer0.limit(v2 + v1);
            v1 = 1;
            if(!charsetEncoder0.encode(charBuffer0, byteBuffer0, v3 == s.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream0.write(byteBuffer0.array(), 0, byteBuffer0.position());
            if(charBuffer0.position() == charBuffer0.limit()) {
                v1 = 0;
            }
            else {
                charBuffer0.put(0, charBuffer0.get());
            }
            charBuffer0.clear();
            byteBuffer0.clear();
        }
    }
}

