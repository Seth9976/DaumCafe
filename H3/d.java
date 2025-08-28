package H3;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import j4.a;
import t3.O;
import x3.F;
import x3.j;
import x3.m;
import x3.n;
import x3.o;
import x3.q;
import x3.z;

public final class d implements m {
    public static final q FACTORY;
    public o a;
    public F b;
    public b c;
    public int d;
    public long e;

    static {
        d.FACTORY = new A3.b(20);
    }

    public d() {
        super();
        this.d = -1;
        this.e = -1L;
    }

    @Override  // x3.m
    public void init(o o0) {
        this.a = o0;
        this.b = o0.track(0, 1);
        o0.endTracks();
    }

    @Override  // x3.m
    public int read(n n0, z z0) {
        a.checkStateNotNull(this.b);
        if(this.c == null) {
            e e0 = g.peek(n0);
            if(e0 == null) {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
            int v = e0.formatType;
            if(v == 17) {
                this.c = new H3.a(this.a, this.b, e0);
            }
            else {
                switch(v) {
                    case 6: {
                        this.c = new c(this.a, this.b, e0, "audio/g711-alaw", -1);
                        break;
                    }
                    case 7: {
                        this.c = new c(this.a, this.b, e0, "audio/g711-mlaw", -1);
                        break;
                    }
                    default: {
                        int v1 = O.getPcmEncodingForType(v, e0.bitsPerSample);
                        if(v1 == 0) {
                            throw new ParserException("Unsupported WAV format type: " + e0.formatType);
                        }
                        this.c = new c(this.a, this.b, e0, "audio/raw", v1);
                        break;
                    }
                }
            }
        }
        if(this.d == -1) {
            Pair pair0 = g.skipToData(n0);
            this.d = ((Long)pair0.first).intValue();
            long v2 = (long)(((Long)pair0.second));
            this.e = v2;
            this.c.init(this.d, v2);
        }
        else if(((j)n0).getPosition() == 0L) {
            ((j)n0).skipFully(this.d);
        }
        a.checkState(Long.compare(this.e, -1L) != 0);
        return this.c.sampleData(((j)n0), this.e - ((j)n0).getPosition()) ? -1 : 0;
    }

    @Override  // x3.m
    public void release() {
    }

    @Override  // x3.m
    public void seek(long v, long v1) {
        b b0 = this.c;
        if(b0 != null) {
            b0.reset(v1);
        }
    }

    @Override  // x3.m
    public boolean sniff(n n0) {
        return g.peek(n0) != null;
    }
}

