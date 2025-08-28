package com.kakao.adfit.d;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import com.kakao.adfit.n.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class m0 implements d1 {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    public static final class b {
        private final long a;
        private final long b;

        public b(long v, long v1) {
            super();
            this.a = v;
            this.b = v1;
        }

        public static boolean a(b m0$b0, long v, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = d0.a.a().a();
            }
            return m0$b0.a(v);
        }

        public final long a() {
            return this.b;
        }

        public final boolean a(long v) {
            long v1 = this.b - v;
            return 1L <= v1 && v1 <= this.a;
        }

        public final long b() {
            return this.a;
        }
    }

    private final f a;
    private final u0 b;
    private final u0 c;
    private final u0 d;
    private final List e;
    private final long f;
    private final String g;
    private final SharedPreferences h;
    public static final a i;

    static {
        m0.i = new a(null);
    }

    public m0(Context context0, n0 n00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(n00, "imageAsset");
        this(context0, n00.d(), n00.g(), n00.c(), n00.f(), n00.e());
    }

    public m0(Context context0, h r0$h0, Bitmap bitmap0, Bitmap bitmap1, Bitmap bitmap2, List list0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(r0$h0, "motion");
        A.checkNotNullParameter(bitmap0, "videoImageBitmap");
        A.checkNotNullParameter(bitmap1, "backgroundImageBitmap");
        A.checkNotNullParameter(bitmap2, "textImageBitmap");
        A.checkNotNullParameter(list0, "objectImageBitmaps");
        super();
        this.a = x0.x.a(r0$h0.f());
        d r0$d0 = r0$h0.f().a();
        A.checkNotNull(r0$d0);
        this.b = new u0(context0, bitmap0, r0$d0);
        this.c = new u0(context0, bitmap1, r0$h0.a());
        this.d = new u0(context0, bitmap2, r0$h0.e());
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        int v = 0;
        for(Object object0: list0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(new u0(context0, ((Bitmap)object0), ((d)r0$h0.d().get(v))));
            ++v;
        }
        this.e = arrayList0;
        this.f = r0$h0.b();
        this.g = r0$h0.c();
        this.h = context0.getSharedPreferences("com.kakao.adfit.preference.motionbizboard.interval", 0);
    }

    private final b a(String s) {
        List list0 = T.split$default(s, new char[]{';'}, false, 0, 6, null);
        if(list0.size() == 2) {
            try {
                long v = Long.parseLong(((String)list0.get(0)));
                long v1 = Long.parseLong(((String)list0.get(1)));
                return v <= 0L || v1 <= 0L ? null : new b(v, v1);
            }
            catch(NumberFormatException unused_ex) {
            }
        }
        return null;
    }

    private final void a(SharedPreferences sharedPreferences0, String s) {
        sharedPreferences0.edit().remove(s).apply();
    }

    private final void a(SharedPreferences sharedPreferences0, String s, b m0$b0) {
        SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
        String s1 = m0$b0.b() + ';' + m0$b0.a();
        A.checkNotNullExpressionValue(s1, "StringBuilder().apply(builderAction).toString()");
        sharedPreferences$Editor0.putString(s, s1).apply();
    }

    public final u0 a() {
        return this.c;
    }

    private final b b(SharedPreferences sharedPreferences0, String s) {
        String s1 = sharedPreferences0.getString(s, null);
        return s1 == null ? null : this.a(s1);
    }

    public final List b() {
        return this.e;
    }

    public final u0 c() {
        return this.d;
    }

    public final f d() {
        return this.a;
    }

    public final u0 e() {
        return this.b;
    }

    public final boolean f() {
        if(this.g != null && !T.isBlank(this.g) == 1 && this.h.contains(this.g)) {
            A.checkNotNullExpressionValue(this.h, "pref");
            b m0$b0 = this.b(this.h, this.g);
            if(m0$b0 != null && b.a(m0$b0, 0L, 1, null)) {
                return false;
            }
            A.checkNotNullExpressionValue(this.h, "pref");
            this.a(this.h, this.g);
        }
        return true;
    }

    public final void g() {
        if(this.g != null && !T.isBlank(this.g) == 1 && this.f > 0L) {
            long v = d0.a.a().a();
            A.checkNotNullExpressionValue(this.h, "pref");
            b m0$b0 = new b(this.f, v + this.f);
            this.a(this.h, this.g, m0$b0);
            Map map0 = this.h.getAll();
            if(map0.size() >= 50) {
                HashMap hashMap0 = new HashMap();
                A.checkNotNullExpressionValue(map0, "map");
                for(Object object0: map0.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object0;
                    Object object1 = map$Entry0.getValue();
                    b m0$b1 = null;
                    String s = object1 instanceof String ? ((String)object1) : null;
                    if(s != null) {
                        m0$b1 = this.a(s);
                    }
                    if(m0$b1 != null && m0$b1.a(v)) {
                        Object object2 = map$Entry0.getKey();
                        A.checkNotNullExpressionValue(object2, "it.key");
                        hashMap0.put(object2, s);
                    }
                }
                SharedPreferences.Editor sharedPreferences$Editor0 = this.h.edit().clear();
                for(Object object3: hashMap0.entrySet()) {
                    sharedPreferences$Editor0.putString(((String)((Map.Entry)object3).getKey()), ((String)((Map.Entry)object3).getValue()));
                }
                sharedPreferences$Editor0.apply();
            }
        }
    }
}

