package G3;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import j4.D;
import j4.E;
import j4.e;
import java.util.Collections;
import x3.F;
import x3.o;

public final class s implements j {
    public final String a;
    public final E b;
    public final D c;
    public F d;
    public Format e;
    public String f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;

    public s(String s) {
        super();
        this.a = s;
        E e0 = new E(0x400);
        this.b = e0;
        this.c = new D(e0.data);
    }

    public final int a(D d0) {
        Pair pair0 = e.parseAacAudioSpecificConfig(d0, true);
        this.r = (int)(((Integer)pair0.first));
        this.t = (int)(((Integer)pair0.second));
        return 0;
    }

    @Override  // G3.j
    public void consume(E e0) {
        while(e0.bytesLeft() > 0) {
            int v = this.g;
            switch(v) {
                case 0: {
                    if(e0.readUnsignedByte() != 86) {
                        continue;
                    }
                    this.g = 1;
                    continue;
                }
                case 1: {
                    int v11 = e0.readUnsignedByte();
                    if((v11 & 0xE0) == 0xE0) {
                        this.j = v11;
                        this.g = 2;
                        continue;
                    }
                    if(v11 != 86) {
                        break;
                    }
                    continue;
                }
                default: {
                    E e1 = this.b;
                    D d0 = this.c;
                    switch(v) {
                        case 2: {
                            int v1 = (this.j & 0xFFFFFF1F) << 8 | e0.readUnsignedByte();
                            this.i = v1;
                            if(v1 > e1.data.length) {
                                e1.reset(v1);
                                d0.reset(e1.data);
                            }
                            this.h = 0;
                            this.g = 3;
                            continue;
                        }
                        case 3: {
                            int v2 = Math.min(e0.bytesLeft(), this.i - this.h);
                            e0.readBytes(d0.data, this.h, v2);
                            int v3 = this.h + v2;
                            this.h = v3;
                            if(v3 != this.i) {
                                continue;
                            }
                            d0.setPosition(0);
                            if(!d0.readBit()) {
                                this.l = true;
                                int v4 = d0.readBits(1);
                                int v5 = v4 == 1 ? d0.readBits(1) : 0;
                                this.m = v5;
                                if(v5 != 0) {
                                    throw new ParserException();
                                }
                                if(v4 == 1) {
                                    d0.readBits((d0.readBits(2) + 1) * 8);
                                }
                                if(!d0.readBit()) {
                                    throw new ParserException();
                                }
                                this.n = d0.readBits(6);
                                if(d0.readBits(4) != 0 || d0.readBits(3) != 0) {
                                    throw new ParserException();
                                }
                                if(v4 == 0) {
                                    int v6 = this.a(d0);
                                    d0.setPosition(d0.getPosition());
                                    byte[] arr_b = new byte[(v6 + 7) / 8];
                                    d0.readBits(arr_b, 0, v6);
                                    Format format0 = Format.createAudioSampleFormat(this.f, "audio/mp4a-latm", null, -1, -1, this.t, this.r, Collections.singletonList(arr_b), null, 0, this.a);
                                    if(!format0.equals(this.e)) {
                                        this.e = format0;
                                        this.s = 1024000000L / ((long)format0.sampleRate);
                                        this.d.format(format0);
                                    }
                                }
                                else {
                                    d0.skipBits(((int)(((long)d0.readBits((d0.readBits(2) + 1) * 8)))) - this.a(d0));
                                }
                                int v7 = d0.readBits(3);
                                this.o = v7;
                                switch(v7) {
                                    case 0: {
                                        d0.skipBits(8);
                                        break;
                                    }
                                    case 1: {
                                        d0.skipBits(9);
                                        break;
                                    }
                                    case 3: 
                                    case 4: 
                                    case 5: {
                                        d0.skipBits(6);
                                        break;
                                    }
                                    case 6: 
                                    case 7: {
                                        d0.skipBits(1);
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException();
                                    }
                                }
                                boolean z = d0.readBit();
                                this.p = z;
                                this.q = 0L;
                                if(z) {
                                    if(v4 == 1) {
                                        this.q = (long)d0.readBits((d0.readBits(2) + 1) * 8);
                                    }
                                    else {
                                        while(true) {
                                            boolean z1 = d0.readBit();
                                            this.q = (this.q << 8) + ((long)d0.readBits(8));
                                            if(!z1) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                if(d0.readBit()) {
                                    d0.skipBits(8);
                                }
                                goto label_72;
                            }
                            else if(this.l) {
                            label_72:
                                if(this.m != 0 || this.n != 0 || this.o != 0) {
                                    throw new ParserException();
                                }
                                int v8 = 0;
                                do {
                                    int v9 = d0.readBits(8);
                                    v8 += v9;
                                }
                                while(v9 == 0xFF);
                                int v10 = d0.getPosition();
                                if((v10 & 7) == 0) {
                                    e1.setPosition(v10 >> 3);
                                }
                                else {
                                    d0.readBits(e1.data, 0, v8 * 8);
                                    e1.setPosition(0);
                                }
                                this.d.sampleData(e1, v8);
                                this.d.sampleMetadata(this.k, 1, v8, 0, null);
                                this.k += this.s;
                                if(this.p) {
                                    d0.skipBits(((int)this.q));
                                }
                            }
                            this.g = 0;
                            continue;
                        }
                        default: {
                            throw new IllegalStateException();
                        }
                    }
                }
            }
            this.g = 0;
        }
    }

    @Override  // G3.j
    public void createTracks(o o0, O o1) {
        o1.generateNewId();
        this.d = o0.track(o1.getTrackId(), 1);
        this.f = o1.getFormatId();
    }

    @Override  // G3.j
    public void packetFinished() {
    }

    @Override  // G3.j
    public void packetStarted(long v, int v1) {
        this.k = v;
    }

    @Override  // G3.j
    public void seek() {
        this.g = 0;
        this.l = false;
    }
}

