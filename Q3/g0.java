package Q3;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession.DrmSessionException;
import h4.b;
import j4.Y;
import j4.a;
import j4.z;
import v3.e;
import w3.n;
import w3.p;
import x3.E;
import x3.F;

public class g0 implements F {
    public int A;
    public boolean B;
    public Format C;
    public long D;
    public boolean E;
    public final d0 a;
    public final e0 b;
    public final p c;
    public f0 d;
    public final Looper e;
    public Format f;
    public n g;
    public int h;
    public int[] i;
    public long[] j;
    public int[] k;
    public int[] l;
    public long[] m;
    public E[] n;
    public Format[] o;
    public int p;
    public int q;
    public int r;
    public int s;
    public long t;
    public long u;
    public boolean v;
    public boolean w;
    public boolean x;
    public Format y;
    public Format z;

    public g0(b b0, Looper looper0, p p0) {
        super();
        this.a = new d0(b0);
        this.e = looper0;
        this.c = p0;
        this.b = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.h = 1000;
        this.i = new int[1000];
        this.j = new long[1000];
        this.m = new long[1000];
        this.l = new int[1000];
        this.k = new int[1000];
        this.n = new E[1000];
        this.o = new Format[1000];
        this.t = 0x8000000000000000L;
        this.u = 0x8000000000000000L;
        this.x = true;
        this.w = true;
    }

    public final long a(int v) {
        this.t = Math.max(this.t, this.d(v));
        int v1 = this.p - v;
        this.p = v1;
        this.q += v;
        int v2 = this.r + v;
        this.r = v2;
        int v3 = this.h;
        if(v2 >= v3) {
            this.r = v2 - v3;
        }
        int v4 = this.s - v;
        this.s = v4;
        if(v4 < 0) {
            this.s = 0;
        }
        if(v1 == 0) {
            int v5 = this.r;
            if(v5 != 0) {
                v3 = v5;
            }
            return this.j[v3 - 1] + ((long)this.k[v3 - 1]);
        }
        return this.j[this.r];
    }

    public final int advanceTo(long v) {
        int v2;
        __monitor_enter(this);
        try {
            int v1 = this.e(this.s);
            if(this.f() && v >= this.m[v1]) {
                v2 = this.c(v, v1, this.p - this.s, true);
                if(v2 != -1) {
                    this.s += v2;
                    goto label_10;
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return v2;
    label_12:
        __monitor_exit(this);
        return 0;
    label_14:
        __monitor_exit(this);
        return 0;
    }

    public final int advanceToEnd() {
        __monitor_enter(this);
        int v = this.p - this.s;
        this.s = this.p;
        __monitor_exit(this);
        return v;
    }

    public final long b(int v) {
        int v1 = this.getWriteIndex() - v;
        boolean z = false;
        a.checkArgument(v1 >= 0 && v1 <= this.p - this.s);
        int v2 = this.p - v1;
        this.p = v2;
        this.u = Math.max(this.t, this.d(v2));
        if(v1 == 0 && this.v) {
            z = true;
        }
        this.v = z;
        int v3 = this.p;
        if(v3 != 0) {
            int v4 = this.e(v3 - 1);
            return this.j[v4] + ((long)this.k[v4]);
        }
        return 0L;
    }

    public final int c(long v, int v1, int v2, boolean z) {
        int v3 = -1;
        for(int v4 = 0; v4 < v2 && this.m[v1] <= v; ++v4) {
            if(!z || (this.l[v1] & 1) != 0) {
                v3 = v4;
            }
            ++v1;
            v1 = v1 == this.h ? 0 : v1 + 1;
        }
        return v3;
    }

    public final long d(int v) {
        long v1 = 0x8000000000000000L;
        if(v == 0) {
            return 0x8000000000000000L;
        }
        int v2 = this.e(v - 1);
        for(int v3 = 0; v3 < v; ++v3) {
            v1 = Math.max(v1, this.m[v2]);
            if((this.l[v2] & 1) != 0) {
                break;
            }
            --v2;
            v2 = v2 == -1 ? this.h - 1 : v2 - 1;
        }
        return v1;
    }

    public long discardSampleMetadataToRead() {
        long v1;
        __monitor_enter(this);
        try {
            int v = this.s;
            if(v != 0) {
                v1 = this.a(v);
                goto label_8;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_8:
        __monitor_exit(this);
        return v1;
    label_10:
        __monitor_exit(this);
        return -1L;
    }

    public final void discardTo(long v, boolean z, boolean z1) {
        long v2;
        d0 d00 = this.a;
        __monitor_enter(this);
        try {
            int v1 = this.p;
            v2 = -1L;
            if(v1 == 0) {
                goto label_22;
            }
            else {
                int v3 = this.r;
                if(v >= this.m[v3]) {
                    if(z1) {
                        int v4 = this.s;
                        if(v4 != v1) {
                            v1 = v4 + 1;
                        }
                    }
                    int v5 = this.c(v, v3, v1, z);
                    if(v5 != -1) {
                        v2 = this.a(v5);
                    }
                    goto label_18;
                }
                else {
                    goto label_20;
                }
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        goto label_23;
    label_20:
        __monitor_exit(this);
        goto label_23;
    label_22:
        __monitor_exit(this);
    label_23:
        d00.discardDownstreamTo(v2);
    }

    public final void discardToEnd() {
        long v1;
        d0 d00 = this.a;
        __monitor_enter(this);
        try {
            int v = this.p;
            if(v == 0) {
                goto label_11;
            }
            else {
                v1 = this.a(v);
                goto label_9;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        goto label_13;
    label_11:
        __monitor_exit(this);
        v1 = -1L;
    label_13:
        d00.discardDownstreamTo(v1);
    }

    public final void discardToRead() {
        long v = this.discardSampleMetadataToRead();
        this.a.discardDownstreamTo(v);
    }

    public final void discardUpstreamSamples(int v) {
        long v1 = this.b(v);
        this.a.discardUpstreamSampleBytes(v1);
    }

    public final int e(int v) {
        int v1 = this.r + v;
        return v1 < this.h ? v1 : v1 - this.h;
    }

    public final boolean f() {
        return this.s != this.p;
    }

    @Override  // x3.F
    public final void format(Format format0) {
        Format format1 = this.getAdjustedUpstreamFormat(format0);
        boolean z = false;
        this.B = false;
        this.C = format0;
        __monitor_enter(this);
        try {
            if(format1 == null) {
                this.x = true;
                goto label_21;
            }
            else {
                this.x = false;
                if(Y.areEqual(format1, this.y)) {
                    goto label_21;
                }
                else {
                    this.y = Y.areEqual(format1, this.z) ? this.z : format1;
                    goto label_18;
                }
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        z = true;
        goto label_22;
    label_21:
        __monitor_exit(this);
    label_22:
        f0 f00 = this.d;
        if(f00 != null && z) {
            f00.onUpstreamFormatChanged(format1);
        }
    }

    // 去混淆评级： 低(30)
    public final boolean g(int v) {
        return this.c == p.DUMMY ? true : this.g == null || this.g.getState() == 4 || (this.l[v] & 0x40000000) == 0 && this.g.playClearSamplesWithoutKeys();
    }

    public Format getAdjustedUpstreamFormat(Format format0) {
        long v = this.D;
        if(v != 0L) {
            return format0.subsampleOffsetUs == 0x7FFFFFFFFFFFFFFFL ? format0 : format0.copyWithSubsampleOffsetUs(format0.subsampleOffsetUs + v);
        }
        return format0;
    }

    public final int getFirstIndex() {
        return this.q;
    }

    public final long getFirstTimestampUs() {
        long v;
        __monitor_enter(this);
        try {
            v = this.p == 0 ? 0x8000000000000000L : this.m[this.r];
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v;
    }

    public final long getLargestQueuedTimestampUs() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.u;
    }

    public final int getReadIndex() {
        return this.q + this.s;
    }

    public final Format getUpstreamFormat() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.x ? null : this.y;
    }

    public final int getWriteIndex() {
        return this.q + this.p;
    }

    public final void h(Format format0, r3.F f0) {
        f0.format = format0;
        boolean z = this.f == null;
        DrmInitData drmInitData0 = z ? null : this.f.drmInitData;
        this.f = format0;
        p p0 = this.c;
        if(p0 == p.DUMMY) {
            return;
        }
        DrmInitData drmInitData1 = format0.drmInitData;
        f0.includesDrmSession = true;
        f0.drmSession = this.g;
        if(!z && Y.areEqual(drmInitData0, drmInitData1)) {
            return;
        }
        n n0 = this.g;
        n n1 = drmInitData1 == null ? p0.acquirePlaceholderSession(this.e, z.getTrackType(format0.sampleMimeType)) : p0.acquireSession(this.e, drmInitData1);
        this.g = n1;
        f0.drmSession = n1;
        if(n0 != null) {
            n0.release();
        }
    }

    public final boolean isLastSampleQueued() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.v;
    }

    public boolean isReady(boolean z) {
        boolean z2;
        boolean z1 = true;
        __monitor_enter(this);
        try {
            if(this.f()) {
                int v = this.e(this.s);
                if(this.o[v] == this.f) {
                    z2 = this.g(v);
                    goto label_10;
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return z2;
    label_12:
        __monitor_exit(this);
        return true;
    label_14:
        if(!z && !this.v) {
            Format format0 = this.y;
            if(format0 == null) {
                z1 = false;
            }
            else if(format0 == this.f) {
                z1 = false;
            }
        }
        __monitor_exit(this);
        return z1;
    }

    public void maybeThrowError() {
        if(this.g != null && this.g.getState() == 1) {
            throw (DrmSession.DrmSessionException)a.checkNotNull(this.g.getError());
        }
    }

    public final int peekSourceId() {
        int v1;
        __monitor_enter(this);
        try {
            int v = this.e(this.s);
            v1 = this.f() ? this.i[v] : this.A;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v1;
    }

    public void preRelease() {
        this.discardToEnd();
        n n0 = this.g;
        if(n0 != null) {
            n0.release();
            this.g = null;
            this.f = null;
        }
    }

    public int read(r3.F f0, e e0, boolean z, boolean z1, long v) {
        int v2;
        e0 e00 = this.b;
        __monitor_enter(this);
        try {
            e0.waitingForKeys = false;
            int v1 = -1;
            while(true) {
                boolean z2 = this.f();
                if(!z2) {
                    break;
                }
                v1 = this.e(this.s);
                if(this.m[v1] >= v || !z.allSamplesAreSyncSamples(this.o[v1].sampleMimeType)) {
                    break;
                }
                ++this.s;
            }
            v2 = -3;
            if(!z2) {
                if(z1 || this.v) {
                    e0.setFlags(4);
                    goto label_34;
                }
                else {
                    goto label_37;
                }
            }
            else if(z) {
                this.h(this.o[v1], f0);
                goto label_44;
            }
            else if(this.o[v1] != this.f) {
                this.h(this.o[v1], f0);
                goto label_44;
            }
            else if(this.g(v1)) {
                e0.setFlags(this.l[v1]);
                long v3 = this.m[v1];
                e0.timeUs = v3;
                if(v3 < v) {
                    e0.addFlag(0x80000000);
                }
                if(!e0.isFlagsOnly()) {
                    e00.size = this.k[v1];
                    e00.offset = this.j[v1];
                    e00.cryptoData = this.n[v1];
                    ++this.s;
                }
                goto label_34;
            }
            else {
                e0.waitingForKeys = true;
                goto label_47;
            }
            goto label_48;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_34:
        __monitor_exit(this);
        v2 = -4;
        goto label_48;
    label_37:
        Format format0 = this.y;
        if(format0 == null || !z && format0 == this.f) {
        label_47:
            __monitor_exit(this);
        }
        else {
            try {
                this.h(((Format)a.checkNotNull(format0)), f0);
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_44:
            __monitor_exit(this);
            v2 = -5;
        }
    label_48:
        if(v2 == -4 && !e0.isEndOfStream() && !e0.isFlagsOnly()) {
            this.a.readToBuffer(e0, this.b);
        }
        return v2;
    }

    public void release() {
        this.reset(true);
        n n0 = this.g;
        if(n0 != null) {
            n0.release();
            this.g = null;
            this.f = null;
        }
    }

    public final void reset() {
        this.reset(false);
    }

    public void reset(boolean z) {
        this.a.reset();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.w = true;
        this.t = 0x8000000000000000L;
        this.u = 0x8000000000000000L;
        this.v = false;
        this.z = null;
        if(z) {
            this.C = null;
            this.y = null;
            this.x = true;
        }
    }

    @Override  // x3.F
    public final int sampleData(x3.n n0, int v, boolean z) {
        return this.a.sampleData(n0, v, z);
    }

    @Override  // x3.F
    public final void sampleData(j4.E e0, int v) {
        this.a.sampleData(e0, v);
    }

    @Override  // x3.F
    public final void sampleMetadata(long v, int v1, int v2, int v3, E e0) {
        if(this.B) {
            this.format(this.C);
        }
        long v4 = v + this.D;
        if(this.E) {
            if((v1 & 1) != 0) {
                __monitor_enter(this);
                try {
                    if(this.p == 0) {
                        goto label_28;
                    }
                    else if(Math.max(this.t, this.d(this.s)) < v4) {
                        int v5 = this.p;
                        int v6 = this.e(v5 - 1);
                        while(v5 > this.s && this.m[v6] >= v4) {
                            --v5;
                            if(v6 - 1 == -1) {
                                v6 = this.h - 1;
                            }
                            else {
                                --v6;
                            }
                        }
                        this.b(this.q + v5);
                        goto label_22;
                    }
                    else {
                        goto label_25;
                    }
                    goto label_30;
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
            label_22:
                __monitor_exit(this);
                boolean z = true;
                goto label_30;
            label_25:
                __monitor_exit(this);
                z = false;
                goto label_30;
            label_28:
                z = v4 > this.t;
                __monitor_exit(this);
            label_30:
                if(z) {
                    this.E = false;
                    goto label_34;
                }
            }
            return;
        }
    label_34:
        long v7 = this.a.getTotalBytesWritten();
        __monitor_enter(this);
        try {
            if(this.w) {
                goto label_37;
            }
            goto label_41;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_37:
        if((v1 & 1) == 0) {
            __monitor_exit(this);
            return;
        }
        try {
            this.w = false;
        label_41:
            a.checkState(!this.x);
            this.v = (0x20000000 & v1) != 0;
            this.u = Math.max(this.u, v4);
            int v8 = this.e(this.p);
            this.m[v8] = v4;
            long[] arr_v = this.j;
            arr_v[v8] = v7 - ((long)v2) - ((long)v3);
            this.k[v8] = v2;
            this.l[v8] = v1;
            this.n[v8] = e0;
            Format format0 = this.y;
            this.o[v8] = format0;
            this.i[v8] = this.A;
            this.z = format0;
            int v9 = this.p + 1;
            this.p = v9;
            int v10 = this.h;
            if(v9 == v10) {
                int[] arr_v1 = new int[v10 + 1000];
                long[] arr_v2 = new long[v10 + 1000];
                long[] arr_v3 = new long[v10 + 1000];
                int[] arr_v4 = new int[v10 + 1000];
                int[] arr_v5 = new int[v10 + 1000];
                E[] arr_e = new E[v10 + 1000];
                Format[] arr_format = new Format[v10 + 1000];
                int v11 = v10 - this.r;
                System.arraycopy(arr_v, this.r, arr_v2, 0, v11);
                System.arraycopy(this.m, this.r, arr_v3, 0, v11);
                System.arraycopy(this.l, this.r, arr_v4, 0, v11);
                System.arraycopy(this.k, this.r, arr_v5, 0, v11);
                System.arraycopy(this.n, this.r, arr_e, 0, v11);
                System.arraycopy(this.o, this.r, arr_format, 0, v11);
                System.arraycopy(this.i, this.r, arr_v1, 0, v11);
                int v12 = this.r;
                System.arraycopy(this.j, 0, arr_v2, v11, v12);
                System.arraycopy(this.m, 0, arr_v3, v11, v12);
                System.arraycopy(this.l, 0, arr_v4, v11, v12);
                System.arraycopy(this.k, 0, arr_v5, v11, v12);
                System.arraycopy(this.n, 0, arr_e, v11, v12);
                System.arraycopy(this.o, 0, arr_format, v11, v12);
                System.arraycopy(this.i, 0, arr_v1, v11, v12);
                this.j = arr_v2;
                this.m = arr_v3;
                this.l = arr_v4;
                this.k = arr_v5;
                this.n = arr_e;
                this.o = arr_format;
                this.i = arr_v1;
                this.r = 0;
                this.h = v10 + 1000;
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
        __monitor_exit(this);
    }

    public final boolean seekTo(int v) {
        __monitor_enter(this);
        try {
            __monitor_enter(this);
            try {
                this.s = 0;
                this.a.rewind();
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
            __monitor_exit(this);
            int v1 = this.q;
            if(v >= v1 && v <= this.p + v1) {
                this.s = v - v1;
                goto label_16;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_16:
        __monitor_exit(this);
        return true;
    label_18:
        __monitor_exit(this);
        return false;
    }

    public final boolean seekTo(long v, boolean z) {
        __monitor_enter(this);
        try {
            __monitor_enter(this);
            try {
                this.s = 0;
                this.a.rewind();
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
            __monitor_exit(this);
            int v1 = this.e(this.s);
            if(this.f() && v >= this.m[v1] && (v <= this.u || z)) {
                int v2 = this.c(v, v1, this.p - this.s, true);
                if(v2 != -1) {
                    this.s += v2;
                    goto label_18;
                }
                goto label_20;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_18:
        __monitor_exit(this);
        return true;
    label_20:
        __monitor_exit(this);
        return false;
    label_22:
        __monitor_exit(this);
        return false;
    }

    public final void setSampleOffsetUs(long v) {
        if(this.D != v) {
            this.D = v;
            this.B = true;
        }
    }

    public final void setUpstreamFormatChangeListener(f0 f00) {
        this.d = f00;
    }

    public final void sourceId(int v) {
        this.A = v;
    }

    public final void splice() {
        this.E = true;
    }
}

