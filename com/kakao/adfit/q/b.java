package com.kakao.adfit.q;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.n.i;
import com.kakao.adfit.p.c;
import com.kakao.adfit.p.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class b implements c {
    private final Context a;
    private final a b;
    protected final com.kakao.adfit.q.c c;

    public b(Context context0, a a0) {
        this(context0, a0, new com.kakao.adfit.q.c(0x1000));
    }

    public b(Context context0, a a0, com.kakao.adfit.q.c c0) {
        super();
        this.a = context0;
        this.b = a0;
        this.c = c0;
    }

    @Override  // com.kakao.adfit.p.c
    public d a(e e0) {
        byte[] arr_b1;
        f f1;
        IOException iOException1;
        f f0;
        String s;
        long v = SystemClock.elapsedRealtime();
        while(true) {
            Collections.emptyList();
            byte[] arr_b = null;
            try {
                Map map0 = com.kakao.adfit.q.e.a(e0.d());
                s = e0.q();
                String s1 = com.kakao.adfit.n.c.a.a(s);
                if(!TextUtils.isEmpty(s1)) {
                    map0.put("Cookie", s1);
                }
                map0.put("User-Agent", i.f(this.a));
                f0 = this.b.a(e0, map0);
            }
            catch(IOException iOException0) {
                iOException1 = iOException0;
                f1 = null;
                arr_b1 = null;
                goto label_39;
            }
            try {
                int v1 = f0.d();
                List list0 = f0.c();
                if(v1 == 304) {
                    return k.a(e0, SystemClock.elapsedRealtime() - v, list0);
                }
                InputStream inputStream0 = f0.a();
                arr_b = inputStream0 == null ? new byte[0] : k.a(inputStream0, f0.b(), this.c);
                k.a(SystemClock.elapsedRealtime() - v, e0, arr_b, v1);
                if(v1 < 200 || v1 > 299) {
                    throw new IOException();
                }
                Iterator iterator0 = list0.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        return new d(v1, arr_b, false, SystemClock.elapsedRealtime() - v, list0);
                    }
                    Object object0 = iterator0.next();
                    com.kakao.adfit.p.b b0 = (com.kakao.adfit.p.b)object0;
                    if(TextUtils.equals(b0.a(), "Set-Cookie")) {
                        String s2 = b0.b();
                        if(!TextUtils.isEmpty(s2)) {
                            com.kakao.adfit.n.c.a.a(s, s2);
                        }
                    }
                }
            }
            catch(IOException iOException2) {
                iOException1 = iOException2;
                arr_b1 = arr_b;
                f1 = f0;
            }
        label_39:
            k.a(e0, k.a(e0, iOException1, v, f1, arr_b1));
        }
    }
}

