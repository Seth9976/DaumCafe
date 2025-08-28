package D2;

import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.data.u;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.N;
import java.io.FileInputStream;

public final class f implements k {
    public final u a;
    public final b b;

    public f(u u0, b b0) {
        super();
        this.a = u0;
        this.b = b0;
    }

    @Override  // D2.k
    public ImageHeaderParser.ImageType getTypeAndRewind(c c0) {
        ImageHeaderParser.ImageType imageHeaderParser$ImageType0;
        N n0;
        u u0;
        try {
            u0 = this.a;
            n0 = null;
            n0 = new N(new FileInputStream(u0.rewindAndGet().getFileDescriptor()), this.b);
            imageHeaderParser$ImageType0 = c0.getType(n0);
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
        return imageHeaderParser$ImageType0;
    }
}

