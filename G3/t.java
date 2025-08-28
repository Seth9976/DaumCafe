package G3;

import com.google.android.exoplayer2.Format;
import j4.E;
import x3.F;
import x3.o;
import x3.y;

public final class t implements j {
    public final E a;
    public final y b;
    public final String c;
    public String d;
    public F e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public long j;
    public int k;
    public long l;

    public t() {
        this(null);
    }

    public t(String s) {
        super();
        this.f = 0;
        E e0 = new E(4);
        this.a = e0;
        e0.data[0] = -1;
        this.b = new y();
        this.c = s;
    }

    @Override  // G3.j
    public void consume(E e0) {
        int v9;
    label_0:
        while(e0.bytesLeft() > 0) {
            E e1 = this.a;
            switch(this.f) {
                case 0: {
                    byte[] arr_b = e0.data;
                    int v = e0.getPosition();
                    int v1 = e0.limit();
                    while(v < v1) {
                        int v2 = arr_b[v];
                        boolean z = this.i && (v2 & 0xE0) == 0xE0;
                        this.i = (v2 & 0xFF) == 0xFF;
                        if(z) {
                            e0.setPosition(v + 1);
                            this.i = false;
                            e1.data[1] = arr_b[v];
                            this.g = 2;
                            this.f = 1;
                            continue label_0;
                        }
                        ++v;
                    }
                    e0.setPosition(v1);
                    continue;
                }
                case 1: {
                    int v3 = Math.min(e0.bytesLeft(), 4 - this.g);
                    e0.readBytes(e1.data, this.g, v3);
                    int v4 = this.g + v3;
                    this.g = v4;
                    if(v4 < 4) {
                        continue;
                    }
                    e1.setPosition(0);
                    int v5 = e1.readInt();
                    y y0 = this.b;
                    if(y.populateHeader(v5, y0)) {
                        this.k = y0.frameSize;
                        if(!this.h) {
                            int v6 = y0.sampleRate;
                            this.j = ((long)y0.samplesPerFrame) * 1000000L / ((long)v6);
                            Format format0 = Format.createAudioSampleFormat(this.d, y0.mimeType, null, -1, 0x1000, y0.channels, v6, null, null, 0, this.c);
                            this.e.format(format0);
                            this.h = true;
                        }
                        e1.setPosition(0);
                        this.e.sampleData(e1, 4);
                        this.f = 2;
                    }
                    else {
                        this.g = 0;
                        this.f = 1;
                    }
                    continue;
                }
                case 2: {
                    int v7 = Math.min(e0.bytesLeft(), this.k - this.g);
                    this.e.sampleData(e0, v7);
                    int v8 = this.g + v7;
                    this.g = v8;
                    v9 = this.k;
                    if(v8 >= v9) {
                        break;
                    }
                    continue;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            this.e.sampleMetadata(this.l, 1, v9, 0, null);
            this.l += this.j;
            this.g = 0;
            this.f = 0;
        }
    }

    @Override  // G3.j
    public void createTracks(o o0, O o1) {
        o1.generateNewId();
        this.d = o1.getFormatId();
        this.e = o0.track(o1.getTrackId(), 1);
    }

    @Override  // G3.j
    public void packetFinished() {
    }

    @Override  // G3.j
    public void packetStarted(long v, int v1) {
        this.l = v;
    }

    @Override  // G3.j
    public void seek() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }
}

