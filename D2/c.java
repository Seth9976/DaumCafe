package D2;

import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.InputStream;
import java.nio.ByteBuffer;

public interface c {
    public static final int UNKNOWN_ORIENTATION = -1;

    int getOrientation(InputStream arg1, b arg2);

    int getOrientation(ByteBuffer arg1, b arg2);

    ImageHeaderParser.ImageType getType(InputStream arg1);

    ImageHeaderParser.ImageType getType(ByteBuffer arg1);
}

