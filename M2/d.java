package M2;

import D2.r;
import D2.s;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.IOException;
import java.util.List;

public final class d {
    public final List a;
    public final b b;

    public d(List list0, b b0) {
        super();
        this.a = list0;
        this.b = b0;
    }

    public static a a(ImageDecoder.Source imageDecoder$Source0, int v, int v1, r r0) {
        Drawable drawable0 = ImageDecoder.decodeDrawable(imageDecoder$Source0, new K2.b(v, v1, r0));
        if(!(drawable0 instanceof AnimatedImageDrawable)) {
            throw new IOException("Received unexpected drawable type for animated image, failing: " + drawable0);
        }
        return new a(((AnimatedImageDrawable)drawable0));
    }

    public static s byteBufferDecoder(List list0, b b0) {
        return new M2.b(new d(list0, b0));
    }

    public static s streamDecoder(List list0, b b0) {
        return new c(new d(list0, b0));
    }
}

