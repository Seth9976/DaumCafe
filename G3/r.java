package G3;

import com.google.android.exoplayer2.Format;
import j4.E;
import j4.v;
import x3.F;
import x3.o;

public final class r implements j {
    public final E a;
    public F b;
    public boolean c;
    public long d;
    public int e;
    public int f;

    public r() {
        super();
        this.a = new E(10);
    }

    @Override  // G3.j
    public void consume(E e0) {
        if(!this.c) {
            return;
        }
        int v = e0.bytesLeft();
        int v1 = this.f;
        if(v1 < 10) {
            int v2 = Math.min(v, 10 - v1);
            E e1 = this.a;
            System.arraycopy(e0.data, e0.getPosition(), e1.data, this.f, v2);
            if(this.f + v2 == 10) {
                e1.setPosition(0);
                if(73 == e1.readUnsignedByte() && 68 == e1.readUnsignedByte() && 51 == e1.readUnsignedByte()) {
                    e1.skipBytes(3);
                    this.e = e1.readSynchSafeInt() + 10;
                    goto label_17;
                }
                v.w("Id3Reader", "Discarding invalid ID3 tag");
                this.c = false;
                return;
            }
        }
    label_17:
        int v3 = Math.min(v, this.e - this.f);
        this.b.sampleData(e0, v3);
        this.f += v3;
    }

    @Override  // G3.j
    public void createTracks(o o0, O o1) {
        o1.generateNewId();
        F f0 = o0.track(o1.getTrackId(), 4);
        this.b = f0;
        f0.format(Format.createSampleFormat(o1.getFormatId(), "application/id3", null, -1, null));
    }

    @Override  // G3.j
    public void packetFinished() {
        if(this.c) {
            int v = this.e;
            if(v != 0 && this.f == v) {
                this.b.sampleMetadata(this.d, 1, v, 0, null);
                this.c = false;
            }
        }
    }

    @Override  // G3.j
    public void packetStarted(long v, int v1) {
        if((v1 & 4) == 0) {
            return;
        }
        this.c = true;
        this.d = v;
        this.e = 0;
        this.f = 0;
    }

    @Override  // G3.j
    public void seek() {
        this.c = false;
    }
}

