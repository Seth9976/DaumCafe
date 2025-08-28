package D2;

import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.nio.ByteBuffer;

public final class g implements j {
    public final ByteBuffer a;
    public final b b;

    public g(ByteBuffer byteBuffer0, b b0) {
        super();
        this.a = byteBuffer0;
        this.b = b0;
    }

    @Override  // D2.j
    public int getOrientationAndRewind(c c0) {
        int v;
        ByteBuffer byteBuffer0;
        try {
            byteBuffer0 = this.a;
            v = c0.getOrientation(byteBuffer0, this.b);
        }
        catch(Throwable throwable0) {
            W2.c.rewind(byteBuffer0);
            throw throwable0;
        }
        W2.c.rewind(byteBuffer0);
        return v;
    }
}

