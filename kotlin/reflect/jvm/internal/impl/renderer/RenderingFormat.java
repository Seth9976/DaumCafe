package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class RenderingFormat extends Enum {
    static final class HTML extends RenderingFormat {
        public HTML(String s, int v) {
            super(s, v, null);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String s) {
            A.checkNotNullParameter(s, "string");
            return N.replace$default(N.replace$default(s, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    }

    static final class PLAIN extends RenderingFormat {
        public PLAIN(String s, int v) {
            super(s, v, null);
        }

        @Override  // kotlin.reflect.jvm.internal.impl.renderer.RenderingFormat
        public String escape(String s) {
            A.checkNotNullParameter(s, "string");
            return s;
        }
    }

    private static final RenderingFormat[] $VALUES;
    public static final enum RenderingFormat HTML;
    public static final enum RenderingFormat PLAIN;

    private static final RenderingFormat[] $values() [...] // Inlined contents

    static {
        RenderingFormat.PLAIN = new PLAIN("PLAIN", 0);
        RenderingFormat.HTML = new HTML("HTML", 1);
        RenderingFormat.$VALUES = new RenderingFormat[]{RenderingFormat.PLAIN, RenderingFormat.HTML};
    }

    private RenderingFormat(String s, int v) {
        super(s, v);
    }

    public RenderingFormat(String s, int v, s s1) {
        this(s, v);
    }

    public abstract String escape(String arg1);

    public static RenderingFormat valueOf(String s) {
        return (RenderingFormat)Enum.valueOf(RenderingFormat.class, s);
    }

    public static RenderingFormat[] values() {
        return (RenderingFormat[])RenderingFormat.$VALUES.clone();
    }
}

