package okhttp3;

import Zd.c;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.T;

public final class o {
    public o(s s0) {
        super();
    }

    public final p parse(Z z0) {
        boolean z12;
        boolean z11;
        int v16;
        String s6;
        boolean z10;
        boolean z9;
        String s3;
        int v11;
        int v10;
        int v7;
        A.checkNotNullParameter(z0, "headers");
        int v = z0.size();
        int v1 = 1;
        int v2 = 0;
        String s = null;
        boolean z1 = false;
        boolean z2 = false;
        int v3 = -1;
        int v4 = -1;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        int v5 = -1;
        int v6 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        while(v2 < v) {
            String s1 = z0.name(v2);
            String s2 = z0.value(v2);
            if(N.equals(s1, "Cache-Control", true)) {
                if(s == null) {
                    s = s2;
                }
                else {
                    v1 = 0;
                }
                v7 = 0;
                goto label_30;
            }
            else if(N.equals(s1, "Pragma", true)) {
                v1 = 0;
                v7 = 0;
            label_30:
                while(v7 < s2.length()) {
                    int v8 = s2.length();
                    int v9 = v7;
                    while(true) {
                        if(v9 < v8) {
                            v10 = v;
                            v11 = v1;
                            s3 = s;
                            if(T.contains$default("=,;", s2.charAt(v9), false, 2, null)) {
                                break;
                            }
                            else {
                                ++v9;
                                v = v10;
                                v1 = v11;
                                s = s3;
                                continue;
                            }
                        }
                        v10 = v;
                        v11 = v1;
                        s3 = s;
                        v9 = s2.length();
                        break;
                    }
                    String s4 = s2.substring(v7, v9);
                    A.checkNotNullExpressionValue(s4, "this as java.lang.String…ing(startIndex, endIndex)");
                    String s5 = T.trim(s4).toString();
                    if(v9 != s2.length() && s2.charAt(v9) != 44 && s2.charAt(v9) != 59) {
                        int v12 = c.indexOfNonWhitespace(s2, v9 + 1);
                        if(v12 >= s2.length() || s2.charAt(v12) != 34) {
                            int v14 = s2.length();
                            int v15 = v12;
                            while(true) {
                                if(v15 < v14) {
                                    z9 = z4;
                                    z10 = z5;
                                    if(T.contains$default(",;", s2.charAt(v15), false, 2, null)) {
                                        break;
                                    }
                                    else {
                                        ++v15;
                                        z5 = z10;
                                        z4 = z9;
                                        continue;
                                    }
                                }
                                z9 = z4;
                                z10 = z5;
                                v15 = s2.length();
                                break;
                            }
                            String s7 = s2.substring(v12, v15);
                            A.checkNotNullExpressionValue(s7, "this as java.lang.String…ing(startIndex, endIndex)");
                            s6 = T.trim(s7).toString();
                            v7 = v15;
                        }
                        else {
                            int v13 = T.indexOf$default(s2, '\"', v12 + 1, false, 4, null);
                            s6 = s2.substring(v12 + 1, v13);
                            A.checkNotNullExpressionValue(s6, "this as java.lang.String…ing(startIndex, endIndex)");
                            v7 = v13 + 1;
                            z9 = z4;
                            z10 = z5;
                        }
                    }
                    else {
                        z9 = z4;
                        z10 = z5;
                        v7 = v9 + 1;
                        s6 = null;
                    }
                    if(N.equals("no-cache", s5, true)) {
                        z1 = true;
                    }
                    else if(N.equals("no-store", s5, true)) {
                        z2 = true;
                    }
                    else if(N.equals("max-age", s5, true)) {
                        v3 = c.toNonNegativeInt(s6, -1);
                    }
                    else if(N.equals("s-maxage", s5, true)) {
                        v4 = c.toNonNegativeInt(s6, -1);
                    }
                    else if(N.equals("private", s5, true)) {
                        z3 = true;
                    }
                    else if(N.equals("public", s5, true)) {
                        z4 = true;
                        z5 = z10;
                        goto label_122;
                    }
                    else if(N.equals("must-revalidate", s5, true)) {
                        z5 = true;
                        goto label_121;
                    }
                    else if(N.equals("max-stale", s5, true)) {
                        v5 = c.toNonNegativeInt(s6, 0x7FFFFFFF);
                    }
                    else if(N.equals("min-fresh", s5, true)) {
                        v6 = c.toNonNegativeInt(s6, -1);
                    }
                    else if(N.equals("only-if-cached", s5, true)) {
                        z6 = true;
                    }
                    else if(N.equals("no-transform", s5, true)) {
                        z7 = true;
                    }
                    else if(N.equals("immutable", s5, true)) {
                        z8 = true;
                    }
                    z5 = z10;
                label_121:
                    z4 = z9;
                label_122:
                    v = v10;
                    v1 = v11;
                    s = s3;
                }
                v16 = v;
                z11 = z5;
                z12 = z4;
            }
            else {
                v16 = v;
                z12 = z4;
                z11 = z5;
            }
            ++v2;
            z5 = z11;
            z4 = z12;
            v = v16;
        }
        return v1 == 0 ? new p(z1, z2, v3, v4, z3, z4, z5, v5, v6, z6, z7, z8, null, null) : new p(z1, z2, v3, v4, z3, z4, z5, v5, v6, z6, z7, z8, s, null);
    }
}

