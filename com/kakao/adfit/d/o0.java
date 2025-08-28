package com.kakao.adfit.d;

import U7.l;
import U7.p;
import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import com.kakao.adfit.a.g;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.State;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer;
import com.kakao.adfit.common.media.AdFitVideoAdPlayerFactory;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.t;
import com.kakao.adfit.o.c;
import com.kakao.adfit.o.d;
import java.util.List;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public abstract class o0 implements TextureView.SurfaceTextureListener {
    private final Context a;
    private final f b;
    private final String c;
    private int d;
    private int e;
    private AdFitVideoAdPlayer f;
    private final c g;
    private boolean h;
    private boolean i;
    private boolean j;

    public o0(Context context0, f x0$f0) {
        static final class com.kakao.adfit.d.o0.c extends Lambda implements l {
            final o0 a;

            public com.kakao.adfit.d.o0.c(o0 o00) {
                this.a = o00;
                super(1);
            }

            public final void a(String s) {
                A.checkNotNullParameter(s, "it");
                g.a(this.a.b()).a(s);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((String)object0));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(x0$f0, "video");
        super();
        this.a = context0;
        this.b = x0$f0;
        this.d = 0x404;
        this.e = 0x102;
        this.g = new c(x0$f0, new com.kakao.adfit.d.o0.c(this));
        d d0 = this.a(x0$f0.e().c());
        if(d0 == null) {
            this.c = "";
        }
        else {
            String s = d0.c();
            if(s == null || s.length() <= 0) {
                this.c = "";
            }
            else {
                this.c = d0.c();
                this.d = d0.d();
                this.e = d0.b();
            }
        }
        this.f = this.a();
    }

    private final AdFitVideoAdPlayer a() {
        static final class a extends Lambda implements p {
            public abstract class com.kakao.adfit.d.o0.a.a {
                public static final int[] a;

                static {
                    int[] arr_v = new int[State.values().length];
                    try {
                        arr_v[State.PREPARED.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.STARTED.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.PAUSED.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.STOPPED.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.COMPLETED.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.ERROR.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.IDLE.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.INITIALIZED.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.PREPARING.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    try {
                        arr_v[State.RELEASED.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError unused_ex) {
                    }
                    com.kakao.adfit.d.o0.a.a.a = arr_v;
                }
            }

            final AdFitVideoAdPlayer a;
            final o0 b;

            public a(AdFitVideoAdPlayer adFitVideoAdPlayer0, o0 o00) {
                this.a = adFitVideoAdPlayer0;
                this.b = o00;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, State adFitVideoAdPlayer$State0) {
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                A.checkNotNullParameter(adFitVideoAdPlayer$State0, "playerState");
                int[] arr_v = com.kakao.adfit.d.o0.a.a.a;
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 1: {
                        if(this.a.isPrepared()) {
                            int v = this.a.getVideoWidth();
                            this.b.b(v);
                            int v1 = this.a.getVideoHeight();
                            this.b.a(v1);
                            this.a.setVolume(0.0f);
                            o0.a(this.b, this.a);
                        }
                        break;
                    }
                    case 2: {
                        if(o0.a(this.b).c()) {
                            o0.a(this.b).i();
                        }
                        else {
                            o0.a(this.b).j();
                        }
                        break;
                    }
                    case 3: 
                    case 4: {
                        o0.a(this.b).g();
                        break;
                    }
                    case 5: {
                        o0.a(this.b).d();
                        break;
                    }
                    case 6: {
                        o0.a(this.b).e();
                    }
                }
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 5: 
                    case 6: {
                        if(!o0.b(this.b)) {
                            o0.a(this.b, true);
                            this.b.e();
                            return;
                        }
                        break;
                    }
                    case 10: {
                        if(!o0.b(this.b)) {
                            o0.a(this.b, true);
                            this.b.f();
                            return;
                        }
                        break;
                    }
                }
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((State)object1));
                return L.INSTANCE;
            }
        }


        static final class b extends Lambda implements p {
            final o0 a;

            public b(o0 o00) {
                this.a = o00;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, int v) {
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                o0.a(this.a).b(v);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }
        }

        AdFitVideoAdPlayer adFitVideoAdPlayer0 = AdFitVideoAdPlayerFactory.INSTANCE.create(this.a, this.c);
        adFitVideoAdPlayer0.setOnStateChanged(new a(adFitVideoAdPlayer0, this));
        adFitVideoAdPlayer0.setOnProgressChanged(new b(this));
        return adFitVideoAdPlayer0;
    }

    public static final c a(o0 o00) {
        return o00.g;
    }

    private final d a(List list0) {
        if(list0 != null) {
            d d0 = (d)s0.firstOrNull(list0);
            if(d0 != null) {
                if(list0.size() == 1) {
                    return d0;
                }
                if(!t.d(this.a)) {
                    for(Object object0: list0) {
                        d d1 = (d)object0;
                        int v = d0.b() * d0.d();
                        int v1 = d1.b() * d1.d();
                        if(v > v1 || v == v1 && d0.a() > d1.a()) {
                            d0 = d1;
                        }
                    }
                    return d0;
                }
                Point point0 = j.a(j.a(this.a), null, 2, null);
                int v2 = j.b(this.a, Math.min(point0.x, point0.y));
                for(Object object1: list0) {
                    d d2 = (d)object1;
                    int v3 = Math.abs(v2 - d0.d());
                    int v4 = Math.abs(v2 - d2.d());
                    if(v3 > v4) {
                        d0 = d2;
                    }
                    else if(v3 == v4) {
                        int v5 = d0.b() * d0.d();
                        int v6 = d2.b() * d2.d();
                        if(v5 < v6 || v5 == v6 && d0.a() < d2.a()) {
                            d0 = d2;
                        }
                    }
                }
                return d0;
            }
        }
        return null;
    }

    private final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0) {
        if(this.j) {
            return;
        }
        if(!adFitVideoAdPlayer0.isPrepared()) {
            adFitVideoAdPlayer0.prepare();
        }
        Surface surface0 = adFitVideoAdPlayer0.getSurface();
        if(surface0 != null && surface0.isValid() && this.h) {
            adFitVideoAdPlayer0.play();
        }
    }

    public static final void a(o0 o00, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
        o00.a(adFitVideoAdPlayer0);
    }

    public static final void a(o0 o00, boolean z) {
        o00.j = z;
    }

    public final void a(int v) {
        this.e = v;
    }

    public static final boolean b(o0 o00) {
        return o00.j;
    }

    public final Context b() {
        return this.a;
    }

    public final void b(int v) {
        this.d = v;
    }

    public final int c() {
        return this.e;
    }

    public final int d() {
        return this.d;
    }

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public final void h() {
        this.h = true;
        this.a(this.f);
    }

    public final void i() {
        if(!this.j) {
            this.j = true;
            this.f();
        }
        this.f.release();
        this.f.setOnStateChanged(null);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
        if(this.j) {
            return;
        }
        this.f.setSurface(new Surface(surfaceTexture0));
        if(this.h && this.j) {
            this.a(this.f);
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
        this.f.setSurface(null);
        this.i();
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
        A.checkNotNullParameter(surfaceTexture0, "surface");
        if(!this.i && this.f.isPlaying()) {
            this.i = true;
            this.g();
        }
    }
}

