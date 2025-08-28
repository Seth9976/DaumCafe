package M2;

import D2.l;
import D2.r;
import D2.s;
import android.graphics.ImageDecoder;
import android.os.Build.VERSION;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.engine.X;
import java.io.InputStream;

public final class c implements s {
    public final d a;

    public c(d d0) {
        super();
        this.a = d0;
    }

    public X decode(InputStream inputStream0, int v, int v1, r r0) {
        return d.a(ImageDecoder.createSource(W2.c.fromStream(inputStream0)), v, v1, r0);
    }

    @Override  // D2.s
    public X decode(Object object0, int v, int v1, r r0) {
        return this.decode(((InputStream)object0), v, v1, r0);
    }

    public boolean handles(InputStream inputStream0, r r0) {
        ImageHeaderParser.ImageType imageHeaderParser$ImageType0 = l.getType(this.a.a, inputStream0, this.a.b);
        return imageHeaderParser$ImageType0 == ImageHeaderParser.ImageType.ANIMATED_WEBP || Build.VERSION.SDK_INT >= 0x1F && imageHeaderParser$ImageType0 == ImageHeaderParser.ImageType.ANIMATED_AVIF;
    }

    @Override  // D2.s
    public boolean handles(Object object0, r r0) {
        return this.handles(((InputStream)object0), r0);
    }
}

