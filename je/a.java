package je;

import Zd.c;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

public final class a {
    public a(s s0) {
        super();
    }

    public static final String access$binarySearch(a a0, byte[] arr_b, byte[][] arr2_b, int v) {
        int v6;
        a0.getClass();
        int v1 = arr_b.length;
        int v2 = 0;
        while(v2 < v1) {
            int v3;
            for(v3 = (v2 + v1) / 2; v3 > -1 && arr_b[v3] != 10; --v3) {
            }
            int v4 = v3 + 1;
            for(int v5 = 1; true; ++v5) {
                v6 = v4 + v5;
                if(arr_b[v6] == 10) {
                    break;
                }
            }
            int v7 = v6 - v4;
            int v8 = v;
            int v9 = 0;
            int v10 = 0;
            boolean z = false;
            int v11;
            while((v11 = (z ? 46 : c.and(arr2_b[v8][v9], ((byte)0xFF))) - c.and(arr_b[v4 + v10], ((byte)0xFF))) == 0) {
                ++v10;
                ++v9;
                if(v10 == v7) {
                    break;
                }
                if(arr2_b[v8].length == v9) {
                    if(v8 == arr2_b.length - 1) {
                        break;
                    }
                    else {
                        ++v8;
                        z = true;
                        v9 = -1;
                        continue;
                    }
                }
                z = false;
            }
            if(v11 >= 0) {
                if(v11 <= 0) {
                    int v12 = v7 - v10;
                    int v13 = arr2_b[v8].length - v9;
                    for(int v14 = v8 + 1; v14 < arr2_b.length; ++v14) {
                        v13 += arr2_b[v14].length;
                    }
                    if(v13 >= v12) {
                        if(v13 <= v12) {
                            Charset charset0 = StandardCharsets.UTF_8;
                            A.checkNotNullExpressionValue(charset0, "UTF_8");
                            return new String(arr_b, v4, v7, charset0);
                        }
                        v2 = v6 + 1;
                        continue;
                    }
                }
                else {
                    v2 = v6 + 1;
                    continue;
                }
            }
            v1 = v3;
        }
        return null;
    }

    public final PublicSuffixDatabase get() {
        return PublicSuffixDatabase.access$getInstance$cp();
    }
}

