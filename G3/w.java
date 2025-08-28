package G3;

import j4.E;
import j4.Q;
import j4.Y;
import x3.e;
import x3.f;
import x3.j;
import x3.n;

public final class w implements f {
    public final Q a;
    public final E b;

    public w(Q q0) {
        super();
        this.a = q0;
        this.b = new E();
    }

    @Override  // x3.f
    public void onSeekFinished() {
        this.b.reset(Y.EMPTY_BYTE_ARRAY);
    }

    @Override  // x3.f
    public e searchForTimestamp(n n0, long v) {
        long v1 = ((j)n0).getPosition();
        int v2 = (int)Math.min(20000L, ((j)n0).getLength() - v1);
        E e0 = this.b;
        e0.reset(v2);
        ((j)n0).peekFully(e0.data, 0, v2);
        int v3 = -1;
        int v4 = -1;
        long v5 = 0x8000000000000001L;
        while(e0.bytesLeft() >= 4) {
            if(x.b(e0.getPosition(), e0.data) == 442) {
                e0.skipBytes(4);
                long v6 = y.readScrValueFromPack(e0);
                if(v6 != 0x8000000000000001L) {
                    long v7 = this.a.adjustTsTimestamp(v6);
                    if(v7 > v) {
                        return v5 == 0x8000000000000001L ? e.overestimatedResult(v7, v1) : e.targetFoundResult(v1 + ((long)v4));
                    }
                    if(v7 + 100000L > v) {
                        return e.targetFoundResult(v1 + ((long)e0.getPosition()));
                    }
                    v4 = e0.getPosition();
                    v5 = v7;
                }
                int v8 = e0.limit();
                if(e0.bytesLeft() < 10) {
                    e0.setPosition(v8);
                }
                else {
                    e0.skipBytes(9);
                    int v9 = e0.readUnsignedByte() & 7;
                    if(e0.bytesLeft() < v9) {
                        e0.setPosition(v8);
                    }
                    else {
                        e0.skipBytes(v9);
                        if(e0.bytesLeft() < 4) {
                            e0.setPosition(v8);
                        }
                        else {
                            if(x.b(e0.getPosition(), e0.data) == 443) {
                                e0.skipBytes(4);
                                int v10 = e0.readUnsignedShort();
                                if(e0.bytesLeft() < v10) {
                                    e0.setPosition(v8);
                                    goto label_51;
                                }
                                else {
                                    e0.skipBytes(v10);
                                }
                            }
                            while(e0.bytesLeft() >= 4) {
                                int v11 = x.b(e0.getPosition(), e0.data);
                                if(v11 == 442 || v11 == 441 || v11 >>> 8 != 1) {
                                    break;
                                }
                                e0.skipBytes(4);
                                if(e0.bytesLeft() < 2) {
                                    e0.setPosition(v8);
                                    break;
                                }
                                e0.setPosition(Math.min(e0.limit(), e0.getPosition() + e0.readUnsignedShort()));
                            }
                        }
                    }
                }
            label_51:
                v3 = e0.getPosition();
            }
            else {
                e0.skipBytes(1);
            }
        }
        return v5 == 0x8000000000000001L ? e.NO_TIMESTAMP_IN_RANGE_RESULT : e.underestimatedResult(v5, v1 + ((long)v3));
    }
}

