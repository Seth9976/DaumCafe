package com.kakao.adfit.a;

import android.content.Context;
import android.os.Bundle;
import com.kakao.adfit.ads.AdListener;
import com.kakao.adfit.f.f;
import java.util.Map.Entry;
import java.util.Map;

public interface b {
    public static abstract class a {
        public static Bundle a(b b0) {
            if(b0.d().isEmpty()) {
                return null;
            }
            Bundle bundle0 = new Bundle();
            for(Object object0: b0.d().entrySet()) {
                bundle0.putString(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
            }
            return bundle0;
        }

        public static void a(b b0, int v) {
            f f0;
            try {
                f0 = f.a;
                AdListener adListener0 = b0.i();
                if(adListener0 != null) {
                    adListener0.onAdFailed(v);
                }
            }
            catch(Throwable throwable0) {
                throw f0.b(throwable0);
            }
        }

        public static void a(b b0, String s, String s1) {
            if(s == null) {
                return;
            }
            if(s1 != null) {
                b0.d().put(s, s1);
                return;
            }
            b0.d().remove(s);
        }

        public static void b(b b0) {
            f f0;
            try {
                f0 = f.a;
                AdListener adListener0 = b0.i();
                if(adListener0 != null) {
                    adListener0.onAdClicked();
                }
            }
            catch(Throwable throwable0) {
                throw f0.b(throwable0);
            }
        }

        public static void c(b b0) {
            f f0;
            try {
                f0 = f.a;
                AdListener adListener0 = b0.i();
                if(adListener0 != null) {
                    adListener0.onAdLoaded();
                }
            }
            catch(Throwable throwable0) {
                throw f0.b(throwable0);
            }
        }
    }

    Context a();

    int b();

    String c();

    Map d();

    long e();

    U7.a f();

    String g();

    String h();

    AdListener i();

    boolean j();
}

