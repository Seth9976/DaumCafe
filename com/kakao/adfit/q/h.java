package com.kakao.adfit.q;

import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView.ScaleType;
import com.kakao.adfit.common.volley.VolleyError;
import com.kakao.adfit.common.volley.e;
import com.kakao.adfit.common.volley.g.a;
import com.kakao.adfit.common.volley.g.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class h {
    static class d {
        private final e a;
        private Bitmap b;
        private VolleyError c;
        private final List d;

        public d(e e0, f h$f0) {
            super();
            ArrayList arrayList0 = new ArrayList();
            this.d = arrayList0;
            this.a = e0;
            arrayList0.add(h$f0);
        }

        public static Bitmap a(d h$d0) {
            return h$d0.b;
        }

        public static Bitmap a(d h$d0, Bitmap bitmap0) {
            h$d0.b = bitmap0;
            return bitmap0;
        }

        public VolleyError a() {
            return this.c;
        }

        public void a(VolleyError volleyError0) {
            this.c = volleyError0;
        }

        public void a(f h$f0) {
            this.d.add(h$f0);
        }

        public boolean b(f h$f0) {
            this.d.remove(h$f0);
            if(this.d.size() == 0) {
                this.a.a();
                return true;
            }
            return false;
        }
    }

    public interface com.kakao.adfit.q.h.e {
        Bitmap a(String arg1);

        void a(String arg1, Bitmap arg2);
    }

    public class f {
        private Bitmap a;
        private final g b;
        private final String c;
        private final String d;
        final h e;

        public f(h h0, Bitmap bitmap0, String s, String s1, g h$g0) {
            this.e = h0;
            super();
            this.a = bitmap0;
            this.d = s;
            this.c = s1;
            this.b = h$g0;
        }

        public static Bitmap a(f h$f0, Bitmap bitmap0) {
            h$f0.a = bitmap0;
            return bitmap0;
        }

        public static g a(f h$f0) {
            return h$f0.b;
        }

        public void a() {
            this.e.a();
            if(this.b == null) {
                return;
            }
            d h$d0 = (d)this.e.c.get(this.c);
            if(h$d0 == null) {
                d h$d1 = (d)this.e.d.get(this.c);
                if(h$d1 != null) {
                    h$d1.b(this);
                    if(h$d1.d.size() == 0) {
                        this.e.d.remove(this.c);
                    }
                }
            }
            else if(h$d0.b(this)) {
                this.e.c.remove(this.c);
            }
        }

        public Bitmap b() {
            return this.a;
        }
    }

    public interface g extends a {
        void a(f arg1, boolean arg2);
    }

    private final com.kakao.adfit.common.volley.f a;
    private final com.kakao.adfit.q.h.e b;
    private final HashMap c;
    private final HashMap d;
    private final Handler e;
    private Runnable f;

    public h(com.kakao.adfit.common.volley.f f0, com.kakao.adfit.q.h.e h$e0) {
        super();
        this.c = new HashMap();
        this.d = new HashMap();
        this.e = new Handler(Looper.getMainLooper());
        this.a = f0;
        this.b = h$e0;
    }

    private static String a(String s, int v, int v1, ImageView.ScaleType imageView$ScaleType0) {
        return "#W" + v + "#H" + v1 + "#S" + imageView$ScaleType0.ordinal() + s;
    }

    private void a() {
        if(Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ImageLoader must be invoked from the main thread.");
        }
    }

    private void a(d h$d0) {
        for(Object object0: d.b(h$d0)) {
            f h$f0 = (f)object0;
            if(f.a(h$f0) == null) {
            }
            else if(h$d0.a() == null) {
                f.a(h$f0, d.a(h$d0));
                f.a(h$f0).a(h$f0, false);
            }
            else {
                f.a(h$f0).a(h$d0.a());
            }
        }
    }

    private void a(String s, d h$d0) {
        class c implements Runnable {
            final h a;

            public c(h h0) {
                this.a = h0;
                super();
            }

            @Override
            public void run() {
                for(Object object0: h.c(this.a).values()) {
                    this.a.a(((d)object0));
                }
                h.c(this.a).clear();
                this.a.f = null;
            }
        }

        if(Thread.currentThread() == this.e.getLooper().getThread()) {
            Runnable runnable0 = this.f;
            if(runnable0 != null) {
                runnable0.run();
            }
            this.a(h$d0);
            return;
        }
        this.d.put(s, h$d0);
        if(this.f == null) {
            c h$c0 = new c(this);
            this.f = h$c0;
            this.e.postDelayed(h$c0, 0L);
        }
    }

    public e a(String s, int v, int v1, ImageView.ScaleType imageView$ScaleType0, String s1) {
        class com.kakao.adfit.q.h.a implements b {
            final String a;
            final h b;

            public com.kakao.adfit.q.h.a(h h0, String s) {
                this.b = h0;
                this.a = s;
                super();
            }

            public void a(Bitmap bitmap0) {
                this.b.a(this.a, bitmap0);
            }

            @Override  // com.kakao.adfit.common.volley.g$b
            public void a(Object object0) {
                this.a(((Bitmap)object0));
            }
        }


        class com.kakao.adfit.q.h.b implements a {
            final String a;
            final h b;

            public com.kakao.adfit.q.h.b(h h0, String s) {
                this.b = h0;
                this.a = s;
                super();
            }

            @Override  // com.kakao.adfit.common.volley.g$a
            public void a(VolleyError volleyError0) {
                this.b.a(this.a, volleyError0);
            }
        }

        return new i(s, new com.kakao.adfit.q.h.a(this, s1), v, v1, imageView$ScaleType0, Bitmap.Config.ARGB_8888, new com.kakao.adfit.q.h.b(this, s1));
    }

    public f a(String s, g h$g0) {
        return this.a(s, h$g0, 0, 0);
    }

    public f a(String s, g h$g0, int v, int v1) {
        return this.a(s, h$g0, v, v1, ImageView.ScaleType.CENTER_INSIDE);
    }

    public f a(String s, g h$g0, int v, int v1, ImageView.ScaleType imageView$ScaleType0) {
        this.a();
        String s1 = h.a(s, v, v1, imageView$ScaleType0);
        Bitmap bitmap0 = this.b.a(s1);
        if(bitmap0 != null) {
            f h$f0 = new f(this, bitmap0, s, null, null);
            h$g0.a(h$f0, true);
            return h$f0;
        }
        f h$f1 = new f(this, null, s, s1, h$g0);
        h$g0.a(h$f1, true);
        d h$d0 = (d)this.c.get(s1);
        if(h$d0 == null) {
            h$d0 = (d)this.d.get(s1);
        }
        if(h$d0 != null) {
            h$d0.a(h$f1);
            return h$f1;
        }
        e e0 = this.a(s, v, v1, imageView$ScaleType0, s1);
        this.a.a(e0);
        d h$d1 = new d(e0, h$f1);
        this.c.put(s1, h$d1);
        return h$f1;
    }

    public void a(String s, Bitmap bitmap0) {
        this.b.a(s, bitmap0);
        d h$d0 = (d)this.c.remove(s);
        if(h$d0 != null) {
            d.a(h$d0, bitmap0);
            this.a(s, h$d0);
        }
    }

    public void a(String s, VolleyError volleyError0) {
        d h$d0 = (d)this.c.remove(s);
        if(h$d0 != null) {
            h$d0.a(volleyError0);
            this.a(s, h$d0);
        }
    }
}

