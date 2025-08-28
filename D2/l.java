package D2;

import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.data.u;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import com.bumptech.glide.load.resource.bitmap.N;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public abstract class l {
    public static int a(List list0, j j0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = j0.getOrientationAndRewind(((c)list0.get(v1)));
            if(v2 != -1) {
                return v2;
            }
        }
        return -1;
    }

    public static ImageHeaderParser.ImageType b(List list0, k k0) {
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ImageHeaderParser.ImageType imageHeaderParser$ImageType0 = k0.getTypeAndRewind(((c)list0.get(v1)));
            if(imageHeaderParser$ImageType0 != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageHeaderParser$ImageType0;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static int getOrientation(List list0, u u0, b b0) {
        return l.a(list0, new i(u0, b0));
    }

    public static int getOrientation(List list0, InputStream inputStream0, b b0) {
        if(inputStream0 == null) {
            return -1;
        }
        if(!inputStream0.markSupported()) {
            inputStream0 = new N(inputStream0, b0);
        }
        inputStream0.mark(0x500000);
        return l.a(list0, new h(inputStream0, b0));
    }

    public static int getOrientation(List list0, ByteBuffer byteBuffer0, b b0) {
        return byteBuffer0 == null ? -1 : l.a(list0, new g(byteBuffer0, b0));
    }

    public static ImageHeaderParser.ImageType getType(List list0, u u0, b b0) {
        return l.b(list0, new f(u0, b0));
    }

    public static ImageHeaderParser.ImageType getType(List list0, InputStream inputStream0, b b0) {
        if(inputStream0 == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if(!inputStream0.markSupported()) {
            inputStream0 = new N(inputStream0, b0);
        }
        inputStream0.mark(0x500000);
        return l.b(list0, new d(inputStream0));
    }

    public static ImageHeaderParser.ImageType getType(List list0, ByteBuffer byteBuffer0) {
        return byteBuffer0 == null ? ImageHeaderParser.ImageType.UNKNOWN : l.b(list0, new e(byteBuffer0));
    }
}

