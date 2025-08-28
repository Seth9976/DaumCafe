package Q3;

import h4.a;
import h4.b;
import h4.l;
import j4.E;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import v3.e;
import x3.j;
import x3.n;

public final class d0 {
    public final b a;
    public final int b;
    public final E c;
    public c0 d;
    public c0 e;
    public c0 f;
    public long g;

    public d0(b b0) {
        super();
        this.a = b0;
        int v = ((l)b0).getIndividualAllocationLength();
        this.b = v;
        this.c = new E(0x20);
        c0 c00 = new c0(0L, v);
        this.d = c00;
        this.e = c00;
        this.f = c00;
    }

    public final void a(c0 c00) {
        if(!c00.wasInitialized) {
            return;
        }
        int v = ((int)(this.f.startPosition - c00.startPosition)) / this.b + this.f.wasInitialized;
        a[] arr_a = new a[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_a[v1] = c00.allocation;
            c00 = c00.clear();
        }
        ((l)this.a).release(arr_a);
    }

    public final int b(int v) {
        c0 c00 = this.f;
        if(!c00.wasInitialized) {
            c00.initialize(((l)this.a).allocate(), new c0(this.f.endPosition, this.b));
        }
        return Math.min(v, ((int)(this.f.endPosition - this.g)));
    }

    public final void c(long v, int v1, ByteBuffer byteBuffer0) {
        while(true) {
            c0 c00 = this.e;
            if(v < c00.endPosition) {
                break;
            }
            this.e = c00.next;
        }
        while(v1 > 0) {
            int v2 = Math.min(v1, ((int)(this.e.endPosition - v)));
            byteBuffer0.put(this.e.allocation.data, this.e.translateOffset(v), v2);
            v1 -= v2;
            v += (long)v2;
            c0 c01 = this.e;
            if(v == c01.endPosition) {
                this.e = c01.next;
            }
        }
    }

    public final void d(byte[] arr_b, int v, long v1) {
        while(true) {
            c0 c00 = this.e;
            if(v1 < c00.endPosition) {
                break;
            }
            this.e = c00.next;
        }
        int v2 = v;
        while(v2 > 0) {
            int v3 = Math.min(v2, ((int)(this.e.endPosition - v1)));
            System.arraycopy(this.e.allocation.data, this.e.translateOffset(v1), arr_b, v - v2, v3);
            v2 -= v3;
            v1 += (long)v3;
            c0 c01 = this.e;
            if(v1 == c01.endPosition) {
                this.e = c01.next;
            }
        }
    }

    public void discardDownstreamTo(long v) {
        c0 c00;
        if(v == -1L) {
            return;
        }
        while(true) {
            c00 = this.d;
            if(v < c00.endPosition) {
                break;
            }
            ((l)this.a).release(c00.allocation);
            this.d = this.d.clear();
        }
        if(this.e.startPosition < c00.startPosition) {
            this.e = c00;
        }
    }

    public void discardUpstreamSampleBytes(long v) {
        this.g = v;
        int v1 = this.b;
        if(Long.compare(v, 0L) == 0) {
        label_18:
            this.a(this.d);
            c0 c03 = new c0(this.g, v1);
            this.d = c03;
            this.e = c03;
            this.f = c03;
        }
        else {
            c0 c00 = this.d;
            if(v == c00.startPosition) {
                goto label_18;
            }
            else {
                while(this.g > c00.endPosition) {
                    c00 = c00.next;
                }
                c0 c01 = c00.next;
                this.a(c01);
                c0 c02 = new c0(c00.endPosition, v1);
                c00.next = c02;
                if(this.g == c00.endPosition) {
                    c00 = c02;
                }
                this.f = c00;
                if(this.e == c01) {
                    this.e = c02;
                }
            }
        }
    }

    public long getTotalBytesWritten() {
        return this.g;
    }

    public void readToBuffer(e e0, e0 e00) {
        E e1 = this.c;
        if(e0.isEncrypted()) {
            long v = e00.offset;
            int v1 = 1;
            e1.reset(1);
            this.d(e1.data, 1, v);
            int v3 = e1.data[0];
            boolean z = (v3 & 0x80) != 0;
            v3.b b0 = e0.cryptoInfo;
            byte[] arr_b = b0.iv;
            if(arr_b == null) {
                b0.iv = new byte[16];
            }
            else {
                Arrays.fill(arr_b, 0);
            }
            this.d(b0.iv, v3 & 0x7F, v + 1L);
            long v4 = v + 1L + ((long)(v3 & 0x7F));
            if(z) {
                e1.reset(2);
                this.d(e1.data, 2, v4);
                v4 += 2L;
                v1 = e1.readUnsignedShort();
            }
            int[] arr_v = b0.numBytesOfClearData != null && b0.numBytesOfClearData.length >= v1 ? b0.numBytesOfClearData : new int[v1];
            int[] arr_v1 = b0.numBytesOfEncryptedData != null && b0.numBytesOfEncryptedData.length >= v1 ? b0.numBytesOfEncryptedData : new int[v1];
            if(z) {
                e1.reset(v1 * 6);
                this.d(e1.data, v1 * 6, v4);
                v4 += (long)(v1 * 6);
                e1.setPosition(0);
                for(int v2 = 0; v2 < v1; ++v2) {
                    arr_v[v2] = e1.readUnsignedShort();
                    arr_v1[v2] = e1.readUnsignedIntToInt();
                }
            }
            else {
                arr_v[0] = 0;
                arr_v1[0] = e00.size - ((int)(v4 - e00.offset));
            }
            b0.set(v1, arr_v, arr_v1, e00.cryptoData.encryptionKey, b0.iv, e00.cryptoData.cryptoMode, e00.cryptoData.encryptedBlocks, e00.cryptoData.clearBlocks);
            int v5 = (int)(v4 - e00.offset);
            e00.offset += (long)v5;
            e00.size -= v5;
        }
        if(e0.hasSupplementalData()) {
            e1.reset(4);
            this.d(e1.data, 4, e00.offset);
            int v6 = e1.readUnsignedIntToInt();
            e00.offset += 4L;
            e00.size -= 4;
            e0.ensureSpaceForWrite(v6);
            this.c(e00.offset, v6, e0.data);
            e00.offset += (long)v6;
            int v7 = e00.size - v6;
            e00.size = v7;
            e0.resetSupplementalData(v7);
            this.c(e00.offset, e00.size, e0.supplementalData);
            return;
        }
        e0.ensureSpaceForWrite(e00.size);
        this.c(e00.offset, e00.size, e0.data);
    }

    public void reset() {
        this.a(this.d);
        c0 c00 = new c0(0L, this.b);
        this.d = c00;
        this.e = c00;
        this.f = c00;
        this.g = 0L;
        ((l)this.a).trim();
    }

    public void rewind() {
        this.e = this.d;
    }

    public int sampleData(n n0, int v, boolean z) {
        int v1 = this.b(v);
        int v2 = ((j)n0).read(this.f.allocation.data, this.f.translateOffset(this.g), v1);
        if(v2 == -1) {
            if(!z) {
                throw new EOFException();
            }
            return -1;
        }
        long v3 = this.g + ((long)v2);
        this.g = v3;
        c0 c00 = this.f;
        if(v3 == c00.endPosition) {
            this.f = c00.next;
        }
        return v2;
    }

    public void sampleData(E e0, int v) {
        while(v > 0) {
            int v1 = this.b(v);
            e0.readBytes(this.f.allocation.data, this.f.translateOffset(this.g), v1);
            v -= v1;
            long v2 = this.g + ((long)v1);
            this.g = v2;
            c0 c00 = this.f;
            if(v2 == c00.endPosition) {
                this.f = c00.next;
            }
        }
    }
}

