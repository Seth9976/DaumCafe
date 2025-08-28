package com.kakao.adfit.common.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.kakao.adfit.p.d;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map.Entry;
import java.util.Map;

public abstract class e implements Comparable {
    interface b {
        void a(e arg1);

        void a(e arg1, g arg2);
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class c extends Enum {
        public static final enum c a;
        public static final enum c b;
        public static final enum c c;
        public static final enum c d;
        private static final c[] e;

        static {
            c.a = new c("LOW", 0);
            c.b = new c("NORMAL", 1);
            c.c = new c("HIGH", 2);
            c.d = new c("IMMEDIATE", 3);
            c.e = new c[]{c.a, c.b, c.c, c.d};
        }

        private c(String s, int v) {
            super(s, v);
        }

        private static c[] a() [...] // Inlined contents

        public static c valueOf(String s) {
            return (c)Enum.valueOf(c.class, s);
        }

        public static c[] values() {
            return (c[])c.e.clone();
        }
    }

    private final a a;
    private final int b;
    private final String c;
    private final int d;
    private final Object e;
    private com.kakao.adfit.common.volley.g.a f;
    private Integer g;
    private f h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private com.kakao.adfit.p.g n;
    private com.kakao.adfit.common.volley.a.a o;
    private b p;

    public e(int v, String s, com.kakao.adfit.common.volley.g.a g$a0) {
        super();
        this.a = a.c ? new a() : null;
        this.e = new Object();
        this.i = true;
        this.j = false;
        this.k = false;
        this.l = false;
        this.m = false;
        this.o = null;
        this.b = v;
        this.c = s;
        this.f = g$a0;
        this.a(new com.kakao.adfit.p.a());
        this.d = e.b(s);
    }

    private byte[] a(Map map0, String s) {
        StringBuilder stringBuilder0 = new StringBuilder();
        try {
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(map$Entry0.getKey() == null || map$Entry0.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", map$Entry0.getKey(), map$Entry0.getValue()));
                }
                stringBuilder0.append(URLEncoder.encode(((String)map$Entry0.getKey()), s));
                stringBuilder0.append('=');
                stringBuilder0.append(URLEncoder.encode(((String)map$Entry0.getValue()), s));
                stringBuilder0.append('&');
            }
            return stringBuilder0.toString().getBytes(s);
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
        }
        throw new RuntimeException("Encoding not supported: " + s, unsupportedEncodingException0);
    }

    public e a(com.kakao.adfit.common.volley.a.a a$a0) {
        this.o = a$a0;
        return this;
    }

    public e a(f f0) {
        this.h = f0;
        return this;
    }

    public e a(com.kakao.adfit.p.g g0) {
        this.n = g0;
        return this;
    }

    public final e a(boolean z) {
        this.i = z;
        return this;
    }

    public abstract g a(d arg1);

    public void a() {
        __monitor_enter(this.e);
        this.j = true;
        this.f = null;
        __monitor_exit(this.e);
    }

    public void a(int v) {
        f f0 = this.h;
        if(f0 != null) {
            f0.a(this, v);
        }
    }

    public void a(VolleyError volleyError0) {
        __monitor_enter(this.e);
        com.kakao.adfit.common.volley.g.a g$a0 = this.f;
        __monitor_exit(this.e);
        if(g$a0 != null) {
            g$a0.a(volleyError0);
        }
    }

    public void a(b e$b0) {
        __monitor_enter(this.e);
        this.p = e$b0;
        __monitor_exit(this.e);
    }

    public void a(g g0) {
        __monitor_enter(this.e);
        b e$b0 = this.p;
        __monitor_exit(this.e);
        if(e$b0 != null) {
            e$b0.a(this, g0);
        }
    }

    public abstract void a(Object arg1);

    public void a(String s) {
        if(a.c) {
            this.a.a(s, Thread.currentThread().getId());
        }
    }

    private static int b(String s) {
        if(!TextUtils.isEmpty(s)) {
            Uri uri0 = Uri.parse(s);
            if(uri0 != null) {
                String s1 = uri0.getHost();
                return s1 == null ? 0 : s1.hashCode();
            }
        }
        return 0;
    }

    public int b(e e0) {
        c e$c0 = this.m();
        c e$c1 = e0.m();
        return e$c0 == e$c1 ? ((int)this.g) - ((int)e0.g) : e$c1.ordinal() - e$c0.ordinal();
    }

    public VolleyError b(VolleyError volleyError0) [...] // Inlined contents

    public final e b(int v) {
        this.g = v;
        return this;
    }

    public byte[] b() {
        return null;
    }

    public String c() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    public void c(String s) {
        class com.kakao.adfit.common.volley.e.a implements Runnable {
            final String a;
            final long b;
            final e c;

            public com.kakao.adfit.common.volley.e.a(e e0, String s, long v) {
                this.c = e0;
                this.a = s;
                this.b = v;
                super();
            }

            @Override
            public void run() {
                this.c.a.a(this.a, this.b);
                this.c.a.a(this.c.toString());
            }
        }

        f f0 = this.h;
        if(f0 != null) {
            f0.c(this);
        }
        if(a.c) {
            long v = Thread.currentThread().getId();
            if(Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new com.kakao.adfit.common.volley.e.a(this, s, v));
                return;
            }
            this.a.a(s, v);
            this.a.a(this.toString());
        }
    }

    @Override
    public int compareTo(Object object0) {
        return this.b(((e)object0));
    }

    public com.kakao.adfit.common.volley.a.a d() {
        return this.o;
    }

    public String e() {
        String s = this.q();
        int v = this.g();
        return v == -1 || v == 0 ? s : Integer.toString(v) + '-' + s;
    }

    public Map f() {
        return Collections.emptyMap();
    }

    public int g() {
        return this.b;
    }

    public Map h() [...] // Inlined contents

    public String i() [...] // Inlined contents

    public byte[] j() {
        Map map0 = this.k();
        return map0 == null || map0.size() <= 0 ? null : this.a(map0, this.l());
    }

    public Map k() {
        return null;
    }

    public String l() {
        return "UTF-8";
    }

    public c m() {
        return c.b;
    }

    public com.kakao.adfit.p.g n() {
        return this.n;
    }

    public final int o() {
        return this.n().a();
    }

    public int p() {
        return this.d;
    }

    public String q() {
        return this.c;
    }

    public boolean r() {
        __monitor_enter(this.e);
        __monitor_exit(this.e);
        return this.k;
    }

    public boolean s() {
        __monitor_enter(this.e);
        __monitor_exit(this.e);
        return this.j;
    }

    public void t() {
        __monitor_enter(this.e);
        this.k = true;
        __monitor_exit(this.e);
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return (this.s() ? "[X] " : "[ ] ") + this.q() + " " + ("0x" + Integer.toHexString(this.p())) + " " + this.m() + " " + this.g;
    }

    public void u() {
        __monitor_enter(this.e);
        b e$b0 = this.p;
        __monitor_exit(this.e);
        if(e$b0 != null) {
            e$b0.a(this);
        }
    }

    public final boolean v() {
        return this.i;
    }

    public final boolean w() {
        return this.m;
    }

    public final boolean x() {
        return this.l;
    }
}

