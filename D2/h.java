package D2;

import com.bumptech.glide.load.engine.bitmap_recycle.b;
import java.io.InputStream;

public final class h implements j {
    public final InputStream a;
    public final b b;

    public h(InputStream inputStream0, b b0) {
        super();
        this.a = inputStream0;
        this.b = b0;
    }

    @Override  // D2.j
    public int getOrientationAndRewind(c c0) {
        int v;
        InputStream inputStream0;
        try {
            inputStream0 = this.a;
            v = c0.getOrientation(inputStream0, this.b);
        }
        catch(Throwable throwable0) {
            inputStream0.reset();
            throw throwable0;
        }
        inputStream0.reset();
        return v;
    }
}

