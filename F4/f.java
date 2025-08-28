package f4;

import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import j4.I;
import j4.Y;
import r3.L;
import r3.O;
import r3.T;
import r3.j0;
import r3.m;

public final class f implements View.OnClickListener, s, O {
    public final i b;

    public f(i i0) {
        super();
        this.b = i0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        i i0 = this.b;
        T t0 = i0.H;
        if(t0 == null) {
            return;
        }
        if(i0.e == view0) {
            i0.b(t0);
            return;
        }
        if(i0.d == view0) {
            i0.c(t0);
            return;
        }
        if(i0.h == view0) {
            if(((r3.i)t0).isCurrentWindowSeekable()) {
                int v = i0.O;
                if(v > 0) {
                    i0.e(((r3.i)t0), ((long)v));
                }
            }
        }
        else if(i0.i != view0) {
            if(i0.f == view0) {
                if(t0.getPlaybackState() != 1 && t0.getPlaybackState() == 4) {
                    i0.d(t0, t0.getCurrentWindowIndex(), 0x8000000000000001L);
                }
                ((m)i0.I).dispatchSetPlayWhenReady(t0, true);
                return;
            }
            if(i0.g == view0) {
                ((m)i0.I).dispatchSetPlayWhenReady(t0, false);
                return;
            }
            if(i0.j == view0) {
                ((m)i0.I).dispatchSetRepeatMode(t0, I.getNextRepeatMode(t0.getRepeatMode(), i0.R));
                return;
            }
            if(i0.k == view0) {
                ((m)i0.I).dispatchSetShuffleModeEnabled(t0, !t0.getShuffleModeEnabled());
            }
        }
        else if(((r3.i)t0).isCurrentWindowSeekable()) {
            int v1 = i0.N;
            if(v1 > 0) {
                i0.e(((r3.i)t0), ((long)(-v1)));
            }
        }
    }

    @Override  // r3.O
    public void onIsPlayingChanged(boolean z) {
        this.b.j();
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
        this.b.i();
        this.b.j();
    }

    @Override  // r3.O
    public void onPositionDiscontinuity(int v) {
        this.b.h();
        this.b.m();
    }

    @Override  // r3.O
    public void onRepeatModeChanged(int v) {
        this.b.k();
        this.b.h();
    }

    @Override  // f4.s
    public void onScrubMove(t t0, long v) {
        i i0 = this.b;
        TextView textView0 = i0.n;
        if(textView0 != null) {
            textView0.setText(Y.getStringForTime(i0.p, i0.q, v));
        }
    }

    @Override  // f4.s
    public void onScrubStart(t t0, long v) {
        i i0 = this.b;
        i0.M = true;
        TextView textView0 = i0.n;
        if(textView0 != null) {
            textView0.setText(Y.getStringForTime(i0.p, i0.q, v));
        }
    }

    @Override  // f4.s
    public void onScrubStop(t t0, long v, boolean z) {
        i i0 = this.b;
        int v1 = 0;
        i0.M = false;
        if(!z) {
            T t1 = i0.H;
            if(t1 != null) {
                i0.getClass();
                j0 j00 = t1.getCurrentTimeline();
                if(!i0.L || j00.isEmpty()) {
                    v1 = t1.getCurrentWindowIndex();
                }
                else {
                    int v2 = j00.getWindowCount();
                    while(true) {
                        long v3 = j00.getWindow(v1, i0.s).getDurationMs();
                        if(v < v3) {
                            break;
                        }
                        if(v1 == v2 - 1) {
                            v = v3;
                            break;
                        }
                        v -= v3;
                        ++v1;
                    }
                }
                if(!i0.d(t1, v1, v)) {
                    i0.j();
                }
            }
        }
    }

    @Override  // r3.O
    public void onSeekProcessed() {
        O.super.onSeekProcessed();
    }

    @Override  // r3.O
    public void onShuffleModeEnabledChanged(boolean z) {
        this.b.l();
        this.b.h();
    }

    @Override  // r3.O
    public void onTimelineChanged(j0 j00, int v) {
        this.b.h();
        this.b.m();
    }

    @Override  // r3.O
    @Deprecated
    public void onTimelineChanged(j0 j00, Object object0, int v) {
        O.super.onTimelineChanged(j00, object0, v);
    }

    @Override  // r3.O
    public void onTracksChanged(TrackGroupArray trackGroupArray0, com.google.android.exoplayer2.trackselection.t t0) {
        O.super.onTracksChanged(trackGroupArray0, t0);
    }
}

