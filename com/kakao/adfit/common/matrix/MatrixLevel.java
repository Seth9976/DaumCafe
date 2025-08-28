package com.kakao.adfit.common.matrix;

import com.kakao.adfit.n.f;
import com.kakao.adfit.n.s;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@s
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000B\b\u0087\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/adfit/common/matrix/MatrixLevel;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "LOG", "DEBUG", "INFO", "WARNING", "ERROR", "FATAL", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class MatrixLevel extends Enum {
    public static final class a {
        private a() {
            super();
        }

        public a(kotlin.jvm.internal.s s0) {
            this();
        }

        public final MatrixLevel a(String s) {
            A.checkNotNullParameter(s, "level");
            try {
                Locale locale0 = Locale.ENGLISH;
                A.checkNotNullExpressionValue(locale0, "ENGLISH");
                String s1 = s.toUpperCase(locale0);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String).toUpperCase(locale)");
                return MatrixLevel.valueOf(s1);
            }
            catch(IllegalArgumentException unused_ex) {
                f.e(("Unknown level: " + s));
                return null;
            }
        }
    }

    public static final a Companion;
    public static final enum MatrixLevel DEBUG;
    public static final enum MatrixLevel ERROR;
    public static final enum MatrixLevel FATAL;
    public static final enum MatrixLevel INFO;
    public static final enum MatrixLevel LOG;
    public static final enum MatrixLevel WARNING;
    private static final MatrixLevel[] a;

    static {
        MatrixLevel.LOG = new MatrixLevel("LOG", 0);
        MatrixLevel.DEBUG = new MatrixLevel("DEBUG", 1);
        MatrixLevel.INFO = new MatrixLevel("INFO", 2);
        MatrixLevel.WARNING = new MatrixLevel("WARNING", 3);
        MatrixLevel.ERROR = new MatrixLevel("ERROR", 4);
        MatrixLevel.FATAL = new MatrixLevel("FATAL", 5);
        MatrixLevel.a = new MatrixLevel[]{MatrixLevel.LOG, MatrixLevel.DEBUG, MatrixLevel.INFO, MatrixLevel.WARNING, MatrixLevel.ERROR, MatrixLevel.FATAL};
        MatrixLevel.Companion = new a(null);
    }

    private MatrixLevel(String s, int v) {
        super(s, v);
    }

    private static final MatrixLevel[] a() [...] // Inlined contents

    public static MatrixLevel valueOf(String s) {
        return (MatrixLevel)Enum.valueOf(MatrixLevel.class, s);
    }

    public static MatrixLevel[] values() {
        return (MatrixLevel[])MatrixLevel.a.clone();
    }
}

