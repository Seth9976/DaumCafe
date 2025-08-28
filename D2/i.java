package D2;

import com.bumptech.glide.load.data.u;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.N;
import java.io.FileInputStream;

public final class i implements j {
    public final u a;
    public final b b;

    public i(u u0, b b0) {
        super();
        this.a = u0;
        this.b = b0;
    }

    @Override  // D2.j
    public int getOrientationAndRewind(c c0) {
        int v;
        N n0;
        u u0;
        try {
            u0 = this.a;
            n0 = null;
            n0 = new N(new FileInputStream(u0.rewindAndGet().getFileDescriptor()), this.b);
            v = c0.getOrientation(n0, this.b);
        }
        catch(Throwable throwable0) {
            if(n0 != null) {
                n0.release();
            }
            u0.rewindAndGet();
            throw throwable0;
        }
        n0.release();
        u0.rewindAndGet();
        return v;
    }
}

