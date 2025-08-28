package com.kakao.adfit.d;

import U7.l;
import U7.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioFocusRequest.Builder;
import android.media.AudioFocusRequest;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioManager;
import android.view.Surface;
import com.kakao.adfit.a.g;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.State;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer;
import com.kakao.adfit.common.media.AdFitVideoAdPlayerFactory;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.t;
import com.kakao.adfit.o.c;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

public abstract class r1 implements AudioManager.OnAudioFocusChangeListener, f0 {
    private final Context a;
    private final e0 b;
    private b c;
    private final f d;
    private final String e;
    private Drawable f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float k;
    private boolean l;
    private final String m;
    private final Integer n;
    private AdFitVideoAdPlayer o;
    private final c p;
    private boolean q;
    private final AudioManager r;
    private AudioFocusRequest s;
    private boolean t;

    public r1(Context context0, e0 e00, q1 q10) {
        public static final class com.kakao.adfit.d.r1.c implements com.kakao.adfit.d.v0.c {
            final q1 a;
            final r1 b;

            public com.kakao.adfit.d.r1.c(q1 q10, r1 r10) {
                this.a = q10;
                this.b = r10;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                a.a(this, s);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                this.a.a(bitmap0);
                this.a.a(null);
                BitmapDrawable bitmapDrawable0 = new BitmapDrawable(this.b.F().getResources(), bitmap0);
                this.b.a(bitmapDrawable0);
                this.b.G().updateVideoAdImage();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, k k0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(k0, "loadingDisposer");
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
            }
        }


        static final class d extends Lambda implements l {
            final r1 a;

            public d(r1 r10) {
                this.a = r10;
                super(1);
            }

            public final void a(String s) {
                A.checkNotNullParameter(s, "it");
                g.a(this.a.F()).a(s);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((String)object0));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(e00, "view");
        A.checkNotNullParameter(q10, "videoAd");
        super();
        this.a = context0;
        this.b = e00;
        this.c = b.b;
        f x0$f0 = q10.e();
        this.d = x0$f0;
        this.g = 16;
        this.h = 9;
        this.i = x0$f0.a();
        com.kakao.adfit.d.r0.k r0$k0 = q10.c();
        Integer integer0 = null;
        this.m = r0$k0 == null ? null : r0$k0.c();
        com.kakao.adfit.d.r0.k r0$k1 = q10.c();
        if(r0$k1 != null) {
            JSONObject jSONObject0 = r0$k1.a();
            if(jSONObject0 != null) {
                String s = jSONObject0.optString("color");
                if(s != null) {
                    integer0 = this.a(s);
                }
            }
        }
        this.n = integer0;
        c c0 = new c(x0$f0, new d(this));
        this.p = c0;
        Object object0 = context0.getSystemService("audio");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.media.AudioManager");
        this.r = (AudioManager)object0;
        com.kakao.adfit.o.d d0 = this.a(x0$f0.e().c());
        String s1 = "";
        if(d0 == null) {
            this.e = "";
        }
        else {
            String s2 = d0.c();
            if(s2 != null) {
                s1 = s2;
            }
            this.e = s1;
            this.g = d0.d();
            this.h = d0.b();
        }
        this.o = this.E();
        if(c0.c() && c0.b()) {
            c0.l();
        }
        Bitmap bitmap0 = q10.f();
        if(bitmap0 != null) {
            this.a(new BitmapDrawable(this.F().getResources(), bitmap0));
            this.G().updateVideoAdImage();
            return;
        }
        com.kakao.adfit.d.x0.b x0$b0 = q10.e().b();
        if(x0$b0 != null) {
            String s3 = x0$b0.b();
            if(s3 != null) {
                v0 v00 = q10.d();
                if(v00 == null) {
                    v00 = new v0(context0, s3);
                    q10.a(v00);
                }
                v00.a(s3, new com.kakao.adfit.d.r1.c(q10, this));
            }
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public Drawable A() {
        return this.f;
    }

    @Override  // com.kakao.adfit.d.d0
    public int B() {
        return this.j;
    }

    private final void C() {
        try {
            if(!this.t) {
                return;
            }
            this.t = false;
            AudioFocusRequest audioFocusRequest0 = this.s;
            if(audioFocusRequest0 != null) {
                this.r.abandonAudioFocusRequest(audioFocusRequest0);
            }
        }
        catch(Exception exception0) {
            com.kakao.adfit.n.f.b(("Failed to abandon audio focus. : " + exception0));
            com.kakao.adfit.f.f.a.a(exception0);
        }
    }

    private final void D() {
        this.J();
        this.I();
    }

    private final AdFitVideoAdPlayer E() {
        static final class com.kakao.adfit.d.r1.a extends Lambda implements p {
            public abstract class com.kakao.adfit.d.r1.a.a {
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
                    com.kakao.adfit.d.r1.a.a.a = arr_v;
                }
            }

            final r1 a;
            final AdFitVideoAdPlayer b;

            public com.kakao.adfit.d.r1.a(r1 r10, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
                this.a = r10;
                this.b = adFitVideoAdPlayer0;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, State adFitVideoAdPlayer$State0) {
                b d0$b0;
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                A.checkNotNullParameter(adFitVideoAdPlayer$State0, "playerState");
                if(r1.e(this.a) && adFitVideoAdPlayer$State0 != State.STARTED) {
                    this.b.setVolume(0.0f);
                    r1.a(this.a);
                }
                if(this.a.z() && !this.b.isPrepared()) {
                    this.a.b(false);
                }
                int[] arr_v = com.kakao.adfit.d.r1.a.a.a;
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 1: {
                        if(this.b.isPrepared()) {
                            int v = this.b.getVideoWidth();
                            this.a.d(v);
                            int v1 = this.b.getVideoHeight();
                            this.a.b(v1);
                            this.a.G().updateVideoAdSize();
                            boolean z = this.b.getHasAudioTrack();
                            this.a.b(z);
                            if(!this.a.z() && this.a.y() > 0.0f) {
                                r1.f(this.a);
                            }
                            int v2 = this.b.getDuration();
                            if(this.a.e() != v2) {
                                this.a.a(v2);
                                r1.d(this.a).a(v2);
                                r1.c(this.a).a(v2);
                                this.a.G().updateVideoAdProgress();
                            }
                            int v3 = this.a.B();
                            if(v3 > 0) {
                                this.b.seekTo(v3);
                            }
                            r1.a(this.a, this.b);
                        }
                        break;
                    }
                    case 2: {
                        if(r1.c(this.a).c()) {
                            r1.c(this.a).i();
                        }
                        else {
                            r1.c(this.a).j();
                        }
                        break;
                    }
                    case 3: 
                    case 4: {
                        r1.c(this.a).g();
                        break;
                    }
                    case 5: {
                        r1.c(this.a).d();
                        break;
                    }
                    case 6: {
                        r1.c(this.a).e();
                    }
                }
                r1 r10 = this.a;
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 2: {
                        d0$b0 = b.d;
                        break;
                    }
                    case 3: {
                        d0$b0 = b.e;
                        break;
                    }
                    case 6: {
                        d0$b0 = b.g;
                        break;
                    }
                    case 1: 
                    case 7: 
                    case 8: {
                        d0$b0 = b.b;
                        break;
                    }
                    case 9: {
                        d0$b0 = b.c;
                        break;
                    }
                    case 4: 
                    case 5: 
                    case 10: {
                        d0$b0 = b.f;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                r10.a(d0$b0);
                this.a.G().updateVideoAdViewState();
                if(this.a.a() == b.f) {
                    r1.b(this.a);
                }
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((State)object1));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.r1.b extends Lambda implements p {
            final r1 a;

            public com.kakao.adfit.d.r1.b(r1 r10) {
                this.a = r10;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, int v) {
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                this.a.c(v);
                r1.c(this.a).b(v);
                this.a.G().updateVideoAdProgress();
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }
        }

        AdFitVideoAdPlayer adFitVideoAdPlayer0 = AdFitVideoAdPlayerFactory.INSTANCE.create(this.a, this.e);
        adFitVideoAdPlayer0.setOnStateChanged(new com.kakao.adfit.d.r1.a(this, adFitVideoAdPlayer0));
        adFitVideoAdPlayer0.setOnProgressChanged(new com.kakao.adfit.d.r1.b(this));
        return adFitVideoAdPlayer0;
    }

    public final Context F() {
        return this.a;
    }

    public final e0 G() {
        return this.b;
    }

    // 去混淆评级： 低(30)
    private final boolean H() {
        return this.q && !this.b.a() && !this.a(this.o);
    }

    public abstract void I();

    public void J() {
        this.o.release();
        this.o.setOnStateChanged(null);
        this.o.setOnProgressChanged(null);
    }

    private final void K() {
        if(this.t) {
            return;
        }
        try {
            this.t = true;
            AudioFocusRequest audioFocusRequest0 = this.s;
            if(audioFocusRequest0 == null) {
                audioFocusRequest0 = new AudioFocusRequest.Builder(2).setOnAudioFocusChangeListener(this).build();
                A.checkNotNull(audioFocusRequest0);
            }
            if(this.r.requestAudioFocus(audioFocusRequest0) != 1) {
                com.kakao.adfit.n.f.e("Failed to request audio focus.");
                this.t = false;
            }
        }
        catch(Exception exception0) {
            this.t = false;
            com.kakao.adfit.n.f.b(("Failed to request audio focus. : " + exception0));
            com.kakao.adfit.f.f.a.a(exception0);
        }
        if(!this.t) {
            try {
                AudioFocusRequest audioFocusRequest1 = this.s;
                if(audioFocusRequest1 != null) {
                    this.r.abandonAudioFocusRequest(audioFocusRequest1);
                }
            }
            catch(Exception unused_ex) {
            }
        }
    }

    private final void L() {
        this.a(0.0f);
        this.o.setVolume(0.0f);
        this.C();
        this.b.updateVideoAdVolume();
    }

    private final com.kakao.adfit.o.d a(List list0) {
        if(list0 != null) {
            com.kakao.adfit.o.d d0 = (com.kakao.adfit.o.d)s0.firstOrNull(list0);
            if(d0 != null) {
                if(list0.size() == 1) {
                    return d0;
                }
                if(!t.d(this.a)) {
                    for(Object object0: list0) {
                        com.kakao.adfit.o.d d1 = (com.kakao.adfit.o.d)object0;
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
                    com.kakao.adfit.o.d d2 = (com.kakao.adfit.o.d)object1;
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

    private final Integer a(String s) {
        try {
            return Color.parseColor(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    public static final void a(r1 r10) {
        r10.C();
    }

    public static void a(r1 r10, float f, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: turnOnSound");
        }
        if((v & 1) != 0) {
            f = 1.0f;
        }
        r10.b(f);
    }

    public static final void a(r1 r10, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
        r10.b(adFitVideoAdPlayer0);
    }

    private final boolean a(AdFitVideoAdPlayer adFitVideoAdPlayer0) {
        State adFitVideoAdPlayer$State0 = adFitVideoAdPlayer0.getState();
        return adFitVideoAdPlayer$State0 == State.COMPLETED || adFitVideoAdPlayer$State0 == State.RELEASED || adFitVideoAdPlayer$State0 == State.ERROR;
    }

    @Override  // com.kakao.adfit.d.d0
    public b a() {
        return this.c;
    }

    @Override  // com.kakao.adfit.d.d0
    public void a(float f) {
        if(this.k != f) {
            this.k = f;
            if(f > 0.0f) {
                this.b(f);
                return;
            }
            this.L();
        }
    }

    public void a(int v) {
        this.i = v;
    }

    public void a(Drawable drawable0) {
        this.f = drawable0;
    }

    @Override  // com.kakao.adfit.d.d0
    public void a(Surface surface0) {
        A.checkNotNullParameter(surface0, "surface");
        this.o.setSurface(surface0);
        this.b(this.o);
    }

    public void a(b d0$b0) {
        A.checkNotNullParameter(d0$b0, "<set-?>");
        this.c = d0$b0;
    }

    public void a(boolean z) {
        if(this.q == z) {
            return;
        }
        this.q = z;
        if(z) {
            if(!this.o.isPlaying() && this.y() > 0.0f) {
                this.L();
            }
            this.b(this.o);
            return;
        }
        this.o.pause();
    }

    private final void b(float f) {
        this.a(f);
        if(this.o.isPrepared()) {
            if(!this.z()) {
                this.L();
                return;
            }
            if(this.o.isPlaying()) {
                if(!this.t) {
                    this.K();
                    if(!this.t) {
                        this.L();
                        return;
                    }
                }
                this.o.setVolume(f);
            }
        }
        this.b.updateVideoAdVolume();
    }

    private final void b(AdFitVideoAdPlayer adFitVideoAdPlayer0) {
        if(!adFitVideoAdPlayer0.isPrepared()) {
            adFitVideoAdPlayer0.prepare();
        }
        Surface surface0 = adFitVideoAdPlayer0.getSurface();
        if(surface0 != null && surface0.isValid() && this.H()) {
            if(this.y() <= 0.0f) {
                adFitVideoAdPlayer0.setVolume(0.0f);
            }
            else if(this.z()) {
                if(!this.t) {
                    this.K();
                }
                if(this.t) {
                    adFitVideoAdPlayer0.setVolume(1.0f);
                }
                else {
                    this.L();
                }
            }
            else {
                this.L();
            }
            adFitVideoAdPlayer0.play();
        }
    }

    public static final void b(r1 r10) {
        r10.D();
    }

    @Override  // com.kakao.adfit.d.b0
    public String b() {
        return this.m;
    }

    public final void b(int v) {
        this.h = v;
    }

    public void b(boolean z) {
        this.l = z;
    }

    public static final c c(r1 r10) {
        return r10.p;
    }

    public void c(int v) {
        this.j = v;
    }

    @Override  // com.kakao.adfit.d.d0
    public boolean c() {
        return this.o.isPrepared();
    }

    public static final f d(r1 r10) {
        return r10.d;
    }

    @Override  // com.kakao.adfit.d.b0
    public Integer d() {
        return this.n;
    }

    public final void d(int v) {
        this.g = v;
    }

    public static final boolean e(r1 r10) {
        return r10.t;
    }

    @Override  // com.kakao.adfit.d.d0
    public int e() {
        return this.i;
    }

    public static final void f(r1 r10) {
        r10.L();
    }

    @Override  // com.kakao.adfit.d.d0
    public void g() {
        this.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public final int getVideoHeight() {
        return this.h;
    }

    @Override  // com.kakao.adfit.d.d0
    public final int getVideoWidth() {
        return this.g;
    }

    @Override  // com.kakao.adfit.d.d0
    public void h() {
        this.p.k();
        r1.a(this, 0.0f, 1, null);
    }

    @Override  // com.kakao.adfit.d.d0
    public int j() {
        return com.kakao.adfit.d.f0.a.a(this);
    }

    @Override  // com.kakao.adfit.d.d0
    public void l() {
        this.o.setSurface(null);
        this.o.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public void m() {
        this.p.h();
        this.play();
    }

    @Override  // com.kakao.adfit.d.r
    public void n() {
        if(this.o.isPrepared()) {
            this.b(this.o);
        }
    }

    @Override  // android.media.AudioManager$OnAudioFocusChangeListener
    public void onAudioFocusChange(int v) {
        switch(v) {
            case -3: {
                if(this.t) {
                    this.o.setVolume(this.y() * 0.1f);
                }
                break;
            }
            case -2: 
            case -1: {
                if(this.t && this.o.isPlaying()) {
                    this.pause();
                    return;
                }
                this.o.setVolume(0.0f);
                return;
            }
            case 1: 
            case 2: 
            case 3: {
                if(this.t) {
                    this.o.setVolume(this.y());
                    return;
                }
                break;
            }
        }
    }

    @Override  // com.kakao.adfit.d.r
    public void p() {
        this.D();
    }

    @Override  // com.kakao.adfit.d.d0
    public void pause() {
        this.o.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public void play() {
        this.b(this.o);
    }

    @Override  // com.kakao.adfit.d.r
    public void r() {
        if(this.o.getState() != State.RELEASED) {
            this.J();
        }
        b d0$b0 = b.f;
        if(this.a() != d0$b0) {
            this.a(d0$b0);
            this.b.updateVideoAdViewState();
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public void s() {
        if(this.o.getState() != State.ERROR) {
            return;
        }
        Surface surface0 = this.o.getSurface();
        this.o.setSurface(null);
        this.o.setOnStateChanged(null);
        this.o.setOnProgressChanged(null);
        this.o.release();
        AdFitVideoAdPlayer adFitVideoAdPlayer0 = this.E();
        this.o = adFitVideoAdPlayer0;
        adFitVideoAdPlayer0.setSurface(surface0);
        this.b(this.o);
    }

    @Override  // com.kakao.adfit.d.d0
    public void t() {
        this.p.f();
        this.L();
    }

    @Override  // com.kakao.adfit.d.r
    public void x() {
        if(this.o.isPlaying()) {
            this.o.pause();
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public float y() {
        return this.k;
    }

    @Override  // com.kakao.adfit.d.d0
    public boolean z() {
        return this.l;
    }
}

