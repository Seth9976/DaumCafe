package s3;

import Q3.D;
import java.util.ArrayList;
import java.util.HashMap;
import net.daum.android.cafe.widget.errorlayout.d;
import r3.h0;
import r3.j0;

public final class b {
    public final ArrayList a;
    public final HashMap b;
    public final h0 c;
    public a d;
    public a e;
    public a f;
    public j0 g;
    public boolean h;

    public b() {
        super();
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new h0();
        this.g = j0.EMPTY;
    }

    public a getLastReportedPlayingMediaPeriod() {
        return this.e;
    }

    // 去混淆评级： 低(20)
    public a getLoadingMediaPeriod() {
        return this.a.isEmpty() ? null : ((a)d.b(this.a, 1));
    }

    public a getMediaPeriodInfo(D d0) {
        return (a)this.b.get(d0);
    }

    // 去混淆评级： 低(30)
    public a getPlayingMediaPeriod() {
        return this.a.isEmpty() || this.g.isEmpty() || this.h ? null : ((a)this.a.get(0));
    }

    public a getReadingMediaPeriod() {
        return this.f;
    }

    public boolean isSeeking() {
        return this.h;
    }

    public void onMediaPeriodCreated(int v, D d0) {
        int v1 = this.g.getIndexOfPeriod(d0.periodUid);
        j0 j00 = v1 == -1 ? this.g : j0.EMPTY;
        if(v1 != -1) {
            v = this.g.getPeriod(v1, this.c).windowIndex;
        }
        a a0 = new a(d0, j00, v);
        this.a.add(a0);
        this.b.put(d0, a0);
        this.d = (a)this.a.get(0);
        if(this.a.size() == 1 && !this.g.isEmpty()) {
            this.e = this.d;
        }
    }

    public boolean onMediaPeriodReleased(D d0) {
        a a0 = (a)this.b.remove(d0);
        if(a0 == null) {
            return false;
        }
        ArrayList arrayList0 = this.a;
        arrayList0.remove(a0);
        if(this.f != null && d0.equals(this.f.mediaPeriodId)) {
            this.f = arrayList0.isEmpty() ? null : ((a)arrayList0.get(0));
        }
        if(!arrayList0.isEmpty()) {
            this.d = (a)arrayList0.get(0);
        }
        return true;
    }

    public void onPositionDiscontinuity(int v) {
        this.e = this.d;
    }

    public void onReadingStarted(D d0) {
        this.f = (a)this.b.get(d0);
    }

    public void onSeekProcessed() {
        this.h = false;
        this.e = this.d;
    }

    public void onSeekStarted() {
        this.h = true;
    }

    public void onTimelineChanged(j0 j00) {
        h0 h00;
        for(int v = 0; true; ++v) {
            ArrayList arrayList0 = this.a;
            h00 = this.c;
            if(v >= arrayList0.size()) {
                break;
            }
            a a0 = (a)arrayList0.get(v);
            int v1 = j00.getIndexOfPeriod(a0.mediaPeriodId.periodUid);
            if(v1 != -1) {
                h0 h01 = j00.getPeriod(v1, h00);
                a0 = new a(a0.mediaPeriodId, j00, h01.windowIndex);
            }
            arrayList0.set(v, a0);
            this.b.put(a0.mediaPeriodId, a0);
        }
        a a1 = this.f;
        if(a1 != null) {
            int v2 = j00.getIndexOfPeriod(a1.mediaPeriodId.periodUid);
            if(v2 != -1) {
                h0 h02 = j00.getPeriod(v2, h00);
                a1 = new a(a1.mediaPeriodId, j00, h02.windowIndex);
            }
            this.f = a1;
        }
        this.g = j00;
        this.e = this.d;
    }

    public a tryResolveWindowIndex(int v) {
        a a0 = null;
        for(int v1 = 0; true; ++v1) {
            ArrayList arrayList0 = this.a;
            if(v1 >= arrayList0.size()) {
                break;
            }
            a a1 = (a)arrayList0.get(v1);
            int v2 = this.g.getIndexOfPeriod(a1.mediaPeriodId.periodUid);
            if(v2 != -1 && this.g.getPeriod(v2, this.c).windowIndex == v) {
                if(a0 != null) {
                    return null;
                }
                a0 = a1;
            }
        }
        return a0;
    }
}

