package com.google.android.exoplayer2.source.hls;

import K3.b;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import j4.E;
import j4.Y;
import j4.a;
import j4.v;
import java.io.EOFException;
import java.util.Arrays;
import x3.F;
import x3.j;
import x3.n;

public final class s implements F {
    public final b a;
    public final F b;
    public final Format c;
    public Format d;
    public byte[] e;
    public int f;
    public static final Format g;
    public static final Format h;

    static {
        s.g = Format.createSampleFormat(null, "application/id3", 0x7FFFFFFFFFFFFFFFL);
        s.h = Format.createSampleFormat(null, "application/x-emsg", 0x7FFFFFFFFFFFFFFFL);
    }

    public s(F f0, int v) {
        super();
        this.a = new b();
        this.b = f0;
        switch(v) {
            case 1: {
                this.c = s.g;
                break;
            }
            case 3: {
                this.c = s.h;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown metadataType: " + v);
            }
        }
        this.e = new byte[0];
        this.f = 0;
    }

    @Override  // x3.F
    public void format(Format format0) {
        this.d = format0;
        this.b.format(this.c);
    }

    @Override  // x3.F
    public int sampleData(n n0, int v, boolean z) {
        int v1 = this.f + v;
        byte[] arr_b = this.e;
        if(arr_b.length < v1) {
            this.e = Arrays.copyOf(arr_b, v1 / 2 + v1);
        }
        int v2 = ((j)n0).read(this.e, this.f, v);
        if(v2 == -1) {
            if(!z) {
                throw new EOFException();
            }
            return -1;
        }
        this.f += v2;
        return v2;
    }

    @Override  // x3.F
    public void sampleData(E e0, int v) {
        int v1 = this.f + v;
        byte[] arr_b = this.e;
        if(arr_b.length < v1) {
            this.e = Arrays.copyOf(arr_b, v1 / 2 + v1);
        }
        e0.readBytes(this.e, this.f, v);
        this.f += v;
    }

    @Override  // x3.F
    public void sampleMetadata(long v, int v1, int v2, int v3, x3.E e0) {
        a.checkNotNull(this.d);
        int v4 = this.f - v3;
        E e1 = new E(Arrays.copyOfRange(this.e, v4 - v2, v4));
        System.arraycopy(this.e, v4, this.e, 0, v3);
        this.f = v3;
        Format format0 = this.c;
        if(!Y.areEqual(this.d.sampleMimeType, format0.sampleMimeType)) {
            if("application/x-emsg".equals(this.d.sampleMimeType)) {
                EventMessage eventMessage0 = this.a.decode(e1);
                Format format1 = eventMessage0.getWrappedMetadataFormat();
                if(format1 != null && Y.areEqual(format0.sampleMimeType, format1.sampleMimeType)) {
                    e1 = new E(((byte[])a.checkNotNull(eventMessage0.getWrappedMetadataBytes())));
                    goto label_18;
                }
                Format format2 = eventMessage0.getWrappedMetadataFormat();
                v.w("EmsgUnwrappingTrackOutput", "Ignoring EMSG. Expected it to contain wrapped " + format0.sampleMimeType + " but actual wrapped format: " + format2);
                return;
            }
            v.w("EmsgUnwrappingTrackOutput", "Ignoring sample for unsupported format: " + this.d.sampleMimeType);
            return;
        }
    label_18:
        int v5 = e1.bytesLeft();
        this.b.sampleData(e1, v5);
        this.b.sampleMetadata(v, v1, v5, v3, e0);
    }
}

