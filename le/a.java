package le;

import java.io.Closeable;
import java.util.zip.Deflater;
import kotlin.io.c;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.i;
import okio.l;
import okio.r;

public final class a implements Closeable {
    public final boolean b;
    public final l c;
    public final Deflater d;
    public final r e;

    public a(boolean z) {
        super();
        this.b = z;
        l l0 = new l();
        this.c = l0;
        Deflater deflater0 = new Deflater(-1, true);
        this.d = deflater0;
        this.e = new r(l0, deflater0);
    }

    @Override
    public void close() {
        this.e.close();
    }

    public final void deflate(l l0) {
        A.checkNotNullParameter(l0, "buffer");
        l l1 = this.c;
        if(l1.size() != 0L) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(this.b) {
            this.d.reset();
        }
        this.e.write(l0, l0.size());
        this.e.flush();
        ByteString byteString0 = b.access$getEMPTY_DEFLATE_BLOCK$p();
        if(l1.rangeEquals(l1.size() - ((long)byteString0.size()), byteString0)) {
            i i0 = l.readAndWriteUnsafe$default(l1, null, 1, null);
            try {
                i0.resizeBuffer(l1.size() - 4L);
            }
            catch(Throwable throwable0) {
                c.closeFinally(i0, throwable0);
                throw throwable0;
            }
            c.closeFinally(i0, null);
        }
        else {
            l1.writeByte(0);
        }
        l0.write(l1, l1.size());
    }
}

