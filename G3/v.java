package G3;

import j4.D;
import j4.E;
import j4.Q;
import net.daum.android.cafe.widget.errorlayout.d;
import x3.o;

public final class v implements P {
    public final j a;
    public final D b;
    public int c;
    public int d;
    public Q e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public long l;

    public v(j j0) {
        super();
        this.a = j0;
        this.b = new D(new byte[10]);
        this.c = 0;
    }

    public final boolean a(E e0, byte[] arr_b, int v) {
        int v1 = Math.min(e0.bytesLeft(), v - this.d);
        if(v1 <= 0) {
            return true;
        }
        if(arr_b == null) {
            e0.skipBytes(v1);
        }
        else {
            e0.readBytes(arr_b, this.d, v1);
        }
        int v2 = this.d + v1;
        this.d = v2;
        return v2 == v;
    }

    @Override  // G3.P
    public final void consume(E e0, int v) {
        int v4;
        j j0 = this.a;
        if((v & 1) != 0) {
            switch(this.c) {
                case 0: 
                case 1: {
                    break;
                }
                case 2: {
                    j4.v.w("PesReader", "Unexpected start indicator reading extended header");
                    break;
                }
                case 3: {
                    if(this.j != -1) {
                        j4.v.w("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    j0.packetFinished();
                    break;
                }
                default: {
                    throw new IllegalStateException();
                }
            }
            this.c = 1;
            this.d = 0;
        }
        int v1 = v;
        while(e0.bytesLeft() > 0) {
            int v2 = this.c;
            if(v2 == 0) {
                e0.skipBytes(e0.bytesLeft());
            }
            else {
                D d0 = this.b;
                switch(v2) {
                    case 1: {
                        if(!this.a(e0, d0.data, 9)) {
                            break;
                        }
                        d0.setPosition(0);
                        int v3 = d0.readBits(24);
                        if(v3 == 1) {
                            d0.skipBits(8);
                            int v5 = d0.readBits(16);
                            d0.skipBits(5);
                            this.k = d0.readBit();
                            d0.skipBits(2);
                            this.f = d0.readBit();
                            this.g = d0.readBit();
                            d0.skipBits(6);
                            int v6 = d0.readBits(8);
                            this.i = v6;
                            this.j = v5 == 0 ? -1 : v5 - 3 - v6;
                            v4 = 2;
                        }
                        else {
                            d.g(v3, "Unexpected start code prefix: ", "PesReader");
                            this.j = -1;
                            v4 = 0;
                        }
                        this.c = v4;
                        this.d = 0;
                        break;
                    }
                    case 2: {
                        if(!this.a(e0, d0.data, Math.min(10, this.i)) || !this.a(e0, null, this.i)) {
                            break;
                        }
                        d0.setPosition(0);
                        this.l = 0x8000000000000001L;
                        int v7 = 4;
                        if(this.f) {
                            d0.skipBits(4);
                            long v8 = ((long)d0.readBits(3)) << 30;
                            d0.skipBits(1);
                            int v9 = d0.readBits(15);
                            d0.skipBits(1);
                            long v10 = ((long)(v9 << 15)) | v8 | ((long)d0.readBits(15));
                            d0.skipBits(1);
                            if(!this.h && this.g) {
                                d0.skipBits(4);
                                long v11 = ((long)d0.readBits(3)) << 30;
                                d0.skipBits(1);
                                int v12 = d0.readBits(15);
                                d0.skipBits(1);
                                long v13 = v11 | ((long)(v12 << 15)) | ((long)d0.readBits(15));
                                d0.skipBits(1);
                                this.e.adjustTsTimestamp(v13);
                                this.h = true;
                            }
                            this.l = this.e.adjustTsTimestamp(v10);
                        }
                        if(!this.k) {
                            v7 = 0;
                        }
                        v1 |= v7;
                        j0.packetStarted(this.l, v1);
                        this.c = 3;
                        this.d = 0;
                        break;
                    }
                    case 3: {
                        int v14 = e0.bytesLeft();
                        int v15 = this.j == -1 ? 0 : v14 - this.j;
                        if(v15 > 0) {
                            v14 -= v15;
                            e0.setLimit(e0.getPosition() + v14);
                        }
                        j0.consume(e0);
                        int v16 = this.j;
                        if(v16 == -1) {
                            break;
                        }
                        int v17 = v16 - v14;
                        this.j = v17;
                        if(v17 != 0) {
                            break;
                        }
                        j0.packetFinished();
                        this.c = 1;
                        this.d = 0;
                        break;
                    }
                    default: {
                        throw new IllegalStateException();
                    }
                }
            }
        }
    }

    @Override  // G3.P
    public void init(Q q0, o o0, O o1) {
        this.e = q0;
        this.a.createTracks(o0, o1);
    }

    @Override  // G3.P
    public final void seek() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.seek();
    }
}

