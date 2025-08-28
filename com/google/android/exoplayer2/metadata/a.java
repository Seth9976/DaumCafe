package com.google.android.exoplayer2.metadata;

import J3.b;
import J3.c;
import J3.d;
import J3.e;
import J3.f;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.ArrayList;
import java.util.Arrays;
import r3.F;
import r3.j;

public final class a extends j implements Handler.Callback {
    public final d m;
    public final f n;
    public final Handler o;
    public final e p;
    public final Metadata[] q;
    public final long[] r;
    public int s;
    public int t;
    public b u;
    public boolean v;
    public long w;

    public a(f f0, Looper looper0) {
        this(f0, looper0, d.DEFAULT);
    }

    public a(f f0, Looper looper0, d d0) {
        super(4);
        this.n = (f)j4.a.checkNotNull(f0);
        this.o = looper0 == null ? null : Y.createHandler(looper0, this);
        this.m = (d)j4.a.checkNotNull(d0);
        this.p = new e();
        this.q = new Metadata[5];
        this.r = new long[5];
    }

    @Override  // r3.j
    public final void b() {
        Arrays.fill(this.q, null);
        this.s = 0;
        this.t = 0;
        this.u = null;
    }

    @Override  // r3.j
    public final void d(long v, boolean z) {
        Arrays.fill(this.q, null);
        this.s = 0;
        this.t = 0;
        this.v = false;
    }

    @Override  // r3.j
    public final void h(Format[] arr_format, long v) {
        this.u = ((c)this.m).createDecoder(arr_format[0]);
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        if(message0.what != 0) {
            throw new IllegalStateException();
        }
        this.n.onMetadata(((Metadata)message0.obj));
        return true;
    }

    @Override  // r3.j
    public boolean isEnded() {
        return this.v;
    }

    @Override  // r3.j
    public boolean isReady() {
        return true;
    }

    public final void j(Metadata metadata0, ArrayList arrayList0) {
        for(int v = 0; v < metadata0.length(); ++v) {
            Format format0 = metadata0.get(v).getWrappedMetadataFormat();
            if(format0 == null) {
                arrayList0.add(metadata0.get(v));
            }
            else {
                c c0 = (c)this.m;
                if(c0.supportsFormat(format0)) {
                    b b0 = c0.createDecoder(format0);
                    byte[] arr_b = (byte[])j4.a.checkNotNull(metadata0.get(v).getWrappedMetadataBytes());
                    this.p.clear();
                    this.p.ensureSpaceForWrite(arr_b.length);
                    this.p.data.put(arr_b);
                    this.p.flip();
                    Metadata metadata1 = b0.decode(this.p);
                    if(metadata1 != null) {
                        this.j(metadata1, arrayList0);
                    }
                }
                else {
                    arrayList0.add(metadata0.get(v));
                }
            }
        }
    }

    @Override  // r3.j
    public void render(long v, long v1) {
        long[] arr_v = this.r;
        Metadata[] arr_metadata = this.q;
        if(!this.v && this.t < 5) {
            e e0 = this.p;
            e0.clear();
            F f0 = this.c;
            f0.clear();
            int v2 = this.i(f0, e0, false);
            if(v2 != -4) {
                if(v2 == -5) {
                    this.w = ((Format)j4.a.checkNotNull(f0.format)).subsampleOffsetUs;
                }
            }
            else if(e0.isEndOfStream()) {
                this.v = true;
            }
            else if(!e0.isDecodeOnly()) {
                e0.subsampleOffsetUs = this.w;
                e0.flip();
                Metadata metadata0 = this.u.decode(e0);
                if(metadata0 != null) {
                    ArrayList arrayList0 = new ArrayList(metadata0.length());
                    this.j(metadata0, arrayList0);
                    if(!arrayList0.isEmpty()) {
                        Metadata metadata1 = new Metadata(arrayList0);
                        int v3 = this.t;
                        int v4 = (this.s + v3) % 5;
                        arr_metadata[v4] = metadata1;
                        arr_v[v4] = e0.timeUs;
                        this.t = v3 + 1;
                    }
                }
            }
        }
        if(this.t > 0) {
            int v5 = this.s;
            if(arr_v[v5] <= v) {
                Metadata metadata2 = (Metadata)Y.castNonNull(arr_metadata[v5]);
                Handler handler0 = this.o;
                if(handler0 == null) {
                    this.n.onMetadata(metadata2);
                }
                else {
                    handler0.obtainMessage(0, metadata2).sendToTarget();
                }
                int v6 = this.s;
                arr_metadata[v6] = null;
                this.s = (v6 + 1) % 5;
                --this.t;
            }
        }
    }

    @Override  // r3.j
    public void setOperatingRate(float f) {
        super.setOperatingRate(f);
    }

    @Override  // r3.j
    public int supportsFormat(Format format0) {
        if(((c)this.m).supportsFormat(format0)) {
            return format0.drmInitData == null ? r3.Y.create(4) : r3.Y.create(2);
        }
        return r3.Y.create(0);
    }
}

