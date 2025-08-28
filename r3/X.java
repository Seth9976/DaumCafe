package r3;

import Q3.D;
import Q3.F;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.glance.session.m;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.IllegalSeekPositionException;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.s;
import com.google.android.exoplayer2.trackselection.t;
import com.google.android.exoplayer2.trackselection.y;
import h4.d;
import j4.Y;
import j4.a;
import j4.v;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import net.daum.android.cafe.extension.a0;
import net.daum.android.cafe.extension.e0;

public final class x extends i implements r {
    public final y b;
    public final X[] c;
    public final com.google.android.exoplayer2.trackselection.x d;
    public final u e;
    public final C f;
    public final Handler g;
    public final CopyOnWriteArrayList h;
    public final h0 i;
    public final ArrayDeque j;
    public F k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public L u;
    public b0 v;
    public K w;
    public int x;
    public int y;
    public long z;

    @SuppressLint({"HandlerLeak"})
    public x(X[] arr_x, com.google.android.exoplayer2.trackselection.x x0, G g0, d d0, j4.d d1, Looper looper0) {
        super();
        v.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.8] [" + Y.DEVICE_DEBUG_INFO + "]");
        a.checkState(arr_x.length > 0);
        this.c = (X[])a.checkNotNull(arr_x);
        this.d = (com.google.android.exoplayer2.trackselection.x)a.checkNotNull(x0);
        this.l = false;
        this.n = 0;
        this.o = false;
        this.h = new CopyOnWriteArrayList();
        y y0 = new y(new Z[arr_x.length], new s[arr_x.length], null);
        this.b = y0;
        this.i = new h0();
        this.u = L.DEFAULT;
        this.v = b0.DEFAULT;
        this.m = 0;
        u u0 = new u(this, looper0);
        this.e = u0;
        this.w = K.createDummy(0L, y0);
        this.j = new ArrayDeque();
        C c0 = new C(arr_x, x0, y0, g0, d0, this.l, this.n, this.o, u0, d1);
        this.f = c0;
        this.g = new Handler(c0.getPlaybackLooper());
    }

    public final K a(boolean z, boolean z1, boolean z2, int v) {
        D d0;
        long v1 = 0L;
        boolean z3 = false;
        if(z) {
            this.x = 0;
            this.y = 0;
            this.z = 0L;
        }
        else {
            this.x = this.getCurrentWindowIndex();
            this.y = this.getCurrentPeriodIndex();
            this.z = this.getCurrentPosition();
        }
        if(!z && !z1) {
            d0 = this.w.periodId;
        }
        else {
            z3 = true;
            d0 = this.w.getDummyFirstMediaPeriodId(this.o, this.a, this.i);
        }
        if(!z3) {
            v1 = this.w.positionUs;
        }
        long v2 = z3 ? 0x8000000000000001L : this.w.contentPositionUs;
        j0 j00 = z1 ? j0.EMPTY : this.w.timeline;
        ExoPlaybackException exoPlaybackException0 = z2 ? null : this.w.playbackError;
        TrackGroupArray trackGroupArray0 = z1 ? TrackGroupArray.EMPTY : this.w.trackGroups;
        return z1 ? new K(j00, d0, v1, v2, v, exoPlaybackException0, false, trackGroupArray0, this.b, d0, v1, 0L, v1) : new K(j00, d0, v1, v2, v, exoPlaybackException0, false, trackGroupArray0, this.w.trackSelectorResult, d0, v1, 0L, v1);
    }

    @Override  // r3.i, r3.r
    public void addListener(O o0) {
        g g0 = new g(o0);
        this.h.addIfAbsent(g0);
    }

    public static void b(CopyOnWriteArrayList copyOnWriteArrayList0, h h0) {
        for(Object object0: copyOnWriteArrayList0) {
            ((g)object0).invoke(h0);
        }
    }

    public final void c(Runnable runnable0) {
        ArrayDeque arrayDeque0 = this.j;
        arrayDeque0.addLast(runnable0);
        if(!arrayDeque0.isEmpty()) {
            return;
        }
        while(!arrayDeque0.isEmpty()) {
            ((Runnable)arrayDeque0.peekFirst()).run();
            arrayDeque0.removeFirst();
        }
    }

    @Override  // r3.r
    public W createMessage(V v0) {
        j0 j00 = this.w.timeline;
        int v1 = this.getCurrentWindowIndex();
        return new W(this.f, v0, j00, v1, this.g);
    }

    public final void d(h h0) {
        this.c(new com.kakao.keditor.widget.extention.a(20, new CopyOnWriteArrayList(this.h), h0));
    }

    public final boolean e() {
        return this.w.timeline.isEmpty() || this.p > 0;
    }

    public final void f(K k0, boolean z, int v, int v1, boolean z1) {
        boolean z2 = this.isPlaying();
        K k1 = this.w;
        this.w = k0;
        boolean z3 = this.isPlaying();
        this.c(new w(k0, k1, this.h, this.d, z, v, v1, z1, this.l, z2 != z3));
    }

    @Override  // r3.i, r3.r
    public Looper getApplicationLooper() {
        return this.e.getLooper();
    }

    @Override  // r3.i, r3.r
    public N getAudioComponent() {
        return null;
    }

    @Override  // r3.i, r3.r
    public long getBufferedPosition() {
        if(this.isPlayingAd()) {
            return this.w.loadingMediaPeriodId.equals(this.w.periodId) ? k.usToMs(this.w.bufferedPositionUs) : this.getDuration();
        }
        return this.getContentBufferedPosition();
    }

    @Override  // r3.i, r3.r
    public long getContentBufferedPosition() {
        if(this.e()) {
            return this.z;
        }
        K k0 = this.w;
        if(k0.loadingMediaPeriodId.windowSequenceNumber != k0.periodId.windowSequenceNumber) {
            int v = this.getCurrentWindowIndex();
            return k0.timeline.getWindow(v, this.a).getDurationMs();
        }
        long v1 = k0.bufferedPositionUs;
        if(this.w.loadingMediaPeriodId.isAd()) {
            h0 h00 = this.w.timeline.getPeriodByUid(this.w.loadingMediaPeriodId.periodUid, this.i);
            long v2 = h00.getAdGroupTimeUs(this.w.loadingMediaPeriodId.adGroupIndex);
            v1 = v2 == 0x8000000000000000L ? h00.durationUs : v2;
        }
        D d0 = this.w.loadingMediaPeriodId;
        long v3 = k.usToMs(v1);
        this.w.timeline.getPeriodByUid(d0.periodUid, this.i);
        return this.i.getPositionInWindowMs() + v3;
    }

    @Override  // r3.i, r3.r
    public long getContentPosition() {
        if(this.isPlayingAd()) {
            h0 h00 = this.i;
            this.w.timeline.getPeriodByUid(this.w.periodId.periodUid, h00);
            K k0 = this.w;
            if(k0.contentPositionUs == 0x8000000000000001L) {
                int v = this.getCurrentWindowIndex();
                return k0.timeline.getWindow(v, this.a).getDefaultPositionMs();
            }
            return h00.getPositionInWindowMs() + k.usToMs(this.w.contentPositionUs);
        }
        return this.getCurrentPosition();
    }

    // 去混淆评级： 低(20)
    @Override  // r3.i, r3.r
    public int getCurrentAdGroupIndex() {
        return this.isPlayingAd() ? this.w.periodId.adGroupIndex : -1;
    }

    // 去混淆评级： 低(20)
    @Override  // r3.i, r3.r
    public int getCurrentAdIndexInAdGroup() {
        return this.isPlayingAd() ? this.w.periodId.adIndexInAdGroup : -1;
    }

    // 去混淆评级： 低(20)
    @Override  // r3.i, r3.r
    public int getCurrentPeriodIndex() {
        return this.e() ? this.y : this.w.timeline.getIndexOfPeriod(this.w.periodId.periodUid);
    }

    @Override  // r3.i, r3.r
    public long getCurrentPosition() {
        if(this.e()) {
            return this.z;
        }
        if(this.w.periodId.isAd()) {
            return k.usToMs(this.w.positionUs);
        }
        D d0 = this.w.periodId;
        long v = k.usToMs(this.w.positionUs);
        this.w.timeline.getPeriodByUid(d0.periodUid, this.i);
        return this.i.getPositionInWindowMs() + v;
    }

    @Override  // r3.i, r3.r
    public j0 getCurrentTimeline() {
        return this.w.timeline;
    }

    @Override  // r3.i, r3.r
    public TrackGroupArray getCurrentTrackGroups() {
        return this.w.trackGroups;
    }

    @Override  // r3.i, r3.r
    public t getCurrentTrackSelections() {
        return this.w.trackSelectorResult.selections;
    }

    // 去混淆评级： 低(20)
    @Override  // r3.i, r3.r
    public int getCurrentWindowIndex() {
        return this.e() ? this.x : this.w.timeline.getPeriodByUid(this.w.periodId.periodUid, this.i).windowIndex;
    }

    @Override  // r3.i, r3.r
    public long getDuration() {
        if(this.isPlayingAd()) {
            D d0 = this.w.periodId;
            this.w.timeline.getPeriodByUid(d0.periodUid, this.i);
            return k.usToMs(this.i.getAdDurationUs(d0.adGroupIndex, d0.adIndexInAdGroup));
        }
        return this.getContentDuration();
    }

    @Override  // r3.i, r3.r
    public P getMetadataComponent() {
        return null;
    }

    @Override  // r3.i, r3.r
    public boolean getPlayWhenReady() {
        return this.l;
    }

    @Override  // r3.i, r3.r
    public ExoPlaybackException getPlaybackError() {
        return this.w.playbackError;
    }

    @Override  // r3.r
    public Looper getPlaybackLooper() {
        return this.f.getPlaybackLooper();
    }

    @Override  // r3.i, r3.r
    public L getPlaybackParameters() {
        return this.u;
    }

    @Override  // r3.i, r3.r
    public int getPlaybackState() {
        return this.w.playbackState;
    }

    @Override  // r3.i, r3.r
    public int getPlaybackSuppressionReason() {
        return this.m;
    }

    @Override  // r3.i, r3.r
    public int getRendererCount() {
        return this.c.length;
    }

    @Override  // r3.i, r3.r
    public int getRendererType(int v) {
        return ((j)this.c[v]).getTrackType();
    }

    @Override  // r3.i, r3.r
    public int getRepeatMode() {
        return this.n;
    }

    @Override  // r3.r
    public b0 getSeekParameters() {
        return this.v;
    }

    @Override  // r3.i, r3.r
    public boolean getShuffleModeEnabled() {
        return this.o;
    }

    @Override  // r3.i, r3.r
    public Q getTextComponent() {
        return null;
    }

    @Override  // r3.i, r3.r
    public long getTotalBufferedDuration() {
        return k.usToMs(this.w.totalBufferedDurationUs);
    }

    @Override  // r3.i, r3.r
    public S getVideoComponent() {
        return null;
    }

    @Override  // r3.i, r3.r
    public boolean isLoading() {
        return this.w.isLoading;
    }

    // 去混淆评级： 低(20)
    @Override  // r3.i, r3.r
    public boolean isPlayingAd() {
        return !this.e() && this.w.periodId.isAd();
    }

    @Override  // r3.r
    public void prepare(F f0) {
        this.prepare(f0, true, true);
    }

    @Override  // r3.r
    public void prepare(F f0, boolean z, boolean z1) {
        this.k = f0;
        K k0 = this.a(z, z1, true, 2);
        this.q = true;
        ++this.p;
        this.f.prepare(f0, z, z1);
        this.f(k0, false, 4, 1, false);
    }

    @Override  // r3.i, r3.r
    public void release() {
        v.i("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.11.8] [" + Y.DEVICE_DEBUG_INFO + "] [" + r3.D.registeredModules() + "]");
        this.k = null;
        this.f.release();
        this.e.removeCallbacksAndMessages(null);
        this.w = this.a(false, false, false, 1);
    }

    @Override  // r3.i, r3.r
    public void removeListener(O o0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.h;
        for(Object object0: copyOnWriteArrayList0) {
            g g0 = (g)object0;
            if(g0.listener.equals(o0)) {
                g0.release();
                copyOnWriteArrayList0.remove(g0);
            }
        }
    }

    @Override  // r3.r
    public void retry() {
        F f0 = this.k;
        if(f0 != null && this.w.playbackState == 1) {
            this.prepare(f0, false, false);
        }
    }

    @Override  // r3.i, r3.r
    public void seekTo(int v, long v1) {
        j0 j00 = this.w.timeline;
        if(v < 0 || !j00.isEmpty() && v >= j00.getWindowCount()) {
            throw new IllegalSeekPositionException(j00, v, v1);
        }
        this.r = true;
        ++this.p;
        if(this.isPlayingAd()) {
            v.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.e.obtainMessage(0, 1, -1, this.w).sendToTarget();
            return;
        }
        this.x = v;
        if(j00.isEmpty()) {
            this.z = v1 == 0x8000000000000001L ? 0L : v1;
            this.y = 0;
        }
        else {
            long v2 = v1 == 0x8000000000000001L ? j00.getWindow(v, this.a).getDefaultPositionUs() : k.msToUs(v1);
            Pair pair0 = j00.getPeriodPosition(this.a, this.i, v, v2);
            this.z = k.usToMs(v2);
            this.y = j00.getIndexOfPeriod(pair0.first);
        }
        this.f.seekTo(j00, v, k.msToUs(v1));
        this.d(new m(23));
    }

    @Override  // r3.r
    public void setForegroundMode(boolean z) {
        if(this.s != z) {
            this.s = z;
            this.f.setForegroundMode(z);
        }
    }

    @Override  // r3.i, r3.r
    public void setPlayWhenReady(boolean z) {
        this.setPlayWhenReady(z, 0);
    }

    public void setPlayWhenReady(boolean z, int v) {
        boolean z1 = this.isPlaying();
        boolean z2 = z && v == 0;
        if((this.l && this.m == 0) != z2) {
            this.f.setPlayWhenReady(z2);
        }
        boolean z3 = this.l != z;
        boolean z4 = this.m != v;
        this.l = z;
        this.m = v;
        boolean z5 = this.isPlaying();
        boolean z6 = z1 != z5;
        if(z3 || z4 || z6) {
            this.d(new r3.t(z3, z, this.w.playbackState, z4, v, z6, z5));
        }
    }

    @Override  // r3.i, r3.r
    public void setPlaybackParameters(L l0) {
        if(l0 == null) {
            l0 = L.DEFAULT;
        }
        if(this.u.equals(l0)) {
            return;
        }
        ++this.t;
        this.u = l0;
        this.f.setPlaybackParameters(l0);
        this.d(new r3.s(l0, 1));
    }

    @Override  // r3.i, r3.r
    public void setRepeatMode(int v) {
        if(this.n != v) {
            this.n = v;
            this.f.setRepeatMode(v);
            this.d(new a0(v));
        }
    }

    @Override  // r3.r
    public void setSeekParameters(b0 b00) {
        if(b00 == null) {
            b00 = b0.DEFAULT;
        }
        if(!this.v.equals(b00)) {
            this.v = b00;
            this.f.setSeekParameters(b00);
        }
    }

    @Override  // r3.i, r3.r
    public void setShuffleModeEnabled(boolean z) {
        if(this.o != z) {
            this.o = z;
            this.f.setShuffleModeEnabled(z);
            this.d(new e0(z));
        }
    }

    @Override  // r3.i, r3.r
    public void stop(boolean z) {
        if(z) {
            this.k = null;
        }
        K k0 = this.a(z, z, z, 1);
        ++this.p;
        this.f.stop(z);
        this.f(k0, false, 4, 1, false);
    }
}

