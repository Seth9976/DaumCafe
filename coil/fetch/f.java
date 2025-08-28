package coil.fetch;

import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.request.p;
import java.nio.ByteBuffer;
import kotlin.coroutines.d;
import okio.l;

public final class f implements n {
    public final ByteBuffer a;
    public final p b;

    public f(ByteBuffer byteBuffer0, p p0) {
        super();
        this.a = byteBuffer0;
        this.b = p0;
    }

    @Override  // coil.fetch.n
    public Object fetch(d d0) {
        l l0;
        ByteBuffer byteBuffer0;
        try {
            byteBuffer0 = this.a;
            l0 = new l();
            l0.write(byteBuffer0);
        }
        catch(Throwable throwable0) {
            byteBuffer0.position(0);
            throw throwable0;
        }
        byteBuffer0.position(0);
        return new v(ImageSources.create(l0, this.b.getContext()), null, DataSource.MEMORY);
    }
}

