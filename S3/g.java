package S3;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import j4.a;
import x3.C;
import x3.F;
import x3.m;
import x3.o;

public final class g implements o {
    public final int b;
    public final Format c;
    public final SparseArray d;
    public boolean e;
    public final m extractor;
    public f f;
    public long g;
    public C h;
    public Format[] i;

    public g(m m0, int v, Format format0) {
        super();
        this.extractor = m0;
        this.b = v;
        this.c = format0;
        this.d = new SparseArray();
    }

    @Override  // x3.o
    public void endTracks() {
        SparseArray sparseArray0 = this.d;
        Format[] arr_format = new Format[sparseArray0.size()];
        for(int v = 0; v < sparseArray0.size(); ++v) {
            arr_format[v] = ((e)sparseArray0.valueAt(v)).sampleFormat;
        }
        this.i = arr_format;
    }

    public Format[] getSampleFormats() {
        return this.i;
    }

    public C getSeekMap() {
        return this.h;
    }

    public void init(f f0, long v, long v1) {
        this.f = f0;
        this.g = v1;
        if(!this.e) {
            this.extractor.init(this);
            if(v != 0x8000000000000001L) {
                this.extractor.seek(0L, v);
            }
            this.e = true;
            return;
        }
        m m0 = this.extractor;
        if(v == 0x8000000000000001L) {
            v = 0L;
        }
        m0.seek(0L, v);
        for(int v2 = 0; true; ++v2) {
            SparseArray sparseArray0 = this.d;
            if(v2 >= sparseArray0.size()) {
                break;
            }
            ((e)sparseArray0.valueAt(v2)).bind(f0, v1);
        }
    }

    @Override  // x3.o
    public void seekMap(C c0) {
        this.h = c0;
    }

    @Override  // x3.o
    public F track(int v, int v1) {
        SparseArray sparseArray0 = this.d;
        F f0 = (e)sparseArray0.get(v);
        if(f0 == null) {
            a.checkState(this.i == null);
            f0 = new e(v, v1, (v1 == this.b ? this.c : null));
            ((e)f0).bind(this.f, this.g);
            sparseArray0.put(v, f0);
        }
        return f0;
    }
}

