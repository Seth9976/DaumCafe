package S3;

import com.google.android.exoplayer2.Format;
import h4.i;
import h4.k;
import j4.Y;
import java.util.Arrays;

public abstract class n extends d {
    public byte[] b;
    public volatile boolean c;

    public n(i i0, k k0, int v, Format format0, int v1, Object object0, byte[] arr_b) {
        super(i0, k0, v, format0, v1, object0, 0x8000000000000001L, 0x8000000000000001L);
        this.b = arr_b;
    }

    public abstract void a(int arg1, byte[] arg2);

    @Override  // S3.d
    public final void cancelLoad() {
        this.c = true;
    }

    public byte[] getDataHolder() {
        return this.b;
    }

    @Override  // S3.d
    public final void load() {
        try {
            this.a.open(this.dataSpec);
            int v = 0;
            int v1 = 0;
            while(v != -1 && !this.c) {
                byte[] arr_b = this.b;
                if(arr_b == null) {
                    this.b = new byte[0x4000];
                }
                else if(arr_b.length < v1 + 0x4000) {
                    this.b = Arrays.copyOf(arr_b, arr_b.length + 0x4000);
                }
                v = this.a.read(this.b, v1, 0x4000);
                if(v != -1) {
                    v1 += v;
                }
            }
            if(!this.c) {
                this.a(v1, this.b);
            }
        }
        catch(Throwable throwable0) {
            Y.closeQuietly(this.a);
            throw throwable0;
        }
        Y.closeQuietly(this.a);
    }
}

