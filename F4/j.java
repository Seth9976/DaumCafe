package f4;

import W3.k;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View.OnLayoutChangeListener;
import android.view.View;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.ui.SubtitleView;
import g4.g;
import g4.i;
import j4.a;
import java.util.List;
import k4.q;
import r3.L;
import r3.O;
import r3.T;
import r3.h0;
import r3.j0;

public final class j implements k, View.OnLayoutChangeListener, h, g, q, O {
    public final h0 b;
    public Object c;
    public final PlayerView d;

    public j(PlayerView playerView0) {
        this.d = playerView0;
        super();
        this.b = new h0();
    }

    @Override  // W3.k
    public void onCues(List list0) {
        SubtitleView subtitleView0 = this.d.g;
        if(subtitleView0 != null) {
            subtitleView0.onCues(list0);
        }
    }

    @Override  // r3.O
    public void onIsPlayingChanged(boolean z) {
        O.super.onIsPlayingChanged(z);
    }

    @Override  // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view0, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7) {
        PlayerView.a(((TextureView)view0), this.d.z);
    }

    @Override  // r3.O
    public void onLoadingChanged(boolean z) {
        O.super.onLoadingChanged(z);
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
        PlayerView playerView0 = this.d;
        playerView0.g();
        playerView0.i();
        if(playerView0.b() && playerView0.x) {
            playerView0.hideController();
            return;
        }
        playerView0.c(false);
    }

    @Override  // r3.O
    public void onPositionDiscontinuity(int v) {
        PlayerView playerView0 = this.d;
        if(playerView0.b() && playerView0.x) {
            playerView0.hideController();
        }
    }

    @Override  // k4.q
    public void onRenderedFirstFrame() {
        View view0 = this.d.d;
        if(view0 != null) {
            view0.setVisibility(4);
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

    @Override  // g4.g
    public boolean onSingleTapUp(MotionEvent motionEvent0) {
        return this.d.f();
    }

    @Override  // k4.q
    public void onSurfaceSizeChanged(int v, int v1) {
        q.super.onSurfaceSizeChanged(v, v1);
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
        PlayerView playerView0 = this.d;
        T t1 = (T)a.checkNotNull(playerView0.m);
        j0 j00 = t1.getCurrentTimeline();
        if(j00.isEmpty()) {
            this.c = null;
        }
        else {
            boolean z = t1.getCurrentTrackGroups().isEmpty();
            h0 h00 = this.b;
            if(z) {
                Object object0 = this.c;
                if(object0 != null) {
                    int v = j00.getIndexOfPeriod(object0);
                    if(v != -1) {
                        int v1 = j00.getPeriod(v, h00).windowIndex;
                        if(t1.getCurrentWindowIndex() == v1) {
                            return;
                        }
                    }
                    this.c = null;
                }
            }
            else {
                this.c = j00.getPeriod(t1.getCurrentPeriodIndex(), h00, true).uid;
            }
        }
        playerView0.j(false);
    }

    @Override  // k4.q
    public void onVideoSizeChanged(int v, int v1, int v2, float f) {
        float f1 = v1 == 0 || v == 0 ? 1.0f : ((float)v) * f / ((float)v1);
        PlayerView playerView0 = this.d;
        View view0 = playerView0.e;
        View view1 = playerView0.e;
        if(view0 instanceof TextureView) {
            if(v2 == 90 || v2 == 270) {
                f1 = 1.0f / f1;
            }
            if(playerView0.z != 0) {
                view0.removeOnLayoutChangeListener(this);
            }
            playerView0.z = v2;
            if(v2 != 0) {
                view1.addOnLayoutChangeListener(this);
            }
            PlayerView.a(((TextureView)view1), playerView0.z);
        }
        AspectRatioFrameLayout aspectRatioFrameLayout0 = playerView0.c;
        if(aspectRatioFrameLayout0 != null) {
            if(view1 instanceof i) {
                f1 = 0.0f;
            }
            aspectRatioFrameLayout0.setAspectRatio(f1);
        }
    }

    @Override  // f4.h
    public void onVisibilityChange(int v) {
        this.d.h();
    }
}

