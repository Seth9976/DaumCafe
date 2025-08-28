package F0;

import android.text.SpannableStringBuilder;
import java.util.Locale;

public final class c {
    public final boolean a;
    public final int b;
    public final m c;
    public static final m d;
    public static final String e;
    public static final String f;
    public static final c g;
    public static final c h;

    static {
        c.d = t.FIRSTSTRONG_LTR;
        c.e = "‎";
        c.f = "\u200F";
        c.g = new c(false, 2, t.FIRSTSTRONG_LTR);
        c.h = new c(true, 2, t.FIRSTSTRONG_LTR);
    }

    public c(boolean z, int v, m m0) {
        super();
        this.a = z;
        this.b = v;
        this.c = m0;
    }

    public static int a(CharSequence charSequence0) {
        int v5;
        b b0 = new b(charSequence0);
        b0.c = 0;
        int v = 0;
        int v1 = 0;
        int v2 = 0;
        while(true) {
            int v3 = b0.c;
            if(v3 >= b0.b || v != 0) {
                break;
            }
            CharSequence charSequence1 = b0.a;
            char c = charSequence1.charAt(v3);
            b0.d = c;
            if(Character.isHighSurrogate(c)) {
                int v4 = Character.codePointAt(charSequence1, b0.c);
                b0.c = Character.charCount(v4) + b0.c;
                v5 = Character.getDirectionality(v4);
            }
            else {
                ++b0.c;
                int v6 = b0.d;
                v5 = v6 < 0x700 ? b.e[v6] : Character.getDirectionality(((char)v6));
            }
        alab1:
            switch(v5) {
                case 0: {
                label_35:
                    if(v2 == 0) {
                        return -1;
                    }
                    break;
                }
                case 1: {
                label_37:
                    if(v2 != 0) {
                        break;
                    }
                    return 1;
                }
                default: {
                    if(v5 == 2) {
                        goto label_37;
                    }
                    else {
                        if(v5 == 9) {
                            continue;
                        }
                        switch(v5) {
                            case 14: 
                            case 15: {
                                ++v2;
                                v1 = -1;
                                continue;
                            }
                            case 16: 
                            case 17: {
                                ++v2;
                                v1 = 1;
                                continue;
                            }
                            case 18: {
                                --v2;
                                v1 = 0;
                                continue;
                            }
                            default: {
                                break alab1;
                            }
                        }
                    }
                    goto label_35;
                }
            }
            v = v2;
        }
        if(v != 0) {
            if(v1 != 0) {
                return v1;
            }
            while(b0.c > 0) {
                switch(b0.a()) {
                    case 14: 
                    case 15: {
                        if(v == v2) {
                            return -1;
                        }
                        --v2;
                        continue;
                    }
                    case 16: 
                    case 17: {
                        if(v != v2) {
                            --v2;
                            continue;
                        }
                        return 1;
                    }
                    case 18: {
                        ++v2;
                    }
                }
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence0) {
        b b0 = new b(charSequence0);
        b0.c = b0.b;
        int v = 0;
    alab1:
        while(true) {
            int v1 = v;
        label_4:
            if(b0.c <= 0) {
                return 0;
            }
            switch(b0.a()) {
                case 0: {
                    if(v == 0) {
                        return -1;
                    }
                    if(v1 != 0) {
                        goto label_4;
                    }
                    break;
                }
                case 1: 
                case 2: {
                    if(v == 0) {
                        return 1;
                    }
                    if(v1 != 0) {
                        goto label_4;
                    }
                    break;
                }
                case 9: {
                    goto label_4;
                }
                case 14: 
                case 15: {
                    break alab1;
                }
                case 16: 
                case 17: {
                    goto label_16;
                }
                case 18: {
                    ++v;
                    goto label_4;
                }
                default: {
                    if(v1 != 0) {
                        goto label_4;
                    }
                }
            }
        }
        if(v1 == v) {
            return -1;
        label_16:
            if(v1 == v) {
                return 1;
            }
        }
        --v;
        goto label_4;
    }

    public static c getInstance() {
        return new a().build();
    }

    public static c getInstance(Locale locale0) {
        return new a(locale0).build();
    }

    public static c getInstance(boolean z) {
        return new a(z).build();
    }

    public boolean getStereoReset() {
        return (this.b & 2) != 0;
    }

    public boolean isRtl(CharSequence charSequence0) {
        int v = charSequence0.length();
        return ((q)this.c).isRtl(charSequence0, 0, v);
    }

    public boolean isRtl(String s) {
        return this.isRtl(s);
    }

    public boolean isRtlContext() {
        return this.a;
    }

    public CharSequence unicodeWrap(CharSequence charSequence0) {
        return this.unicodeWrap(charSequence0, this.c, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence0, m m0) {
        return this.unicodeWrap(charSequence0, m0, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence0, m m0, boolean z) {
        String s3;
        if(charSequence0 == null) {
            return null;
        }
        boolean z1 = ((q)m0).isRtl(charSequence0, 0, charSequence0.length());
        CharSequence charSequence1 = new SpannableStringBuilder();
        String s = "";
        String s1 = c.f;
        String s2 = c.e;
        boolean z2 = this.a;
        if(this.getStereoReset() && z) {
            boolean z3 = ((q)(z1 ? t.RTL : t.LTR)).isRtl(charSequence0, 0, charSequence0.length());
            if(z2 || !z3 && c.a(charSequence0) != 1) {
                s3 = !z2 || z3 && c.a(charSequence0) != -1 ? "" : s1;
            }
            else {
                s3 = s2;
            }
            ((SpannableStringBuilder)charSequence1).append(s3);
        }
        if(z1 == z2) {
            ((SpannableStringBuilder)charSequence1).append(charSequence0);
        }
        else {
            ((SpannableStringBuilder)charSequence1).append(((char)(z1 ? 0x202B : 0x202A)));
            ((SpannableStringBuilder)charSequence1).append(charSequence0);
            ((SpannableStringBuilder)charSequence1).append('‬');
        }
        if(z) {
            boolean z4 = ((q)(z1 ? t.RTL : t.LTR)).isRtl(charSequence0, 0, charSequence0.length());
            if(!z2 && (z4 || c.b(charSequence0) == 1)) {
                s = s2;
            }
            else if(z2 && (!z4 || c.b(charSequence0) == -1)) {
                s = s1;
            }
            ((SpannableStringBuilder)charSequence1).append(s);
        }
        return charSequence1;
    }

    public CharSequence unicodeWrap(CharSequence charSequence0, boolean z) {
        return this.unicodeWrap(charSequence0, this.c, z);
    }

    public String unicodeWrap(String s) {
        return this.unicodeWrap(s, this.c, true);
    }

    public String unicodeWrap(String s, m m0) {
        return this.unicodeWrap(s, m0, true);
    }

    public String unicodeWrap(String s, m m0, boolean z) {
        return s == null ? null : this.unicodeWrap(s, m0, z).toString();
    }

    public String unicodeWrap(String s, boolean z) {
        return this.unicodeWrap(s, this.c, z);
    }
}

