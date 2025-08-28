package r3;

import J3.f;
import W3.k;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.TextureView.SurfaceTextureListener;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import j4.H;
import java.util.List;
import k4.q;
import k4.w;
import s3.c;
import t3.h;
import t3.n;
import v3.d;

public final class d0 implements f, k, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, w, O, b, e, n {
    public final f0 b;

    public d0(f0 f00) {
        super();
        this.b = f00;
    }

    @Override  // r3.e
    public void executePlayerCommand(int v) {
        boolean z = this.b.getPlayWhenReady();
        this.b.f(v, z);
    }

    @Override  // r3.b
    public void onAudioBecomingNoisy() {
        this.b.setPlayWhenReady(false);
    }

    @Override  // t3.n
    public void onAudioDecoderInitialized(String s, long v, long v1) {
        for(Object object0: this.b.k) {
            ((n)object0).onAudioDecoderInitialized(s, v, v1);
        }
    }

    @Override  // t3.n
    public void onAudioDisabled(d d0) {
        f0 f00 = this.b;
        for(Object object0: f00.k) {
            ((n)object0).onAudioDisabled(d0);
        }
        f00.s = null;
        f00.C = null;
        f00.D = 0;
    }

    @Override  // t3.n
    public void onAudioEnabled(d d0) {
        this.b.C = d0;
        for(Object object0: this.b.k) {
            ((n)object0).onAudioEnabled(d0);
        }
    }

    @Override  // t3.n
    public void onAudioInputFormatChanged(Format format0) {
        this.b.s = format0;
        for(Object object0: this.b.k) {
            ((n)object0).onAudioInputFormatChanged(format0);
        }
    }

    @Override  // t3.n
    public void onAudioSessionId(int v) {
        f0 f00 = this.b;
        if(f00.D == v) {
            return;
        }
        f00.D = v;
        for(Object object0: f00.g) {
            h h0 = (h)object0;
            if(!f00.k.contains(h0)) {
                ((c)h0).onAudioSessionId(v);
            }
        }
        for(Object object1: f00.k) {
            ((n)object1).onAudioSessionId(v);
        }
    }

    @Override  // t3.n
    public void onAudioSinkUnderrun(int v, long v1, long v2) {
        for(Object object0: this.b.k) {
            ((n)object0).onAudioSinkUnderrun(v, v1, v2);
        }
    }

    @Override  // W3.k
    public void onCues(List list0) {
        this.b.H = list0;
        for(Object object0: this.b.h) {
            ((k)object0).onCues(list0);
        }
    }

    @Override  // k4.w
    public void onDroppedFrames(int v, long v1) {
        for(Object object0: this.b.j) {
            ((w)object0).onDroppedFrames(v, v1);
        }
    }

    @Override  // r3.O
    public void onIsPlayingChanged(boolean z) {
        O.super.onIsPlayingChanged(z);
    }

    @Override  // r3.O
    public void onLoadingChanged(boolean z) {
        f0 f00 = this.b;
        H h0 = f00.L;
        if(h0 != null) {
            if(z && !f00.M) {
                h0.add(0);
                f00.M = true;
                return;
            }
            if(!z && f00.M) {
                h0.remove(0);
                f00.M = false;
            }
        }
    }

    @Override  // J3.f
    public void onMetadata(Metadata metadata0) {
        for(Object object0: this.b.i) {
            ((f)object0).onMetadata(metadata0);
        }
    }

    @Override  // r3.O
    public void onPlaybackParametersChanged(L l0) {
        O.super.onPlaybackParametersChanged(l0);
    }

    @Override  // r3.O
    public void onPlaybackSuppressionReasonChanged(int v) {
        O.super.onPlaybackSuppressionReasonChanged(v);
    }

    @Override  // r3.O
    public void onPlayerError(ExoPlaybackException exoPlaybackException0) {
        O.super.onPlayerError(exoPlaybackException0);
    }

    @Override  // r3.O
    public void onPlayerStateChanged(boolean z, int v) {
        f0 f00 = this.b;
        int v1 = f00.getPlaybackState();
        l0 l00 = f00.q;
        k0 k00 = f00.p;
        switch(v1) {
            case 2: 
            case 3: {
                k00.setStayAwake(f00.getPlayWhenReady());
                l00.setStayAwake(f00.getPlayWhenReady());
                return;
            }
            case 1: 
            case 4: {
                k00.setStayAwake(false);
                l00.setStayAwake(false);
                return;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }

    @Override  // r3.O
    public void onPositionDiscontinuity(int v) {
        O.super.onPositionDiscontinuity(v);
    }

    @Override  // k4.w
    public void onRenderedFirstFrame(Surface surface0) {
        f0 f00 = this.b;
        if(f00.u == surface0) {
            for(Object object0: f00.f) {
                ((q)object0).onRenderedFirstFrame();
            }
        }
        for(Object object1: f00.j) {
            ((w)object1).onRenderedFirstFrame(surface0);
        }
    }

    @Override  // r3.O
    public void onRepeatModeChanged(int v) {
        O.super.onRepeatModeChanged(v);
    }

    @Override  // r3.O
    public void onSeekProcessed() {
        O.super.onSeekProcessed();
    }

    @Override  // r3.O
    public void onShuffleModeEnabledChanged(boolean z) {
        O.super.onShuffleModeEnabledChanged(z);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        Surface surface0 = new Surface(surfaceTexture0);
        this.b.e(surface0, true);
        this.b.a(v, v1);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        this.b.e(null, true);
        this.b.a(0, 0);
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        this.b.a(v, v1);
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }

    @Override  // r3.O
    public void onTimelineChanged(j0 j00, int v) {
        O.super.onTimelineChanged(j00, v);
    }

    @Override  // r3.O
    @Deprecated
    public void onTimelineChanged(j0 j00, Object object0, int v) {
        O.super.onTimelineChanged(j00, object0, v);
    }

    @Override  // r3.O
    public void onTracksChanged(TrackGroupArray trackGroupArray0, t t0) {
        O.super.onTracksChanged(trackGroupArray0, t0);
    }

    @Override  // k4.w
    public void onVideoDecoderInitialized(String s, long v, long v1) {
        for(Object object0: this.b.j) {
            ((w)object0).onVideoDecoderInitialized(s, v, v1);
        }
    }

    @Override  // k4.w
    public void onVideoDisabled(d d0) {
        f0 f00 = this.b;
        for(Object object0: f00.j) {
            ((w)object0).onVideoDisabled(d0);
        }
        f00.r = null;
        f00.B = null;
    }

    @Override  // k4.w
    public void onVideoEnabled(d d0) {
        this.b.B = d0;
        for(Object object0: this.b.j) {
            ((w)object0).onVideoEnabled(d0);
        }
    }

    @Override  // k4.w
    public void onVideoInputFormatChanged(Format format0) {
        this.b.r = format0;
        for(Object object0: this.b.j) {
            ((w)object0).onVideoInputFormatChanged(format0);
        }
    }

    @Override  // k4.w
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
        f0 f00 = this.b;
        for(Object object0: f00.f) {
            q q0 = (q)object0;
            if(!f00.j.contains(q0)) {
                q0.onVideoSizeChanged(v, v1, v2, f);
            }
        }
        for(Object object1: f00.j) {
            ((w)object1).onVideoSizeChanged(v, v1, v2, f);
        }
    }

    @Override  // r3.e
    public void setVolumeMultiplier(float f) {
        this.b.c();
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
        this.b.a(v1, v2);
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
        Surface surface0 = surfaceHolder0.getSurface();
        this.b.e(surface0, false);
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
        this.b.e(null, false);
        this.b.a(0, 0);
    }
}

