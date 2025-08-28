package kotlin.time;

import B.e;
import U7.l;
import bd.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

public abstract class p {
    public static final int NANOS_PER_SECOND = 1000000000;
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;

    static {
        p.a = new int[]{1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
        p.b = new int[]{1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
        p.c = new int[]{3, 6};
        p.d = new int[]{1, 2, 4, 5, 7, 8};
    }

    public static final void a(StringBuilder stringBuilder0, StringBuilder stringBuilder1, int v) {
        if(v < 10) {
            stringBuilder0.append('0');
        }
        stringBuilder1.append(v);
    }

    public static final String access$formatIso(Instant instant0) {
        int[] arr_v;
        StringBuilder stringBuilder0 = new StringBuilder();
        E e0 = E.Companion.fromInstant(instant0);
        int v = e0.getYear();
        int v1 = 0;
        if(Math.abs(v) < 1000) {
            StringBuilder stringBuilder1 = new StringBuilder();
            if(v >= 0) {
                stringBuilder1.append(v + 10000);
                A.checkNotNullExpressionValue(stringBuilder1.deleteCharAt(0), "deleteCharAt(...)");
            }
            else {
                stringBuilder1.append(v - 10000);
                A.checkNotNullExpressionValue(stringBuilder1.deleteCharAt(1), "deleteCharAt(...)");
            }
            stringBuilder0.append(stringBuilder1);
        }
        else {
            if(v >= 10000) {
                stringBuilder0.append('+');
            }
            stringBuilder0.append(v);
        }
        stringBuilder0.append('-');
        p.a(stringBuilder0, stringBuilder0, e0.getMonth());
        stringBuilder0.append('-');
        p.a(stringBuilder0, stringBuilder0, e0.getDay());
        stringBuilder0.append('T');
        p.a(stringBuilder0, stringBuilder0, e0.getHour());
        stringBuilder0.append(':');
        p.a(stringBuilder0, stringBuilder0, e0.getMinute());
        stringBuilder0.append(':');
        p.a(stringBuilder0, stringBuilder0, e0.getSecond());
        if(e0.getNanosecond() != 0) {
            stringBuilder0.append('.');
            while(true) {
                arr_v = p.a;
                if(e0.getNanosecond() % arr_v[v1 + 1] != 0) {
                    break;
                }
                ++v1;
            }
            int v2 = v1 - v1 % 3;
            String s = String.valueOf(e0.getNanosecond() / arr_v[v2] + arr_v[9 - v2]);
            A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
            String s1 = s.substring(1);
            A.checkNotNullExpressionValue(s1, "substring(...)");
            stringBuilder0.append(s1);
        }
        stringBuilder0.append('Z');
        return stringBuilder0.toString();
    }

    public static final s access$parseIso(CharSequence charSequence0) {
        int v28;
        int v27;
        int v16;
        int v1;
        if(charSequence0.length() == 0) {
            return new q("An empty string is not a valid Instant", charSequence0);
        }
        int v = charSequence0.charAt(0);
        if(v == 43 || v == 45) {
            v1 = 1;
        }
        else {
            v1 = 0;
            v = 0x20;
        }
        int v2 = 0;
        int v3;
        for(v3 = v1; v3 < charSequence0.length(); ++v3) {
            int v4 = charSequence0.charAt(v3);
            if(0x30 > v4 || v4 >= 58) {
                break;
            }
            v2 = v2 * 10 + (charSequence0.charAt(v3) - 0x30);
        }
        int v5 = v3 - v1;
        if(v5 > 10) {
            return p.c(charSequence0, "Expected at most 10 digits for the year number, got " + v5 + " digits");
        }
        if(v5 == 10 && A.compare(charSequence0.charAt(v1), 50) >= 0) {
            return p.c(charSequence0, "Expected at most 9 digits for the year number or year 1000000000, got " + 10 + " digits");
        }
        if(v5 < 4) {
            return p.c(charSequence0, "The year number must be padded to 4 digits, got " + v5 + " digits");
        }
        if(v == 43 && v5 == 4) {
            return p.c(charSequence0, "The \'+\' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if(v == 0x20 && v5 != 4) {
            return p.c(charSequence0, "A \'+\' or \'-\' sign is required for year numbers longer than 4 digits");
        }
        if(v == 45) {
            v2 = -v2;
        }
        if(charSequence0.length() < v3 + 16) {
            return p.c(charSequence0, "The input string is too short");
        }
        q q0 = p.b(charSequence0, "\'-\'", v3, new a(14));
        if(q0 != null) {
            return q0;
        }
        s s0 = p.b(charSequence0, "\'-\'", v3 + 3, new a(15));
        if(s0 == null) {
            s0 = p.b(charSequence0, "\'T\' or \'t\'", v3 + 6, new a(16));
            if(s0 == null) {
                s0 = p.b(charSequence0, "\':\'", v3 + 9, new a(17));
                if(s0 == null) {
                    s0 = p.b(charSequence0, "\':\'", v3 + 12, new a(18));
                    if(s0 == null) {
                        int[] arr_v = p.b;
                        for(int v6 = 0; v6 < 10; ++v6) {
                            q q1 = p.b(charSequence0, "an ASCII digit", arr_v[v6] + v3, new a(19));
                            if(q1 != null) {
                                return q1;
                            }
                        }
                        int v7 = p.d(v3 + 1, charSequence0);
                        int v8 = p.d(v3 + 4, charSequence0);
                        int v9 = p.d(v3 + 7, charSequence0);
                        int v10 = p.d(v3 + 10, charSequence0);
                        int v11 = p.d(v3 + 13, charSequence0);
                        int v12 = v3 + 15;
                        if(charSequence0.charAt(v12) == 46) {
                            v12 = v3 + 16;
                            int v13 = 0;
                            while(v12 < charSequence0.length()) {
                                int v14 = charSequence0.charAt(v12);
                                if(0x30 > v14 || v14 >= 58) {
                                    break;
                                }
                                v13 = v13 * 10 + (charSequence0.charAt(v12) - 0x30);
                                ++v12;
                            }
                            int v15 = v12 - (v3 + 16);
                            if(1 <= v15 && v15 < 10) {
                                v16 = v13 * p.a[9 - v15];
                                goto label_71;
                            }
                            return p.c(charSequence0, "1..9 digits are supported for the fraction of the second, got " + v15 + " digits");
                        }
                        else {
                            v16 = 0;
                        }
                    label_71:
                        if(v12 >= charSequence0.length()) {
                            return p.c(charSequence0, "The UTC offset at the end of the string is missing");
                        }
                        int v17 = charSequence0.charAt(v12);
                        switch(v17) {
                            case 43: 
                            case 45: {
                                int v18 = charSequence0.length() - v12;
                                if(v18 > 9) {
                                    return p.c(charSequence0, "The UTC offset string \"" + p.e(16, charSequence0.subSequence(v12, charSequence0.length()).toString()) + "\" is too long");
                                }
                                if(v18 % 3 != 0) {
                                    return p.c(charSequence0, "Invalid UTC offset string \"" + charSequence0.subSequence(v12, charSequence0.length()).toString() + '\"');
                                }
                                int[] arr_v1 = p.c;
                                for(int v19 = 0; v19 < 2; ++v19) {
                                    int v20 = v12 + arr_v1[v19];
                                    if(v20 >= charSequence0.length()) {
                                        break;
                                    }
                                    if(charSequence0.charAt(v20) != 58) {
                                        StringBuilder stringBuilder0 = d.f(v20, "Expected \':\' at index ", ", got \'");
                                        stringBuilder0.append(charSequence0.charAt(v20));
                                        stringBuilder0.append('\'');
                                        return p.c(charSequence0, stringBuilder0.toString());
                                    }
                                }
                                int[] arr_v2 = p.d;
                                int v21 = 0;
                                while(v21 < 6) {
                                    int v22 = arr_v2[v21] + v12;
                                    if(v22 >= charSequence0.length()) {
                                        break;
                                    }
                                    int v23 = charSequence0.charAt(v22);
                                    if(0x30 <= v23 && v23 < 58) {
                                        ++v21;
                                        continue;
                                    }
                                    StringBuilder stringBuilder1 = d.f(v22, "Expected an ASCII digit at index ", ", got \'");
                                    stringBuilder1.append(charSequence0.charAt(v22));
                                    stringBuilder1.append('\'');
                                    return p.c(charSequence0, stringBuilder1.toString());
                                }
                                int v24 = p.d(v12 + 1, charSequence0);
                                int v25 = v18 <= 3 ? 0 : p.d(v12 + 4, charSequence0);
                                int v26 = v18 <= 6 ? 0 : p.d(v12 + 7, charSequence0);
                                if(v25 > 59) {
                                    return p.c(charSequence0, "Expected offset-minute-of-hour in 0..59, got " + v25);
                                }
                                if(v26 > 59) {
                                    return p.c(charSequence0, "Expected offset-second-of-minute in 0..59, got " + v26);
                                }
                                if(v24 > 17 && (v24 != 18 || v25 != 0 || v26 != 0)) {
                                    return p.c(charSequence0, "Expected an offset in -18:00..+18:00, got " + charSequence0.subSequence(v12, charSequence0.length()).toString());
                                }
                                v27 = (v17 == 45 ? -1 : 1) * (v25 * 60 + v24 * 3600 + v26);
                                goto label_119;
                            }
                            case 90: 
                            case 0x7A: {
                                if(charSequence0.length() == v12 + 1) {
                                    v27 = 0;
                                label_119:
                                    if(1 <= v7 && v7 < 13) {
                                        if(1 <= v8) {
                                            boolean z = p.isLeapYear(v2);
                                            switch(v7) {
                                                case 2: {
                                                    v28 = z ? 29 : 28;
                                                    break;
                                                }
                                                case 4: 
                                                case 6: 
                                                case 9: 
                                                case 11: {
                                                    v28 = 30;
                                                    break;
                                                }
                                                default: {
                                                    v28 = 0x1F;
                                                }
                                            }
                                            if(v8 <= v28) {
                                                if(v9 > 23) {
                                                    return p.c(charSequence0, "Expected hour in 0..23, got " + v9);
                                                }
                                                if(v10 > 59) {
                                                    return p.c(charSequence0, "Expected minute-of-hour in 0..59, got " + v10);
                                                }
                                                if(v11 > 59) {
                                                    return p.c(charSequence0, "Expected second-of-minute in 0..59, got " + v11);
                                                }
                                                E e0 = new E(v2, v7, v8, v9, v10, v11, v16);
                                                long v29 = (long)e0.getYear();
                                                long v30 = (v29 < 0L ? 365L * v29 - (v29 / -400L + (v29 / -4L - v29 / -100L)) : (v29 + 0x18FL) / 400L + ((v29 + 3L) / 4L - (v29 + 99L) / 100L) + 365L * v29) + ((long)((e0.getMonth() * 0x16F - 362) / 12)) + ((long)(e0.getDay() - 1));
                                                if(e0.getMonth() > 2) {
                                                    if(!p.isLeapYear(e0.getYear())) {
                                                        return new r((v30 - 0xAFAAAL) * 86400L + ((long)(e0.getSecond() + (e0.getMinute() * 60 + e0.getHour() * 3600))) - ((long)v27), e0.getNanosecond());
                                                    }
                                                    --v30;
                                                }
                                                return new r((v30 - 0xAFAA8L) * 86400L + ((long)(e0.getSecond() + (e0.getMinute() * 60 + e0.getHour() * 3600))) - ((long)v27), e0.getNanosecond());
                                            }
                                        }
                                        StringBuilder stringBuilder2 = e.t(v7, v2, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                        stringBuilder2.append(v8);
                                        return p.c(charSequence0, stringBuilder2.toString());
                                    }
                                    return p.c(charSequence0, "Expected a month number in 1..12, got " + v7);
                                }
                                return p.c(charSequence0, "Extra text after the instant at position " + (v12 + 1));
                            }
                            default: {
                                return p.c(charSequence0, "Expected the UTC offset at position " + v12 + ", got \'" + ((char)v17) + '\'');
                            }
                        }
                    }
                }
            }
        }
        return s0;
    }

    public static final String access$truncateForErrorMessage(CharSequence charSequence0, int v) {
        return p.e(v, charSequence0);
    }

    public static final q b(CharSequence charSequence0, String s, int v, l l0) {
        int v1 = charSequence0.charAt(v);
        return ((Boolean)l0.invoke(Character.valueOf(((char)v1)))).booleanValue() ? null : p.c(charSequence0, "Expected " + s + ", but got \'" + ((char)v1) + "\' at position " + v);
    }

    public static final q c(CharSequence charSequence0, String s) {
        StringBuilder stringBuilder0 = e.x(s, " when parsing an Instant from \"");
        stringBuilder0.append(p.e(0x40, charSequence0));
        stringBuilder0.append('\"');
        return new q(stringBuilder0.toString(), charSequence0);
    }

    public static final int d(int v, CharSequence charSequence0) {
        int v1 = charSequence0.charAt(v);
        return charSequence0.charAt(v + 1) - 0x30 + (v1 - 0x30) * 10;
    }

    public static final String e(int v, CharSequence charSequence0) {
        return charSequence0.length() > v ? charSequence0.subSequence(0, v).toString() + "..." : charSequence0.toString();
    }

    public static void isDistantFuture$annotations(Instant instant0) {
    }

    public static void isDistantPast$annotations(Instant instant0) {
    }

    public static final boolean isLeapYear(int v) {
        return (v & 3) == 0 && (v % 100 != 0 || v % 400 == 0);
    }
}

