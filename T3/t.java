package t3;

import android.media.AudioTrack;
import android.os.SystemClock;
import j4.Y;
import j4.a;
import java.lang.reflect.Method;
import r3.k;

public final class t {
    public long A;
    public boolean B;
    public long C;
    public long D;
    public final s a;
    public final long[] b;
    public AudioTrack c;
    public int d;
    public int e;
    public r f;
    public int g;
    public boolean h;
    public long i;
    public long j;
    public long k;
    public Method l;
    public long m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    public t(s s0) {
        super();
        this.a = (s)a.checkNotNull(s0);
        if(Y.SDK_INT >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            }
            catch(NoSuchMethodException unused_ex) {
            }
        }
        this.b = new long[10];
    }

    public final long a() {
        AudioTrack audioTrack0 = (AudioTrack)a.checkNotNull(this.c);
        if(this.v != 0x8000000000000001L) {
            long v = SystemClock.elapsedRealtime();
            return Math.min(this.y, this.x + (v * 1000L - this.v) * ((long)this.g) / 1000000L);
        }
        int v1 = audioTrack0.getPlayState();
        if(v1 == 1) {
            return 0L;
        }
        long v2 = ((long)audioTrack0.getPlaybackHeadPosition()) & 0xFFFFFFFFL;
        if(this.h) {
            if(v1 == 2 && v2 == 0L) {
                this.s = this.q;
            }
            v2 += this.s;
        }
        if(Y.SDK_INT <= 29) {
            if(v2 == 0L && this.q > 0L && v1 == 3) {
                if(this.w == 0x8000000000000001L) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = 0x8000000000000001L;
        }
        if(this.q > v2) {
            ++this.r;
        }
        this.q = v2;
        return v2 + (this.r << 0x20);
    }

    public int getAvailableBufferSize(long v) {
        long v1 = this.a();
        return this.e - ((int)(v - v1 * ((long)this.d)));
    }

    public long getCurrentPositionUs(boolean z) {
        long v12;
        if(((AudioTrack)a.checkNotNull(this.c)).getPlayState() == 3) {
            long v = this.a() * 1000000L / ((long)this.g);
            if(v != 0L) {
                long v1 = System.nanoTime();
                if(v1 / 1000L - this.k >= 30000L) {
                    int v2 = this.t;
                    long[] arr_v = this.b;
                    arr_v[v2] = v - v1 / 1000L;
                    this.t = (v2 + 1) % 10;
                    int v3 = this.u;
                    if(v3 < 10) {
                        this.u = v3 + 1;
                    }
                    this.k = v1 / 1000L;
                    this.j = 0L;
                    for(int v4 = 0; true; ++v4) {
                        int v5 = this.u;
                        if(v4 >= v5) {
                            break;
                        }
                        this.j = arr_v[v4] / ((long)v5) + this.j;
                    }
                }
                if(!this.h) {
                    r r0 = (r)a.checkNotNull(this.f);
                    boolean z1 = r0.maybePollTimestamp(v1 / 1000L);
                    s s0 = this.a;
                    if(z1) {
                        long v6 = r0.getTimestampSystemTimeUs();
                        long v7 = r0.getTimestampPositionFrames();
                        if(Math.abs(v6 - v1 / 1000L) > 5000000L) {
                            ((D)s0).onSystemTimeUsMismatch(v7, v6, v1 / 1000L, v);
                            r0.rejectTimestamp();
                        }
                        else if(Math.abs(v7 * 1000000L / ((long)this.g) - v) > 5000000L) {
                            ((D)s0).onPositionFramesMismatch(v7, v6, v1 / 1000L, v);
                            r0.rejectTimestamp();
                        }
                        else {
                            r0.acceptTimestamp();
                        }
                    }
                    if(this.o) {
                        Method method0 = this.l;
                        if(method0 != null && v1 / 1000L - this.p >= 500000L) {
                            try {
                                long v8 = ((long)(((int)(((Integer)Y.castNonNull(((Integer)method0.invoke(a.checkNotNull(this.c), null)))))))) * 1000L - this.i;
                                this.m = v8;
                                long v9 = Math.max(v8, 0L);
                                this.m = v9;
                                if(v9 > 5000000L) {
                                    ((D)s0).onInvalidLatency(v9);
                                    this.m = 0L;
                                }
                            }
                            catch(Exception unused_ex) {
                                this.l = null;
                            }
                            this.p = v1 / 1000L;
                        }
                    }
                }
            }
        }
        long v10 = System.nanoTime();
        r r1 = (r)a.checkNotNull(this.f);
        boolean z2 = r1.hasAdvancingTimestamp();
        if(z2) {
            long v11 = r1.getTimestampPositionFrames() * 1000000L / ((long)this.g);
            v12 = v10 / 1000L - r1.getTimestampSystemTimeUs() + v11;
        }
        else {
            v12 = this.u == 0 ? this.a() * 1000000L / ((long)this.g) : this.j + v10 / 1000L;
            if(!z) {
                v12 = Math.max(0L, v12 - this.m);
            }
        }
        if(this.B != z2) {
            this.D = this.A;
            this.C = this.z;
        }
        long v13 = v10 / 1000L - this.D;
        if(v13 < 1000000L) {
            long v14 = v13 * 1000L / 1000000L;
            v12 = ((1000L - v14) * (this.C + v13) + v12 * v14) / 1000L;
        }
        this.A = v10 / 1000L;
        this.z = v12;
        this.B = z2;
        return v12;
    }

    public void handleEndOfStream(long v) {
        this.x = this.a();
        this.v = SystemClock.elapsedRealtime() * 1000L;
        this.y = v;
    }

    public boolean hasPendingData(long v) {
        return v > this.a() || this.h && ((AudioTrack)a.checkNotNull(this.c)).getPlayState() == 2 && this.a() == 0L;
    }

    public boolean isPlaying() {
        return ((AudioTrack)a.checkNotNull(this.c)).getPlayState() == 3;
    }

    public boolean isStalled(long v) {
        return this.w != 0x8000000000000001L && v > 0L && SystemClock.elapsedRealtime() - this.w >= 200L;
    }

    public boolean mayHandleBuffer(long v) {
        int v1 = ((AudioTrack)a.checkNotNull(this.c)).getPlayState();
        if(this.h) {
            switch(v1) {
                case 1: {
                    if(this.a() == 0L) {
                        return false;
                    }
                    break;
                }
                case 2: {
                    this.n = false;
                    return false;
                }
            }
        }
        boolean z = this.n;
        boolean z1 = this.hasPendingData(v);
        this.n = z1;
        if(z && !z1 && v1 != 1) {
            s s0 = this.a;
            if(s0 != null) {
                ((D)s0).onUnderrun(this.e, k.usToMs(this.i));
            }
        }
        return true;
    }

    public boolean pause() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
        this.A = 0L;
        this.D = 0L;
        if(this.v == 0x8000000000000001L) {
            ((r)a.checkNotNull(this.f)).reset();
            return true;
        }
        return false;
    }

    public void reset() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
        this.A = 0L;
        this.D = 0L;
        this.c = null;
        this.f = null;
    }

    public void setAudioTrack(AudioTrack audioTrack0, int v, int v1, int v2) {
        this.c = audioTrack0;
        this.d = v1;
        this.e = v2;
        this.f = new r(audioTrack0);
        this.g = audioTrack0.getSampleRate();
        this.h = Y.SDK_INT < 23 && (v == 5 || v == 6);
        boolean z = Y.isEncodingLinearPcm(v);
        this.o = z;
        this.i = z ? ((long)(v2 / v1)) * 1000000L / ((long)this.g) : 0x8000000000000001L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = 0x8000000000000001L;
        this.w = 0x8000000000000001L;
        this.p = 0L;
        this.m = 0L;
    }

    public void start() {
        ((r)a.checkNotNull(this.f)).reset();
    }
}

