package com.airbnb.lottie.parser.moshi;

import java.io.IOException;
import okio.ByteString;
import okio.S;
import okio.l;

public final class a {
    public final String[] a;
    public final S b;

    public a(String[] arr_s, S s0) {
        super();
        this.a = arr_s;
        this.b = s0;
    }

    public static a of(String[] arr_s) {
        String s2;
        int v3;
        int v2;
        String[] arr_s1;
        String s;
        try {
            ByteString[] arr_byteString = new ByteString[arr_s.length];
            l l0 = new l();
            for(int v = 0; true; ++v) {
                if(v >= arr_s.length) {
                    return new a(((String[])arr_s.clone()), S.of(arr_byteString));
                }
                s = arr_s[v];
                arr_s1 = b.f;
                l0.writeByte(34);
                int v1 = s.length();
                v2 = 0;
                v3 = 0;
            label_11:
                if(v2 < v1) {
                    break;
                }
                if(v3 < v1) {
                    l0.writeUtf8(s, v3, v1);
                }
                l0.writeByte(34);
                l0.readByte();
                arr_byteString[v] = l0.readByteString();
            }
            int v4 = s.charAt(v2);
            if(v4 < 0x80) {
                String s1 = arr_s1[v4];
                if(s1 != null) {
                    s2 = s1;
                    goto label_33;
                }
            }
            else {
                switch(v4) {
                    case 0x2028: {
                        s2 = "\\u2028";
                        break;
                    }
                    case 0x2029: {
                        s2 = "\\u2029";
                        break;
                    }
                    default: {
                        ++v2;
                        goto label_11;
                    }
                }
            label_33:
                if(v3 < v2) {
                    l0.writeUtf8(s, v3, v2);
                }
                l0.writeUtf8(s2);
                v3 = v2 + 1;
            }
            ++v2;
            goto label_11;
        }
        catch(IOException iOException0) {
        }
        throw new AssertionError(iOException0);
    }
}

