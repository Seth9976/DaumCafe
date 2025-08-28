package D2;

import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import java.nio.ByteBuffer;

public final class e implements k {
    public final ByteBuffer a;

    public e(ByteBuffer byteBuffer0) {
        super();
        this.a = byteBuffer0;
    }

    @Override  // D2.k
    public ImageHeaderParser.ImageType getTypeAndRewind(c c0) {
        ImageHeaderParser.ImageType imageHeaderParser$ImageType0;
        ByteBuffer byteBuffer0;
        try {
            byteBuffer0 = this.a;
            imageHeaderParser$ImageType0 = c0.getType(byteBuffer0);
        }
        catch(Throwable throwable0) {
            W2.c.rewind(byteBuffer0);
            throw throwable0;
        }
        W2.c.rewind(byteBuffer0);
        return imageHeaderParser$ImageType0;
    }
}

