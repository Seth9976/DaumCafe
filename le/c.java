package le;

import java.io.Closeable;
import java.util.zip.Inflater;
import kotlin.jvm.internal.A;
import okio.G;
import okio.l;

public final class c implements Closeable {
    public final boolean b;
    public final l c;
    public final Inflater d;
    public final G e;

    public c(boolean z) {
        super();
        this.b = z;
        l l0 = new l();
        this.c = l0;
        Inflater inflater0 = new Inflater(true);
        this.d = inflater0;
        this.e = new G(l0, inflater0);
    }

    @Override
    public void close() {
        this.e.close();
    }

    public final void inflate(l l0) {
        A.checkNotNullParameter(l0, "buffer");
        l l1 = this.c;
        if(l1.size() != 0L) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Inflater inflater0 = this.d;
        if(this.b) {
            inflater0.reset();
        }
        l1.writeAll(l0);
        l1.writeInt(0xFFFF);
        long v = inflater0.getBytesRead();
        long v1 = l1.size();
        do {
            this.e.readOrInflate(l0, 0x7FFFFFFFFFFFFFFFL);
        }
        while(inflater0.getBytesRead() < v1 + v);
    }
}

