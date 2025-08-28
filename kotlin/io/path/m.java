package kotlin.io.path;

import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import kotlin.io.c;
import kotlin.io.q;
import kotlin.io.x;
import kotlin.jvm.internal.A;
import kotlin.text.e;

public class m {
    public m() {
        super();
    }

    public static final void appendText(Path path0, CharSequence charSequence0, Charset charset0) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(charSequence0, "text");
        A.checkNotNullParameter(charset0, "charset");
        m.writeText(path0, charSequence0, charset0, new OpenOption[]{StandardOpenOption.APPEND});
    }

    public static void appendText$default(Path path0, CharSequence charSequence0, Charset charset0, int v, Object object0) {
        if((v & 2) != 0) {
            charset0 = e.UTF_8;
        }
        m.appendText(path0, charSequence0, charset0);
    }

    public static final String readText(Path path0, Charset charset0) {
        String s;
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(charset0, "charset");
        InputStreamReader inputStreamReader0 = new InputStreamReader(Files.newInputStream(path0, ((OpenOption[])Arrays.copyOf(new OpenOption[0], 0))), charset0);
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

    public static String readText$default(Path path0, Charset charset0, int v, Object object0) {
        if((v & 1) != 0) {
            charset0 = e.UTF_8;
        }
        return m.readText(path0, charset0);
    }

    public static final void writeText(Path path0, CharSequence charSequence0, Charset charset0, OpenOption[] arr_openOption) {
        A.checkNotNullParameter(path0, "<this>");
        A.checkNotNullParameter(charSequence0, "text");
        A.checkNotNullParameter(charset0, "charset");
        A.checkNotNullParameter(arr_openOption, "options");
        OutputStream outputStream0 = Files.newOutputStream(path0, ((OpenOption[])Arrays.copyOf(arr_openOption, arr_openOption.length)));
        try {
            if(charSequence0 instanceof String) {
                A.checkNotNull(outputStream0);
                q.writeTextImpl(outputStream0, ((String)charSequence0), charset0);
            }
            else {
                CharsetEncoder charsetEncoder0 = q.newReplaceEncoder(charset0);
                CharBuffer charBuffer0 = charSequence0 instanceof CharBuffer ? ((CharBuffer)charSequence0).asReadOnlyBuffer() : CharBuffer.wrap(charSequence0);
                int v = Math.min(charSequence0.length(), 0x2000);
                A.checkNotNull(charsetEncoder0);
                ByteBuffer byteBuffer0 = q.byteBufferForEncoding(v, charsetEncoder0);
                while(charBuffer0.hasRemaining()) {
                    if(charsetEncoder0.encode(charBuffer0, byteBuffer0, true).isError()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    outputStream0.write(byteBuffer0.array(), 0, byteBuffer0.position());
                    byteBuffer0.clear();
                }
            }
            goto label_26;
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(outputStream0, throwable0);
            throw throwable1;
        }
    label_26:
        c.closeFinally(outputStream0, null);
    }

    public static void writeText$default(Path path0, CharSequence charSequence0, Charset charset0, OpenOption[] arr_openOption, int v, Object object0) {
        if((v & 2) != 0) {
            charset0 = e.UTF_8;
        }
        m.writeText(path0, charSequence0, charset0, arr_openOption);
    }
}

