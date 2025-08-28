package com.kakao.adfit.d;

import U7.l;
import U7.p;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.media.AudioFocusRequest.Builder;
import android.media.AudioFocusRequest;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.media.AudioManager;
import android.view.Surface;
import com.kakao.adfit.a.g;
import com.kakao.adfit.ads.media.NativeAdVideoPlayPolicy;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer.State;
import com.kakao.adfit.common.media.AdFitVideoAdPlayer;
import com.kakao.adfit.common.media.AdFitVideoAdPlayerFactory;
import com.kakao.adfit.n.j;
import com.kakao.adfit.n.t;
import com.kakao.adfit.o.c;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class s1 implements AudioManager.OnAudioFocusChangeListener, g0 {
    private final Context a;
    private final c0 b;
    private final f c;
    private final NativeAdVideoPlayPolicy d;
    private b e;
    private final String f;
    private Drawable g;
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private boolean m;
    private AdFitVideoAdPlayer n;
    private boolean o;
    private final c p;
    private boolean q;
    private boolean r;
    private final AudioManager s;
    private AudioFocusRequest t;
    private boolean u;

    public s1(Context context0, c0 c00, f x0$f0, NativeAdVideoPlayPolicy nativeAdVideoPlayPolicy0) {
        static final class d extends Lambda implements l {
            final s1 a;

            public d(s1 s10) {
                this.a = s10;
                super(1);
            }

            public final void a(String s) {
                A.checkNotNullParameter(s, "it");
                g.a(s1.b(this.a)).a(s);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((String)object0));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(c00, "view");
        A.checkNotNullParameter(x0$f0, "video");
        A.checkNotNullParameter(nativeAdVideoPlayPolicy0, "policy");
        super();
        this.a = context0;
        this.b = c00;
        this.c = x0$f0;
        this.d = nativeAdVideoPlayPolicy0;
        this.e = b.b;
        this.h = 16;
        this.i = 9;
        this.j = x0$f0.a();
        this.k = x0$f0.d();
        this.l = x0$f0.c() ? 0.0f : 1.0f;
        c c0 = new c(x0$f0, new d(this));
        this.p = c0;
        Object object0 = context0.getSystemService("audio");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.media.AudioManager");
        this.s = (AudioManager)object0;
        com.kakao.adfit.o.d d0 = this.a(x0$f0.e().c());
        String s = "";
        if(d0 == null) {
            this.f = "";
        }
        else {
            String s1 = d0.c();
            if(s1 != null) {
                s = s1;
            }
            this.f = s;
            this.h = d0.d();
            this.i = d0.b();
        }
        this.n = this.d();
        if(c0.c() && c0.b()) {
            c0.l();
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public Drawable A() {
        return this.g;
    }

    @Override  // com.kakao.adfit.d.d0
    public int B() {
        return this.k;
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

    public static void a(s1 s10, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = 1.0f;
        }
        s10.b(f);
    }

    @Override  // com.kakao.adfit.d.d0
    public b a() {
        return this.e;
    }

    @Override  // com.kakao.adfit.d.d0
    public void a(float f) {
        if(this.l != f) {
            this.l = f;
            if(f > 0.0f) {
                this.c.a(false);
                this.b(f);
                return;
            }
            this.c.a(true);
            this.n();
        }
    }

    public void a(Drawable drawable0) {
        if(!A.areEqual(this.g, drawable0)) {
            this.g = drawable0;
            this.b.updateVideoAdImage();
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public void a(Surface surface0) {
        A.checkNotNullParameter(surface0, "surface");
        this.n.setSurface(surface0);
        if(this.o) {
            this.play();
        }
    }

    public void a(boolean z, boolean z1) {
        if(this.q == z && this.r == z1) {
            return;
        }
        this.q = z;
        this.r = z1;
        if(z) {
            if(this.o) {
                this.play();
                return;
            }
            if(z1 && (this.d.getAutoPlayEnabled() || this.d.getWifiAutoPlayEnabled() && t.d(this.a))) {
                if(!this.n.isPlaying() && this.y() > 0.0f) {
                    this.n();
                }
                this.play();
            }
        }
        else {
            this.pause();
        }
    }

    public static final Context b(s1 s10) {
        return s10.a;
    }

    private final void b() {
        try {
            if(!this.u) {
                return;
            }
            this.u = false;
            AudioFocusRequest audioFocusRequest0 = this.t;
            if(audioFocusRequest0 != null) {
                this.s.abandonAudioFocusRequest(audioFocusRequest0);
            }
        }
        catch(Exception exception0) {
            com.kakao.adfit.n.f.b(("Failed to abandon audio focus. : " + exception0));
            com.kakao.adfit.f.f.a.a(exception0);
        }
    }

    private final void b(float f) {
        this.a(f);
        if(this.n.isPrepared()) {
            if(!this.z()) {
                this.n();
                return;
            }
            if(this.n.isPlaying()) {
                if(!this.u) {
                    this.k();
                    if(!this.u) {
                        this.n();
                        return;
                    }
                }
                this.n.setVolume(f);
            }
        }
        this.b.updateVideoAdVolume();
    }

    @Override  // com.kakao.adfit.d.d0
    public boolean c() {
        return this.n.isPrepared();
    }

    private final AdFitVideoAdPlayer d() {
        static final class a extends Lambda implements p {
            public abstract class com.kakao.adfit.d.s1.a.a {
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
                    com.kakao.adfit.d.s1.a.a.a = arr_v;
                }
            }

            final s1 a;
            final AdFitVideoAdPlayer b;

            public a(s1 s10, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
                this.a = s10;
                this.b = adFitVideoAdPlayer0;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, State adFitVideoAdPlayer$State0) {
                b d0$b0;
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                A.checkNotNullParameter(adFitVideoAdPlayer$State0, "playerState");
                if(s1.g(this.a) && adFitVideoAdPlayer$State0 != State.STARTED) {
                    this.b.setVolume(0.0f);
                    this.a.b();
                }
                if(this.a.z() && !this.b.isPrepared()) {
                    this.a.m = false;
                }
                int[] arr_v = com.kakao.adfit.d.s1.a.a.a;
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 1: {
                        if(this.b.isPrepared()) {
                            int v = this.b.getVideoWidth();
                            s1.d(this.a, v);
                            int v1 = this.b.getVideoHeight();
                            this.a.i = v1;
                            s1.f(this.a).updateVideoAdSize();
                            boolean z = this.b.getHasAudioTrack();
                            this.a.m = z;
                            if(!this.a.z() && this.a.y() > 0.0f) {
                                s1.h(this.a);
                            }
                            int v2 = this.b.getDuration();
                            if(this.a.e() != v2) {
                                this.a.j = v2;
                                s1.e(this.a).a(v2);
                                s1.d(this.a).a(v2);
                                s1.f(this.a).updateVideoAdProgress();
                            }
                            int v3 = this.a.B();
                            if(v3 > 0) {
                                this.b.seekTo(v3);
                            }
                            if(this.a.o) {
                                this.a.play();
                            }
                        }
                        break;
                    }
                    case 2: {
                        if(s1.d(this.a).c()) {
                            s1.d(this.a).i();
                        }
                        else {
                            s1.d(this.a).j();
                        }
                        break;
                    }
                    case 3: 
                    case 4: {
                        s1.d(this.a).g();
                        break;
                    }
                    case 5: {
                        s1.e(this.a).b(0);
                        s1.d(this.a).d();
                        break;
                    }
                    case 6: {
                        s1.d(this.a).e();
                    }
                }
                s1 s10 = this.a;
                switch(arr_v[adFitVideoAdPlayer$State0.ordinal()]) {
                    case 1: {
                        d0$b0 = this.a.o ? b.c : b.b;
                        break;
                    }
                    case 2: {
                        d0$b0 = this.b.isBuffering() ? b.c : b.d;
                        break;
                    }
                    case 3: {
                        d0$b0 = b.e;
                        break;
                    }
                    case 5: {
                        d0$b0 = b.f;
                        break;
                    }
                    case 6: {
                        d0$b0 = b.g;
                        break;
                    }
                    case 4: 
                    case 7: 
                    case 8: {
                        d0$b0 = b.b;
                        break;
                    }
                    case 9: {
                        d0$b0 = b.c;
                        break;
                    }
                    case 10: {
                        d0$b0 = b.a;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                s10.e = d0$b0;
                s1.f(this.a).updateVideoAdViewState();
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((State)object1));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.s1.b extends Lambda implements p {
            final s1 a;
            final AdFitVideoAdPlayer b;

            public com.kakao.adfit.d.s1.b(s1 s10, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
                this.a = s10;
                this.b = adFitVideoAdPlayer0;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, boolean z) {
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                if(z) {
                    if(this.a.a() == b.d) {
                        this.a.e = b.c;
                        s1.f(this.a).updateVideoAdViewState();
                    }
                }
                else if(this.a.a() == b.c && this.b.getState() == State.STARTED) {
                    this.a.e = b.d;
                    s1.f(this.a).updateVideoAdViewState();
                }
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((Boolean)object1).booleanValue());
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.d.s1.c extends Lambda implements p {
            final s1 a;
            final AdFitVideoAdPlayer b;

            public com.kakao.adfit.d.s1.c(s1 s10, AdFitVideoAdPlayer adFitVideoAdPlayer0) {
                this.a = s10;
                this.b = adFitVideoAdPlayer0;
                super(2);
            }

            public final void a(AdFitVideoAdPlayer adFitVideoAdPlayer0, int v) {
                A.checkNotNullParameter(adFitVideoAdPlayer0, "<anonymous parameter 0>");
                this.a.k = v;
                if(this.b.getState() != State.COMPLETED) {
                    s1.e(this.a).b(v);
                }
                s1.d(this.a).b(v);
                s1.f(this.a).updateVideoAdProgress();
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.a(((AdFitVideoAdPlayer)object0), ((Number)object1).intValue());
                return L.INSTANCE;
            }
        }

        AdFitVideoAdPlayer adFitVideoAdPlayer0 = AdFitVideoAdPlayerFactory.INSTANCE.create(this.a, this.f);
        adFitVideoAdPlayer0.setOnStateChanged(new a(this, adFitVideoAdPlayer0));
        adFitVideoAdPlayer0.setOnBufferingStateChanged(new com.kakao.adfit.d.s1.b(this, adFitVideoAdPlayer0));
        adFitVideoAdPlayer0.setOnProgressChanged(new com.kakao.adfit.d.s1.c(this, adFitVideoAdPlayer0));
        return adFitVideoAdPlayer0;
    }

    public static final c d(s1 s10) {
        return s10.p;
    }

    public static final void d(s1 s10, int v) {
        s10.h = v;
    }

    public static final f e(s1 s10) {
        return s10.c;
    }

    @Override  // com.kakao.adfit.d.d0
    public int e() {
        return this.j;
    }

    public static final c0 f(s1 s10) {
        return s10.b;
    }

    public void f() {
        this.n.release();
        this.n.setOnStateChanged(null);
        this.n.setOnProgressChanged(null);
    }

    public static final boolean g(s1 s10) {
        return s10.u;
    }

    @Override  // com.kakao.adfit.d.d0
    public void g() {
        this.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public int getVideoHeight() {
        return this.i;
    }

    @Override  // com.kakao.adfit.d.d0
    public int getVideoWidth() {
        return this.h;
    }

    public static final void h(s1 s10) {
        s10.n();
    }

    @Override  // com.kakao.adfit.d.d0
    public void h() {
        this.p.k();
        s1.a(this, 0.0f, 1, null);
    }

    @Override  // com.kakao.adfit.d.x
    public int i() {
        return 2;
    }

    private final void k() {
        if(this.u) {
            return;
        }
        try {
            this.u = true;
            AudioFocusRequest audioFocusRequest0 = this.t;
            if(audioFocusRequest0 == null) {
                audioFocusRequest0 = new AudioFocusRequest.Builder(2).setOnAudioFocusChangeListener(this).build();
                A.checkNotNull(audioFocusRequest0);
            }
            if(this.s.requestAudioFocus(audioFocusRequest0) != 1) {
                com.kakao.adfit.n.f.e("Failed to request audio focus.");
                this.u = false;
            }
        }
        catch(Exception exception0) {
            this.u = false;
            com.kakao.adfit.n.f.b(("Failed to request audio focus. : " + exception0));
            com.kakao.adfit.f.f.a.a(exception0);
        }
        if(!this.u) {
            try {
                AudioFocusRequest audioFocusRequest1 = this.t;
                if(audioFocusRequest1 != null) {
                    this.s.abandonAudioFocusRequest(audioFocusRequest1);
                }
            }
            catch(Exception unused_ex) {
            }
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public void l() {
        this.n.setSurface(null);
        this.n.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public void m() {
        this.p.h();
    }

    private final void n() {
        this.a(0.0f);
        this.n.setVolume(0.0f);
        this.b();
        this.b.updateVideoAdVolume();
    }

    @Override  // android.media.AudioManager$OnAudioFocusChangeListener
    public void onAudioFocusChange(int v) {
        switch(v) {
            case -3: {
                if(this.u) {
                    this.n.setVolume(this.y() * 0.1f);
                }
                break;
            }
            case -2: 
            case -1: {
                if(this.u && this.n.isPlaying()) {
                    this.pause();
                    return;
                }
                this.n.setVolume(0.0f);
                return;
            }
            case 1: 
            case 2: 
            case 3: {
                if(this.u) {
                    this.n.setVolume(this.y());
                    return;
                }
                break;
            }
        }
    }

    @Override  // com.kakao.adfit.d.d0
    public void pause() {
        if(this.o) {
            this.o = false;
            if(this.a() == b.c && this.n.getState() != State.PREPARING) {
                this.e = b.e;
                this.b.updateVideoAdViewState();
            }
        }
        this.n.pause();
    }

    @Override  // com.kakao.adfit.d.d0
    public void play() {
        if(!this.n.isPrepared()) {
            this.prepare();
            this.o = true;
            return;
        }
        Surface surface0 = this.n.getSurface();
        if(surface0 != null && surface0.isValid()) {
            if(!this.q) {
                this.o = true;
                b d0$b0 = this.a();
                if(d0$b0 == b.b || d0$b0 == b.e) {
                    this.e = b.c;
                    this.b.updateVideoAdViewState();
                }
                return;
            }
            if(this.y() <= 0.0f) {
                this.n.setVolume(0.0f);
            }
            else if(this.z()) {
                if(!this.u) {
                    this.k();
                }
                if(this.u) {
                    this.n.setVolume(1.0f);
                }
                else {
                    this.n();
                }
            }
            else {
                this.n();
            }
            this.n.play();
            return;
        }
        this.o = true;
        b d0$b1 = this.a();
        if(d0$b1 == b.b || d0$b1 == b.e) {
            this.e = b.c;
            this.b.updateVideoAdViewState();
        }
    }

    @Override  // com.kakao.adfit.d.g0
    public void prepare() {
        if(this.n.getState() == State.RELEASED) {
            Surface surface0 = this.n.getSurface();
            AdFitVideoAdPlayer adFitVideoAdPlayer0 = this.d();
            this.n = adFitVideoAdPlayer0;
            adFitVideoAdPlayer0.setSurface(surface0);
        }
        if(!this.n.isPrepared()) {
            this.n.prepare();
        }
    }

    @Override  // com.kakao.adfit.d.g0
    public void resetPosition() {
        if(this.n.isPrepared()) {
            if(this.n.isPlaying()) {
                this.n.pause();
            }
            this.n.seekTo(0);
        }
        this.c.b(0);
        this.p.a();
    }

    @Override  // com.kakao.adfit.d.d0
    public void s() {
        if(this.n.getState() != State.ERROR) {
            return;
        }
        Surface surface0 = this.n.getSurface();
        this.n.setSurface(null);
        this.n.setOnStateChanged(null);
        this.n.setOnProgressChanged(null);
        this.n.release();
        AdFitVideoAdPlayer adFitVideoAdPlayer0 = this.d();
        this.n = adFitVideoAdPlayer0;
        adFitVideoAdPlayer0.setSurface(surface0);
        this.play();
    }

    @Override  // com.kakao.adfit.d.d0
    public void t() {
        this.p.f();
        this.n();
    }

    @Override  // com.kakao.adfit.d.d0
    public boolean u() {
        return this.n.isPlaying();
    }

    @Override  // com.kakao.adfit.d.d0
    public float y() {
        return this.l;
    }

    @Override  // com.kakao.adfit.d.d0
    public boolean z() {
        return this.m;
    }
}

