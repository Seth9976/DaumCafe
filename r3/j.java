package r3;

import Q3.C;
import Q3.D;
import Q3.F;
import android.util.Pair;
import com.google.android.exoplayer2.trackselection.x;
import com.google.android.exoplayer2.trackselection.y;
import h4.b;
import j4.a;

public final class J {
    public final h0 a;
    public final i0 b;
    public long c;
    public j0 d;
    public int e;
    public boolean f;
    public H g;
    public H h;
    public H i;
    public int j;
    public Object k;
    public long l;

    public J() {
        super();
        this.a = new h0();
        this.b = new i0();
        this.d = j0.EMPTY;
    }

    public final I a(H h0, long v) {
        I i0 = h0.info;
        long v1 = h0.getRendererOffset() + i0.durationUs - v;
        h0 h00 = this.a;
        if(i0.isLastInTimelinePeriod) {
            int v2 = this.d.getIndexOfPeriod(i0.id.periodUid);
            int v3 = this.d.getNextPeriodIndex(v2, this.a, this.b, this.e, this.f);
            if(v3 == -1) {
                return null;
            }
            int v4 = this.d.getPeriod(v3, h00, true).windowIndex;
            Object object0 = h00.uid;
            long v5 = i0.id.windowSequenceNumber;
            if(this.d.getWindow(v4, this.b).firstPeriodIndex == v3) {
                Pair pair0 = this.d.getPeriodPosition(this.b, this.a, v4, 0x8000000000000001L, Math.max(0L, v1));
                if(pair0 == null) {
                    return null;
                }
                Object object1 = pair0.first;
                long v6 = (long)(((Long)pair0.second));
                H h1 = h0.getNext();
                if(h1 != null && h1.uid.equals(object1)) {
                    return this.b(this.f(object1, v6, h1.info.id.windowSequenceNumber), 0x8000000000000001L, v6);
                }
                long v7 = this.c;
                this.c = v7 + 1L;
                return this.b(this.f(object1, v6, v7), 0x8000000000000001L, v6);
            }
            return this.b(this.f(object0, 0L, v5), 0L, 0L);
        }
        D d0 = i0.id;
        this.d.getPeriodByUid(d0.periodUid, h00);
        if(d0.isAd()) {
            int v8 = d0.adGroupIndex;
            int v9 = h00.getAdCountInAdGroup(v8);
            if(v9 == -1) {
                return null;
            }
            int v10 = h00.getNextAdIndexToPlay(v8, d0.adIndexInAdGroup);
            if(v10 < v9) {
                return h00.isAdAvailable(v8, v10) ? this.c(d0.periodUid, v8, v10, i0.contentPositionUs, d0.windowSequenceNumber) : null;
            }
            long v11 = i0.contentPositionUs;
            if(v11 == 0x8000000000000001L) {
                Pair pair1 = this.d.getPeriodPosition(this.b, this.a, this.a.windowIndex, 0x8000000000000001L, Math.max(0L, v1));
                return pair1 == null ? null : this.d(d0.periodUid, ((long)(((Long)pair1.second))), d0.windowSequenceNumber);
            }
            return this.d(d0.periodUid, v11, d0.windowSequenceNumber);
        }
        int v12 = h00.getAdGroupIndexForPositionUs(i0.endPositionUs);
        if(v12 == -1) {
            return this.d(d0.periodUid, i0.durationUs, d0.windowSequenceNumber);
        }
        int v13 = h00.getFirstAdIndexToPlay(v12);
        return h00.isAdAvailable(v12, v13) ? this.c(d0.periodUid, v12, v13, i0.durationUs, d0.windowSequenceNumber) : null;
    }

    public H advancePlayingPeriod() {
        H h0 = this.g;
        if(h0 == null) {
            return null;
        }
        if(h0 == this.h) {
            this.h = h0.getNext();
        }
        this.g.release();
        int v = this.j - 1;
        this.j = v;
        if(v == 0) {
            this.i = null;
            this.k = this.g.uid;
            this.l = this.g.info.id.windowSequenceNumber;
        }
        H h1 = this.g.getNext();
        this.g = h1;
        return h1;
    }

    public H advanceReadingPeriod() {
        a.checkState(this.h != null && this.h.getNext() != null);
        H h0 = this.h.getNext();
        this.h = h0;
        return h0;
    }

    public final I b(D d0, long v, long v1) {
        h0 h00 = this.a;
        this.d.getPeriodByUid(d0.periodUid, h00);
        if(d0.isAd()) {
            return h00.isAdAvailable(d0.adGroupIndex, d0.adIndexInAdGroup) ? this.c(d0.periodUid, d0.adGroupIndex, d0.adIndexInAdGroup, v, d0.windowSequenceNumber) : null;
        }
        return this.d(d0.periodUid, v1, d0.windowSequenceNumber);
    }

    public final I c(Object object0, int v, int v1, long v2, long v3) {
        D d0 = new D(object0, v, v1, v3);
        long v4 = this.d.getPeriodByUid(d0.periodUid, this.a).getAdDurationUs(d0.adGroupIndex, d0.adIndexInAdGroup);
        return v1 == this.a.getFirstAdIndexToPlay(v) ? new I(d0, this.a.getAdResumePositionUs(), v2, 0x8000000000000001L, v4, false, false) : new I(d0, 0L, v2, 0x8000000000000001L, v4, false, false);
    }

    public void clear(boolean z) {
        H h0 = this.g;
        if(h0 != null) {
            this.k = z ? h0.uid : null;
            this.l = h0.info.id.windowSequenceNumber;
            this.removeAfter(h0);
            h0.release();
        }
        else if(!z) {
            this.k = null;
        }
        this.g = null;
        this.i = null;
        this.h = null;
        this.j = 0;
    }

    public final I d(Object object0, long v, long v1) {
        int v2 = this.a.getAdGroupIndexAfterPositionUs(v);
        D d0 = new D(object0, v1, v2);
        boolean z = !d0.isAd() && d0.nextAdGroupIndex == -1;
        boolean z1 = this.e(d0, z);
        long v3 = v2 == -1 ? 0x8000000000000001L : this.a.getAdGroupTimeUs(v2);
        return v3 == 0x8000000000000001L || v3 == 0x8000000000000000L ? new I(d0, v, 0x8000000000000001L, v3, this.a.durationUs, z, z1) : new I(d0, v, 0x8000000000000001L, v3, v3, z, z1);
    }

    public final boolean e(D d0, boolean z) {
        int v = this.d.getIndexOfPeriod(d0.periodUid);
        h0 h00 = this.d.getPeriod(v, this.a);
        return !this.d.getWindow(h00.windowIndex, this.b).isDynamic && this.d.isLastPeriod(v, this.a, this.b, this.e, this.f) && z;
    }

    public H enqueueNextMediaPeriodHolder(Y[] arr_y, x x0, b b0, F f0, I i0, y y0) {
        long v;
        H h0 = this.i;
        if(h0 != null) {
            v = h0.getRendererOffset() + this.i.info.durationUs - i0.startPositionUs;
        }
        else if(i0.id.isAd()) {
            v = i0.contentPositionUs;
            if(v == 0x8000000000000001L) {
                v = 0L;
            }
        }
        else {
            v = 0L;
        }
        H h1 = new H(arr_y, v, x0, b0, f0, i0, y0);
        H h2 = this.i;
        if(h2 == null) {
            this.g = h1;
            this.h = h1;
        }
        else {
            h2.setNext(h1);
        }
        this.k = null;
        this.i = h1;
        ++this.j;
        return h1;
    }

    public final D f(Object object0, long v, long v1) {
        this.d.getPeriodByUid(object0, this.a);
        int v2 = this.a.getAdGroupIndexForPositionUs(v);
        return v2 == -1 ? new D(object0, v1, this.a.getAdGroupIndexAfterPositionUs(v)) : new D(object0, v2, this.a.getFirstAdIndexToPlay(v2), v1);
    }

    public final boolean g() {
        H h0 = this.g;
        if(h0 == null) {
            return true;
        }
        int v = this.d.getIndexOfPeriod(h0.uid);
        while(true) {
            v = this.d.getNextPeriodIndex(v, this.a, this.b, this.e, this.f);
            while(h0.getNext() != null && !h0.info.isLastInTimelinePeriod) {
                h0 = h0.getNext();
            }
            H h1 = h0.getNext();
            if(v == -1 || h1 == null || this.d.getIndexOfPeriod(h1.uid) != v) {
                break;
            }
            h0 = h1;
        }
        boolean z = this.removeAfter(h0);
        h0.info = this.getUpdatedMediaPeriodInfo(h0.info);
        return !z;
    }

    public H getLoadingPeriod() {
        return this.i;
    }

    public I getNextMediaPeriodInfo(long v, K k0) {
        return this.i == null ? this.b(k0.periodId, k0.contentPositionUs, k0.startPositionUs) : this.a(this.i, v);
    }

    public H getPlayingPeriod() {
        return this.g;
    }

    public H getReadingPeriod() {
        return this.h;
    }

    public I getUpdatedMediaPeriodInfo(I i0) {
        D d0 = i0.id;
        boolean z = !d0.isAd() && d0.nextAdGroupIndex == -1;
        boolean z1 = this.e(d0, z);
        h0 h00 = this.a;
        this.d.getPeriodByUid(i0.id.periodUid, h00);
        if(d0.isAd()) {
            long v = h00.getAdDurationUs(d0.adGroupIndex, d0.adIndexInAdGroup);
            return new I(d0, i0.startPositionUs, i0.contentPositionUs, i0.endPositionUs, v, z, z1);
        }
        return i0.endPositionUs == 0x8000000000000001L || i0.endPositionUs == 0x8000000000000000L ? new I(d0, i0.startPositionUs, i0.contentPositionUs, i0.endPositionUs, h00.getDurationUs(), z, z1) : new I(d0, i0.startPositionUs, i0.contentPositionUs, i0.endPositionUs, i0.endPositionUs, z, z1);
    }

    public boolean isLoading(C c0) {
        return this.i != null && this.i.mediaPeriod == c0;
    }

    public void reevaluateBuffer(long v) {
        H h0 = this.i;
        if(h0 != null) {
            h0.reevaluateBuffer(v);
        }
    }

    public boolean removeAfter(H h0) {
        boolean z = false;
        a.checkState(h0 != null);
        this.i = h0;
        while(h0.getNext() != null) {
            h0 = h0.getNext();
            if(h0 == this.h) {
                this.h = this.g;
                z = true;
            }
            h0.release();
            --this.j;
        }
        this.i.setNext(null);
        return z;
    }

    public D resolveMediaPeriodIdForAds(Object object0, long v) {
        H h0;
        h0 h00 = this.a;
        int v1 = this.d.getPeriodByUid(object0, h00).windowIndex;
        Object object1 = this.k;
        if(object1 != null) {
            int v2 = this.d.getIndexOfPeriod(object1);
            if(v2 != -1 && this.d.getPeriod(v2, h00).windowIndex == v1) {
                return this.f(object0, v, this.l);
            }
        }
        for(h0 = this.g; h0 != null; h0 = h0.getNext()) {
            if(h0.uid.equals(object0)) {
                return this.f(object0, v, h0.info.id.windowSequenceNumber);
            }
        }
        for(H h1 = this.g; h1 != null; h1 = h1.getNext()) {
            int v3 = this.d.getIndexOfPeriod(h1.uid);
            if(v3 != -1 && this.d.getPeriod(v3, h00).windowIndex == v1) {
                return this.f(object0, v, h1.info.id.windowSequenceNumber);
            }
        }
        long v4 = this.c;
        this.c = v4 + 1L;
        if(this.g == null) {
            this.k = object0;
            this.l = v4;
            return this.f(object0, v, v4);
        }
        return this.f(object0, v, v4);
    }

    public void setTimeline(j0 j00) {
        this.d = j00;
    }

    // 去混淆评级： 低(20)
    public boolean shouldLoadNextMediaPeriod() {
        return this.i == null || !this.i.info.isFinal && this.i.isFullyBuffered() && this.i.info.durationUs != 0x8000000000000001L && this.j < 100;
    }

    public boolean updateQueuedPeriods(long v, long v1) {
        I i1;
        H h0 = this.g;
        H h1 = null;
        while(h0 != null) {
            I i0 = h0.info;
            if(h1 == null) {
                i1 = this.getUpdatedMediaPeriodInfo(i0);
            }
            else {
                I i2 = this.a(h1, v);
                if(i2 == null) {
                    return !this.removeAfter(h1);
                }
                if(i0.startPositionUs != i2.startPositionUs || !i0.id.equals(i2.id)) {
                    return !this.removeAfter(h1);
                }
                i1 = i2;
            }
            h0.info = i1.copyWithContentPositionUs(i0.contentPositionUs);
            long v2 = i1.durationUs;
            if(i0.durationUs != 0x8000000000000001L && i0.durationUs != v2) {
                long v3 = v2 == 0x8000000000000001L ? 0x7FFFFFFFFFFFFFFFL : h0.toRendererTime(v2);
                boolean z = h0 == this.h && (v1 == 0x8000000000000000L || v1 >= v3);
                return !this.removeAfter(h0) && !z;
            }
            h1 = h0;
            h0 = h0.getNext();
        }
        return true;
    }

    public boolean updateRepeatMode(int v) {
        this.e = v;
        return this.g();
    }

    public boolean updateShuffleModeEnabled(boolean z) {
        this.f = z;
        return this.g();
    }
}

