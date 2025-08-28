package com.google.android.exoplayer2.source.hls;

import Q3.h0;
import j4.a;
import r3.F;
import v3.e;

public final class p implements h0 {
    public final int b;
    public final u c;
    public int d;

    public p(u u0, int v) {
        super();
        this.c = u0;
        this.b = v;
        this.d = -1;
    }

    public final boolean a() {
        return this.d != -3 && this.d != -2 && this.d != -1;
    }

    public void bindSampleQueue() {
        a.checkArgument(this.d == -1);
        this.d = this.c.bindSampleQueueToSampleStream(this.b);
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public boolean isReady() {
        return this.d == -3 || this.a() && this.c.isReady(this.d);
    }

    @Override  // Q3.h0
    public void maybeThrowError() {
        int v = this.d;
        u u0 = this.c;
        switch(v) {
            case -3: {
                break;
            }
            case -2: {
                throw new SampleQueueMappingException(u0.getTrackGroups().get(this.b).getFormat(0).sampleMimeType);
            }
            case -1: {
                u0.maybeThrowError();
                return;
            }
            default: {
                u0.maybeThrowError(v);
                break;
            }
        }
    }

    @Override  // Q3.h0
    public int readData(F f0, e e0, boolean z) {
        if(this.d == -3) {
            e0.addFlag(4);
            return -4;
        }
        return this.a() ? this.c.readData(this.d, f0, e0, z) : -3;
    }

    // 去混淆评级： 低(20)
    @Override  // Q3.h0
    public int skipData(long v) {
        return this.a() ? this.c.skipData(this.d, v) : 0;
    }

    public void unbindSampleQueue() {
        if(this.d != -1) {
            this.c.unbindSampleQueue(this.b);
            this.d = -1;
        }
    }
}

