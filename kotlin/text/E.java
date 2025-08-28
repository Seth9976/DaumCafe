package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.internal.A;

public final class e {
    public static final e INSTANCE;
    public static final Charset ISO_8859_1;
    public static final Charset US_ASCII;
    public static final Charset UTF_16;
    public static final Charset UTF_16BE;
    public static final Charset UTF_16LE;
    public static final Charset UTF_8;
    public static volatile Charset a;
    public static volatile Charset b;
    public static volatile Charset c;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        Charset charset0 = Charset.forName("UTF-8");
        A.checkNotNullExpressionValue(charset0, "forName(...)");
        e.UTF_8 = charset0;
        Charset charset1 = Charset.forName("UTF-16");
        A.checkNotNullExpressionValue(charset1, "forName(...)");
        e.UTF_16 = charset1;
        Charset charset2 = Charset.forName("UTF-16BE");
        A.checkNotNullExpressionValue(charset2, "forName(...)");
        e.UTF_16BE = charset2;
        Charset charset3 = Charset.forName("UTF-16LE");
        A.checkNotNullExpressionValue(charset3, "forName(...)");
        e.UTF_16LE = charset3;
        Charset charset4 = Charset.forName("US-ASCII");
        A.checkNotNullExpressionValue(charset4, "forName(...)");
        e.US_ASCII = charset4;
        Charset charset5 = Charset.forName("ISO-8859-1");
        A.checkNotNullExpressionValue(charset5, "forName(...)");
        e.ISO_8859_1 = charset5;
    }

    public final Charset UTF32() {
        Charset charset0 = e.a;
        if(charset0 == null) {
            charset0 = Charset.forName("UTF-32");
            A.checkNotNullExpressionValue(charset0, "forName(...)");
            e.a = charset0;
        }
        return charset0;
    }

    public final Charset UTF32_BE() {
        Charset charset0 = e.c;
        if(charset0 == null) {
            charset0 = Charset.forName("UTF-32BE");
            A.checkNotNullExpressionValue(charset0, "forName(...)");
            e.c = charset0;
        }
        return charset0;
    }

    public final Charset UTF32_LE() {
        Charset charset0 = e.b;
        if(charset0 == null) {
            charset0 = Charset.forName("UTF-32LE");
            A.checkNotNullExpressionValue(charset0, "forName(...)");
            e.b = charset0;
        }
        return charset0;
    }
}

