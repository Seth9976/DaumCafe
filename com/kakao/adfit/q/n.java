package com.kakao.adfit.q;

import android.content.Context;
import com.kakao.adfit.common.volley.f;
import com.kakao.adfit.p.c;
import java.io.File;

public abstract class n {
    public static f a(Context context0) {
        return n.a(context0, null);
    }

    private static f a(Context context0, c c0) {
        class a implements com.kakao.adfit.q.d.c {
            private File a;
            final Context b;

            public a(Context context0) {
                this.b = context0;
                super();
                this.a = null;
            }

            @Override  // com.kakao.adfit.q.d$c
            public File get() {
                if(this.a == null) {
                    this.a = new File(this.b.getCacheDir(), "com.kakao.adfit.cache");
                }
                return this.a;
            }
        }

        f f0 = new f(new d(new a(context0.getApplicationContext())), c0);
        f0.b();
        return f0;
    }

    public static f a(Context context0, com.kakao.adfit.q.a a0) {
        return a0 == null ? n.a(context0, new g()) : n.a(context0, new b(context0, a0));
    }
}

