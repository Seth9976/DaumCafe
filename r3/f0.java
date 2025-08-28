package r3;

import Q3.F;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.b;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import j4.H;
import j4.Y;
import j4.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import k4.k;
import k4.m;
import k4.w;
import l4.a;
import s3.c;
import s3.e;
import t3.f;
import t3.h;
import t3.n;
import t3.u;
import v3.d;
import w3.p;

public final class f0 extends i implements N, P, Q, S, r {
    public int A;
    public d B;
    public d C;
    public int D;
    public f E;
    public float F;
    public F G;
    public List H;
    public m I;
    public a J;
    public boolean K;
    public H L;
    public boolean M;
    public boolean N;
    public final X[] b;
    public final x c;
    public final Handler d;
    public final d0 e;
    public final CopyOnWriteArraySet f;
    public final CopyOnWriteArraySet g;
    public final CopyOnWriteArraySet h;
    public final CopyOnWriteArraySet i;
    public final CopyOnWriteArraySet j;
    public final CopyOnWriteArraySet k;
    public final h4.d l;
    public final c m;
    public final r3.c n;
    public final r3.f o;
    public final k0 p;
    public final l0 q;
    public Format r;
    public Format s;
    public k t;
    public Surface u;
    public boolean v;
    public int w;
    public SurfaceHolder x;
    public TextureView y;
    public int z;

    public f0(Context context0, a0 a00, com.google.android.exoplayer2.trackselection.x x0, G g0, h4.d d0, c c0, j4.d d1, Looper looper0) {
        p p0 = p.getDummyDrmSessionManager();
        super();
        this.l = d0;
        this.m = c0;
        d0 d00 = new d0(this);
        this.e = d00;
        CopyOnWriteArraySet copyOnWriteArraySet0 = new CopyOnWriteArraySet();
        this.f = copyOnWriteArraySet0;
        CopyOnWriteArraySet copyOnWriteArraySet1 = new CopyOnWriteArraySet();
        this.g = copyOnWriteArraySet1;
        this.h = new CopyOnWriteArraySet();
        this.i = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        this.j = copyOnWriteArraySet2;
        CopyOnWriteArraySet copyOnWriteArraySet3 = new CopyOnWriteArraySet();
        this.k = copyOnWriteArraySet3;
        Handler handler0 = new Handler(looper0);
        this.d = handler0;
        X[] arr_x = ((q)a00).createRenderers(handler0, d00, d00, d00, d00, p0);
        this.b = arr_x;
        this.F = 1.0f;
        this.D = 0;
        this.E = f.DEFAULT;
        this.w = 1;
        this.H = Collections.emptyList();
        x x1 = new x(arr_x, x0, g0, d0, d1, looper0);
        this.c = x1;
        c0.setPlayer(x1);
        x1.addListener(c0);
        x1.addListener(d00);
        copyOnWriteArraySet2.add(c0);
        copyOnWriteArraySet0.add(c0);
        copyOnWriteArraySet3.add(c0);
        copyOnWriteArraySet1.add(c0);
        this.addMetadataOutput(c0);
        ((h4.p)d0).addEventListener(handler0, c0);
        if(p0 instanceof b) {
            ((b)p0).addListener(handler0, c0);
        }
        this.n = new r3.c(context0, handler0, d00);
        this.o = new r3.f(context0, handler0, d00);
        this.p = new k0(context0);
        this.q = new l0(context0);
    }

    public final void a(int v, int v1) {
        if(v != this.z || v1 != this.A) {
            this.z = v;
            this.A = v1;
            for(Object object0: this.f) {
                ((k4.q)object0).onSurfaceSizeChanged(v, v1);
            }
        }
    }

    public void addAnalyticsListener(e e0) {
        this.g();
        this.m.addListener(e0);
    }

    @Deprecated
    public void addAudioDebugListener(n n0) {
        this.k.add(n0);
    }

    @Override  // r3.N
    public void addAudioListener(h h0) {
        this.g.add(h0);
    }

    @Override  // r3.i, r3.r
    public void addListener(O o0) {
        this.g();
        this.c.addListener(o0);
    }

    @Override  // r3.P
    public void addMetadataOutput(J3.f f0) {
        this.i.add(f0);
    }

    @Override  // r3.Q
    public void addTextOutput(W3.k k0) {
        if(!this.H.isEmpty()) {
            k0.onCues(this.H);
        }
        this.h.add(k0);
    }

    @Deprecated
    public void addVideoDebugListener(w w0) {
        this.j.add(w0);
    }

    @Override  // r3.S
    public void addVideoListener(k4.q q0) {
        this.f.add(q0);
    }

    public final void b() {
        TextureView textureView0 = this.y;
        d0 d00 = this.e;
        if(textureView0 != null) {
            if(textureView0.getSurfaceTextureListener() == d00) {
                this.y.setSurfaceTextureListener(null);
            }
            else {
                v.w("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            }
            this.y = null;
        }
        SurfaceHolder surfaceHolder0 = this.x;
        if(surfaceHolder0 != null) {
            surfaceHolder0.removeCallback(d00);
            this.x = null;
        }
    }

    public final void c() {
        float f = this.F;
        float f1 = this.o.getVolumeMultiplier();
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 1) {
                this.c.createMessage(j0).setType(2).setPayload(((float)(f1 * f))).send();
            }
        }
    }

    @Override  // r3.N
    public void clearAuxEffectInfo() {
        this.setAuxEffectInfo(new u(0, 0.0f));
    }

    @Override  // r3.S
    public void clearCameraMotionListener(a a0) {
        this.g();
        if(this.J != a0) {
            return;
        }
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 5) {
                this.c.createMessage(j0).setType(7).setPayload(null).send();
            }
        }
    }

    @Deprecated
    public void clearMetadataOutput(J3.f f0) {
        this.removeMetadataOutput(f0);
    }

    @Deprecated
    public void clearTextOutput(W3.k k0) {
        this.removeTextOutput(k0);
    }

    @Override  // r3.S
    public void clearVideoDecoderOutputBufferRenderer() {
        this.g();
        this.d(null);
    }

    @Override  // r3.S
    public void clearVideoDecoderOutputBufferRenderer(k k0) {
        this.g();
        if(k0 != null && k0 == this.t) {
            this.clearVideoDecoderOutputBufferRenderer();
        }
    }

    @Override  // r3.S
    public void clearVideoFrameMetadataListener(m m0) {
        this.g();
        if(this.I != m0) {
            return;
        }
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 2) {
                this.c.createMessage(j0).setType(6).setPayload(null).send();
            }
        }
    }

    @Deprecated
    public void clearVideoListener(e0 e00) {
        this.removeVideoListener(e00);
    }

    @Override  // r3.S
    public void clearVideoSurface() {
        this.g();
        this.b();
        this.e(null, false);
        this.a(0, 0);
    }

    @Override  // r3.S
    public void clearVideoSurface(Surface surface0) {
        this.g();
        if(surface0 != null && surface0 == this.u) {
            this.clearVideoSurface();
        }
    }

    @Override  // r3.S
    public void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder0) {
        this.g();
        if(surfaceHolder0 != null && surfaceHolder0 == this.x) {
            this.setVideoSurfaceHolder(null);
        }
    }

    @Override  // r3.S
    public void clearVideoSurfaceView(SurfaceView surfaceView0) {
        this.clearVideoSurfaceHolder((surfaceView0 == null ? null : surfaceView0.getHolder()));
    }

    @Override  // r3.S
    public void clearVideoTextureView(TextureView textureView0) {
        this.g();
        if(textureView0 != null && textureView0 == this.y) {
            this.setVideoTextureView(null);
        }
    }

    @Override  // r3.r
    public W createMessage(V v0) {
        this.g();
        return this.c.createMessage(v0);
    }

    public final void d(k k0) {
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 2) {
                this.c.createMessage(j0).setType(8).setPayload(k0).send();
            }
        }
        this.t = k0;
    }

    public final void e(Surface surface0, boolean z) {
        ArrayList arrayList0 = new ArrayList();
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 2) {
                arrayList0.add(this.c.createMessage(j0).setType(1).setPayload(surface0).send());
            }
        }
        if(this.u != null && this.u != surface0) {
            try {
                for(Object object0: arrayList0) {
                    ((W)object0).blockUntilDelivered();
                }
            }
            catch(InterruptedException unused_ex) {
                Thread.currentThread().interrupt();
            }
            if(this.v) {
                this.u.release();
            }
        }
        this.u = surface0;
        this.v = z;
    }

    public final void f(int v, boolean z) {
        int v1 = 0;
        boolean z1 = z && v != -1;
        if(z1 && v != 1) {
            v1 = 1;
        }
        this.c.setPlayWhenReady(z1, v1);
    }

    public final void g() {
        if(Looper.myLooper() != this.getApplicationLooper()) {
            v.w("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", (this.K ? null : new IllegalStateException()));
            this.K = true;
        }
    }

    public c getAnalyticsCollector() {
        return this.m;
    }

    @Override  // r3.i, r3.r
    public Looper getApplicationLooper() {
        return this.c.getApplicationLooper();
    }

    @Override  // r3.N
    public f getAudioAttributes() {
        return this.E;
    }

    @Override  // r3.i, r3.r
    public N getAudioComponent() {
        return this;
    }

    public d getAudioDecoderCounters() {
        return this.C;
    }

    public Format getAudioFormat() {
        return this.s;
    }

    @Override  // r3.N
    public int getAudioSessionId() {
        return this.D;
    }

    @Deprecated
    public int getAudioStreamType() {
        return Y.getStreamTypeForAudioUsage(this.E.usage);
    }

    @Override  // r3.i, r3.r
    public long getBufferedPosition() {
        this.g();
        return this.c.getBufferedPosition();
    }

    @Override  // r3.i, r3.r
    public long getContentBufferedPosition() {
        this.g();
        return this.c.getContentBufferedPosition();
    }

    @Override  // r3.i, r3.r
    public long getContentPosition() {
        this.g();
        return this.c.getContentPosition();
    }

    @Override  // r3.i, r3.r
    public int getCurrentAdGroupIndex() {
        this.g();
        return this.c.getCurrentAdGroupIndex();
    }

    @Override  // r3.i, r3.r
    public int getCurrentAdIndexInAdGroup() {
        this.g();
        return this.c.getCurrentAdIndexInAdGroup();
    }

    @Override  // r3.i, r3.r
    public int getCurrentPeriodIndex() {
        this.g();
        return this.c.getCurrentPeriodIndex();
    }

    @Override  // r3.i, r3.r
    public long getCurrentPosition() {
        this.g();
        return this.c.getCurrentPosition();
    }

    @Override  // r3.i, r3.r
    public j0 getCurrentTimeline() {
        this.g();
        return this.c.getCurrentTimeline();
    }

    @Override  // r3.i, r3.r
    public TrackGroupArray getCurrentTrackGroups() {
        this.g();
        return this.c.getCurrentTrackGroups();
    }

    @Override  // r3.i, r3.r
    public t getCurrentTrackSelections() {
        this.g();
        return this.c.getCurrentTrackSelections();
    }

    @Override  // r3.i, r3.r
    public int getCurrentWindowIndex() {
        this.g();
        return this.c.getCurrentWindowIndex();
    }

    @Override  // r3.i, r3.r
    public long getDuration() {
        this.g();
        return this.c.getDuration();
    }

    @Override  // r3.i, r3.r
    public P getMetadataComponent() {
        return this;
    }

    @Override  // r3.i, r3.r
    public boolean getPlayWhenReady() {
        this.g();
        return this.c.getPlayWhenReady();
    }

    @Override  // r3.i, r3.r
    public ExoPlaybackException getPlaybackError() {
        this.g();
        return this.c.getPlaybackError();
    }

    @Override  // r3.r
    public Looper getPlaybackLooper() {
        return this.c.getPlaybackLooper();
    }

    @Override  // r3.i, r3.r
    public L getPlaybackParameters() {
        this.g();
        return this.c.getPlaybackParameters();
    }

    @Override  // r3.i, r3.r
    public int getPlaybackState() {
        this.g();
        return this.c.getPlaybackState();
    }

    @Override  // r3.i, r3.r
    public int getPlaybackSuppressionReason() {
        this.g();
        return this.c.getPlaybackSuppressionReason();
    }

    @Override  // r3.i, r3.r
    public int getRendererCount() {
        this.g();
        return this.c.getRendererCount();
    }

    @Override  // r3.i, r3.r
    public int getRendererType(int v) {
        this.g();
        return this.c.getRendererType(v);
    }

    @Override  // r3.i, r3.r
    public int getRepeatMode() {
        this.g();
        return this.c.getRepeatMode();
    }

    @Override  // r3.r
    public b0 getSeekParameters() {
        this.g();
        return this.c.getSeekParameters();
    }

    @Override  // r3.i, r3.r
    public boolean getShuffleModeEnabled() {
        this.g();
        return this.c.getShuffleModeEnabled();
    }

    @Override  // r3.i, r3.r
    public Q getTextComponent() {
        return this;
    }

    @Override  // r3.i, r3.r
    public long getTotalBufferedDuration() {
        this.g();
        return this.c.getTotalBufferedDuration();
    }

    @Override  // r3.i, r3.r
    public S getVideoComponent() {
        return this;
    }

    public d getVideoDecoderCounters() {
        return this.B;
    }

    public Format getVideoFormat() {
        return this.r;
    }

    @Override  // r3.S
    public int getVideoScalingMode() {
        return this.w;
    }

    @Override  // r3.N
    public float getVolume() {
        return this.F;
    }

    @Override  // r3.i, r3.r
    public boolean isLoading() {
        this.g();
        return this.c.isLoading();
    }

    @Override  // r3.i, r3.r
    public boolean isPlayingAd() {
        this.g();
        return this.c.isPlayingAd();
    }

    @Override  // r3.r
    public void prepare(F f0) {
        this.prepare(f0, true, true);
    }

    @Override  // r3.r
    public void prepare(F f0, boolean z, boolean z1) {
        this.g();
        F f1 = this.G;
        c c0 = this.m;
        if(f1 != null) {
            ((Q3.b)f1).removeEventListener(c0);
            c0.resetForNewMediaSource();
        }
        this.G = f0;
        ((Q3.b)f0).addEventListener(this.d, c0);
        boolean z2 = this.getPlayWhenReady();
        this.f(this.o.updateAudioFocus(z2, 2), z2);
        this.c.prepare(((Q3.b)f0), z, z1);
    }

    @Override  // r3.i, r3.r
    public void release() {
        this.g();
        this.n.setEnabled(false);
        this.p.setStayAwake(false);
        this.q.setStayAwake(false);
        this.o.release();
        this.c.release();
        this.b();
        Surface surface0 = this.u;
        if(surface0 != null) {
            if(this.v) {
                surface0.release();
            }
            this.u = null;
        }
        F f0 = this.G;
        c c0 = this.m;
        if(f0 != null) {
            ((Q3.b)f0).removeEventListener(c0);
            this.G = null;
        }
        if(this.M) {
            ((H)j4.a.checkNotNull(this.L)).remove(0);
            this.M = false;
        }
        ((h4.p)this.l).removeEventListener(c0);
        this.H = Collections.emptyList();
        this.N = true;
    }

    public void removeAnalyticsListener(e e0) {
        this.g();
        this.m.removeListener(e0);
    }

    @Deprecated
    public void removeAudioDebugListener(n n0) {
        this.k.remove(n0);
    }

    @Override  // r3.N
    public void removeAudioListener(h h0) {
        this.g.remove(h0);
    }

    @Override  // r3.i, r3.r
    public void removeListener(O o0) {
        this.g();
        this.c.removeListener(o0);
    }

    @Override  // r3.P
    public void removeMetadataOutput(J3.f f0) {
        this.i.remove(f0);
    }

    @Override  // r3.Q
    public void removeTextOutput(W3.k k0) {
        this.h.remove(k0);
    }

    @Deprecated
    public void removeVideoDebugListener(w w0) {
        this.j.remove(w0);
    }

    @Override  // r3.S
    public void removeVideoListener(k4.q q0) {
        this.f.remove(q0);
    }

    @Override  // r3.r
    public void retry() {
        this.g();
        if(this.G != null && (this.getPlaybackError() != null || this.getPlaybackState() == 1)) {
            this.prepare(this.G, false, false);
        }
    }

    @Override  // r3.i, r3.r
    public void seekTo(int v, long v1) {
        this.g();
        this.m.notifySeekStarted();
        this.c.seekTo(v, v1);
    }

    @Override  // r3.N
    public void setAudioAttributes(f f0) {
        this.setAudioAttributes(f0, false);
    }

    @Override  // r3.N
    public void setAudioAttributes(f f0, boolean z) {
        this.g();
        if(this.N) {
            return;
        }
        if(!Y.areEqual(this.E, f0)) {
            this.E = f0;
            X[] arr_x = this.b;
            for(int v = 0; v < arr_x.length; ++v) {
                j j0 = (j)arr_x[v];
                if(j0.getTrackType() == 1) {
                    this.c.createMessage(j0).setType(3).setPayload(f0).send();
                }
            }
            for(Object object0: this.g) {
                ((c)(((h)object0))).onAudioAttributesChanged(f0);
            }
        }
        if(!z) {
            f0 = null;
        }
        this.o.setAudioAttributes(f0);
        boolean z1 = this.getPlayWhenReady();
        int v1 = this.getPlaybackState();
        this.f(this.o.updateAudioFocus(z1, v1), z1);
    }

    @Deprecated
    public void setAudioDebugListener(n n0) {
        Set set0 = Collections.singleton(this.m);
        this.k.retainAll(set0);
        if(n0 != null) {
            this.addAudioDebugListener(n0);
        }
    }

    @Deprecated
    public void setAudioStreamType(int v) {
        this.setAudioAttributes(new t3.e().setUsage(Y.getAudioUsageForStreamType(v)).setContentType(Y.getAudioContentTypeForStreamType(v)).build());
    }

    @Override  // r3.N
    public void setAuxEffectInfo(u u0) {
        this.g();
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 1) {
                this.c.createMessage(j0).setType(5).setPayload(u0).send();
            }
        }
    }

    @Override  // r3.S
    public void setCameraMotionListener(a a0) {
        this.g();
        this.J = a0;
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 5) {
                this.c.createMessage(j0).setType(7).setPayload(a0).send();
            }
        }
    }

    @Override  // r3.r
    public void setForegroundMode(boolean z) {
        this.c.setForegroundMode(z);
    }

    public void setHandleAudioBecomingNoisy(boolean z) {
        this.g();
        if(this.N) {
            return;
        }
        this.n.setEnabled(z);
    }

    @Deprecated
    public void setHandleWakeLock(boolean z) {
        this.setWakeMode(((int)z));
    }

    @Deprecated
    public void setMetadataOutput(J3.f f0) {
        Set set0 = Collections.singleton(this.m);
        this.i.retainAll(set0);
        if(f0 != null) {
            this.addMetadataOutput(f0);
        }
    }

    @Override  // r3.i, r3.r
    public void setPlayWhenReady(boolean z) {
        this.g();
        int v = this.getPlaybackState();
        this.f(this.o.updateAudioFocus(z, v), z);
    }

    @Override  // r3.i, r3.r
    public void setPlaybackParameters(L l0) {
        this.g();
        this.c.setPlaybackParameters(l0);
    }

    @TargetApi(23)
    @Deprecated
    public void setPlaybackParams(PlaybackParams playbackParams0) {
        L l0;
        if(playbackParams0 == null) {
            l0 = null;
        }
        else {
            playbackParams0.allowDefaults();
            l0 = new L(playbackParams0.getSpeed(), playbackParams0.getPitch());
        }
        this.setPlaybackParameters(l0);
    }

    public void setPriorityTaskManager(H h0) {
        this.g();
        if(Y.areEqual(this.L, h0)) {
            return;
        }
        if(this.M) {
            ((H)j4.a.checkNotNull(this.L)).remove(0);
        }
        if(h0 == null || !this.isLoading()) {
            this.M = false;
        }
        else {
            h0.add(0);
            this.M = true;
        }
        this.L = h0;
    }

    @Override  // r3.i, r3.r
    public void setRepeatMode(int v) {
        this.g();
        this.c.setRepeatMode(v);
    }

    @Override  // r3.r
    public void setSeekParameters(b0 b00) {
        this.g();
        this.c.setSeekParameters(b00);
    }

    @Override  // r3.i, r3.r
    public void setShuffleModeEnabled(boolean z) {
        this.g();
        this.c.setShuffleModeEnabled(z);
    }

    @Deprecated
    public void setTextOutput(W3.k k0) {
        this.h.clear();
        if(k0 != null) {
            this.addTextOutput(k0);
        }
    }

    @Deprecated
    public void setVideoDebugListener(w w0) {
        Set set0 = Collections.singleton(this.m);
        this.j.retainAll(set0);
        if(w0 != null) {
            this.addVideoDebugListener(w0);
        }
    }

    @Override  // r3.S
    public void setVideoDecoderOutputBufferRenderer(k k0) {
        this.g();
        if(k0 != null) {
            this.clearVideoSurface();
        }
        this.d(k0);
    }

    @Override  // r3.S
    public void setVideoFrameMetadataListener(m m0) {
        this.g();
        this.I = m0;
        X[] arr_x = this.b;
        for(int v = 0; v < arr_x.length; ++v) {
            j j0 = (j)arr_x[v];
            if(j0.getTrackType() == 2) {
                this.c.createMessage(j0).setType(6).setPayload(m0).send();
            }
        }
    }

    @Deprecated
    public void setVideoListener(e0 e00) {
        this.f.clear();
        if(e00 != null) {
            this.addVideoListener(e00);
        }
    }

    @Override  // r3.S
    public void setVideoScalingMode(int v) {
        this.g();
        this.w = v;
        X[] arr_x = this.b;
        for(int v1 = 0; v1 < arr_x.length; ++v1) {
            j j0 = (j)arr_x[v1];
            if(j0.getTrackType() == 2) {
                this.c.createMessage(j0).setType(4).setPayload(v).send();
            }
        }
    }

    @Override  // r3.S
    public void setVideoSurface(Surface surface0) {
        this.g();
        this.b();
        if(surface0 != null) {
            this.clearVideoDecoderOutputBufferRenderer();
        }
        int v = 0;
        this.e(surface0, false);
        if(surface0 != null) {
            v = -1;
        }
        this.a(v, v);
    }

    @Override  // r3.S
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder0) {
        this.g();
        this.b();
        if(surfaceHolder0 != null) {
            this.clearVideoDecoderOutputBufferRenderer();
        }
        this.x = surfaceHolder0;
        if(surfaceHolder0 == null) {
            this.e(null, false);
            this.a(0, 0);
            return;
        }
        surfaceHolder0.addCallback(this.e);
        Surface surface0 = surfaceHolder0.getSurface();
        if(surface0 != null && surface0.isValid()) {
            this.e(surface0, false);
            Rect rect0 = surfaceHolder0.getSurfaceFrame();
            this.a(rect0.width(), rect0.height());
            return;
        }
        this.e(null, false);
        this.a(0, 0);
    }

    @Override  // r3.S
    public void setVideoSurfaceView(SurfaceView surfaceView0) {
        this.setVideoSurfaceHolder((surfaceView0 == null ? null : surfaceView0.getHolder()));
    }

    @Override  // r3.S
    public void setVideoTextureView(TextureView textureView0) {
        this.g();
        this.b();
        if(textureView0 != null) {
            this.clearVideoDecoderOutputBufferRenderer();
        }
        this.y = textureView0;
        if(textureView0 == null) {
            this.e(null, true);
            this.a(0, 0);
            return;
        }
        if(textureView0.getSurfaceTextureListener() != null) {
            v.w("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView0.setSurfaceTextureListener(this.e);
        SurfaceTexture surfaceTexture0 = textureView0.isAvailable() ? textureView0.getSurfaceTexture() : null;
        if(surfaceTexture0 == null) {
            this.e(null, true);
            this.a(0, 0);
            return;
        }
        this.e(new Surface(surfaceTexture0), true);
        this.a(textureView0.getWidth(), textureView0.getHeight());
    }

    @Override  // r3.N
    public void setVolume(float f) {
        this.g();
        float f1 = Y.constrainValue(f, 0.0f, 1.0f);
        if(this.F == f1) {
            return;
        }
        this.F = f1;
        this.c();
        for(Object object0: this.g) {
            ((c)(((h)object0))).onVolumeChanged(f1);
        }
    }

    public void setWakeMode(int v) {
        l0 l00 = this.q;
        k0 k00 = this.p;
        switch(v) {
            case 0: {
                k00.setEnabled(false);
                l00.setEnabled(false);
                return;
            }
            case 1: {
                k00.setEnabled(true);
                l00.setEnabled(false);
                return;
            }
            case 2: {
                k00.setEnabled(true);
                l00.setEnabled(true);
            }
        }
    }

    @Override  // r3.i, r3.r
    public void stop(boolean z) {
        this.g();
        boolean z1 = this.getPlayWhenReady();
        this.o.updateAudioFocus(z1, 1);
        this.c.stop(z);
        F f0 = this.G;
        if(f0 != null) {
            ((Q3.b)f0).removeEventListener(this.m);
            this.m.resetForNewMediaSource();
            if(z) {
                this.G = null;
            }
        }
        this.H = Collections.emptyList();
    }
}

