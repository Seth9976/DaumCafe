package D2;

import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import java.io.InputStream;

public final class d implements k {
    public final InputStream a;

    public d(InputStream inputStream0) {
        super();
        this.a = inputStream0;
    }

    @Override  // D2.k
    public ImageHeaderParser.ImageType getTypeAndRewind(c c0) {
        ImageHeaderParser.ImageType imageHeaderParser$ImageType0;
        InputStream inputStream0;
        try {
            inputStream0 = this.a;
            imageHeaderParser$ImageType0 = c0.getType(inputStream0);
        }
        catch(Throwable throwable0) {
            inputStream0.reset();
            throw throwable0;
        }
        inputStream0.reset();
        return imageHeaderParser$ImageType0;
    }
}

