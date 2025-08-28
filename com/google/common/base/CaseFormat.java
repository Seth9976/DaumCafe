package com.google.common.base;

import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.Objects;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class CaseFormat extends Enum {
    static final class StringConverter extends N implements Serializable {
        private static final long serialVersionUID;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        public StringConverter(CaseFormat caseFormat0, CaseFormat caseFormat1) {
            super();
            this.sourceFormat = (CaseFormat)j0.checkNotNull(caseFormat0);
            this.targetFormat = (CaseFormat)j0.checkNotNull(caseFormat1);
        }

        @Override  // com.google.common.base.N
        public Object doBackward(Object object0) {
            return this.doBackward(((String)object0));
        }

        public String doBackward(String s) {
            return this.targetFormat.to(this.sourceFormat, s);
        }

        @Override  // com.google.common.base.N
        public Object doForward(Object object0) {
            return this.doForward(((String)object0));
        }

        public String doForward(String s) {
            return this.sourceFormat.to(this.targetFormat, s);
        }

        // 去混淆评级： 低(30)
        @Override  // com.google.common.base.N
        public boolean equals(Object object0) {
            return object0 instanceof StringConverter && this.sourceFormat.equals(((StringConverter)object0).sourceFormat) && this.targetFormat.equals(((StringConverter)object0).targetFormat);
        }

        @Override
        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        @Override
        public String toString() {
            String s = String.valueOf(this.sourceFormat);
            String s1 = String.valueOf(this.targetFormat);
            return a.n(s, s1.length() + (s.length() + 14), ".converterTo(", s1, ")");
        }
    }

    private static final CaseFormat[] $VALUES;
    public static final enum CaseFormat LOWER_CAMEL;
    public static final enum CaseFormat LOWER_HYPHEN;
    public static final enum CaseFormat LOWER_UNDERSCORE;
    public static final enum CaseFormat UPPER_CAMEL;
    public static final enum CaseFormat UPPER_UNDERSCORE;
    private final H wordBoundary;
    private final String wordSeparator;

    private static CaseFormat[] $values() [...] // Inlined contents

    static {
        CaseFormat.LOWER_HYPHEN = new CaseFormat("LOWER_HYPHEN", 0, new p('-'), "-") {
            {
                super(s, v, h0, s1, null);
            }

            @Override  // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat0, String s) {
                if(caseFormat0 == CaseFormat.LOWER_UNDERSCORE) {
                    return s.replace('-', '_');
                }
                return caseFormat0 == CaseFormat.UPPER_UNDERSCORE ? c.toUpperCase(s.replace('-', '_')) : super.convert(caseFormat0, s);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeWord(String s) {
                return c.toLowerCase(s);
            }
        };
        CaseFormat.LOWER_UNDERSCORE = new CaseFormat("LOWER_UNDERSCORE", 1, new p('_'), "_") {
            {
                super(s, v, h0, s1, null);
            }

            @Override  // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat0, String s) {
                if(caseFormat0 == CaseFormat.LOWER_HYPHEN) {
                    return s.replace('_', '-');
                }
                return caseFormat0 == CaseFormat.UPPER_UNDERSCORE ? c.toUpperCase(s) : super.convert(caseFormat0, s);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeWord(String s) {
                return c.toLowerCase(s);
            }
        };
        CaseFormat.LOWER_CAMEL = new CaseFormat("LOWER_CAMEL", 2, new n('A', 'Z'), "") {
            {
                super(s, v, h0, s1, null);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeFirstWord(String s) {
                return c.toLowerCase(s);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeWord(String s) {
                return CaseFormat.firstCharOnlyToUpper(s);
            }
        };
        CaseFormat.UPPER_CAMEL = new CaseFormat("UPPER_CAMEL", 3, new n('A', 'Z'), "") {
            {
                super(s, v, h0, s1, null);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeWord(String s) {
                return CaseFormat.firstCharOnlyToUpper(s);
            }
        };
        CaseFormat.UPPER_UNDERSCORE = new CaseFormat("UPPER_UNDERSCORE", 4, new p('_'), "_") {
            {
                super(s, v, h0, s1, null);
            }

            @Override  // com.google.common.base.CaseFormat
            public String convert(CaseFormat caseFormat0, String s) {
                if(caseFormat0 == CaseFormat.LOWER_HYPHEN) {
                    return c.toLowerCase(s.replace('_', '-'));
                }
                return caseFormat0 == CaseFormat.LOWER_UNDERSCORE ? c.toLowerCase(s) : super.convert(caseFormat0, s);
            }

            @Override  // com.google.common.base.CaseFormat
            public String normalizeWord(String s) {
                return c.toUpperCase(s);
            }
        };
        CaseFormat.$VALUES = new CaseFormat[]{CaseFormat.LOWER_HYPHEN, CaseFormat.LOWER_UNDERSCORE, CaseFormat.LOWER_CAMEL, CaseFormat.UPPER_CAMEL, CaseFormat.UPPER_UNDERSCORE};
    }

    private CaseFormat(String s, int v, H h0, String s1) {
        super(s, v);
        this.wordBoundary = h0;
        this.wordSeparator = s1;
    }

    public CaseFormat(String s, int v, H h0, String s1, com.google.common.base.CaseFormat.1 caseFormat$10) {
        this(s, v, h0, s1);
    }

    public String convert(CaseFormat caseFormat0, String s) {
        StringBuilder stringBuilder0 = null;
        int v = 0;
        int v1 = -1;
        while(true) {
            v1 = this.wordBoundary.indexIn(s, v1 + 1);
            if(v1 == -1) {
                break;
            }
            if(v == 0) {
                stringBuilder0 = new StringBuilder(caseFormat0.wordSeparator.length() * 4 + s.length());
                stringBuilder0.append(caseFormat0.normalizeFirstWord(s.substring(0, v1)));
            }
            else {
                Objects.requireNonNull(stringBuilder0);
                stringBuilder0.append(caseFormat0.normalizeWord(s.substring(v, v1)));
            }
            stringBuilder0.append(caseFormat0.wordSeparator);
            v = this.wordSeparator.length() + v1;
        }
        if(v == 0) {
            return caseFormat0.normalizeFirstWord(s);
        }
        Objects.requireNonNull(stringBuilder0);
        stringBuilder0.append(caseFormat0.normalizeWord(s.substring(v)));
        return stringBuilder0.toString();
    }

    public N converterTo(CaseFormat caseFormat0) {
        return new StringConverter(this, caseFormat0);
    }

    private static String firstCharOnlyToUpper(String s) {
        return s.isEmpty() ? s : c.toUpperCase(s.charAt(0)) + c.toLowerCase(s.substring(1));
    }

    public String normalizeFirstWord(String s) {
        return this.normalizeWord(s);
    }

    public abstract String normalizeWord(String arg1);

    public final String to(CaseFormat caseFormat0, String s) {
        j0.checkNotNull(caseFormat0);
        j0.checkNotNull(s);
        return caseFormat0 == this ? s : this.convert(caseFormat0, s);
    }

    public static CaseFormat valueOf(String s) {
        return (CaseFormat)Enum.valueOf(CaseFormat.class, s);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[])CaseFormat.$VALUES.clone();
    }
}

