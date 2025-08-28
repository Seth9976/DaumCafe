package okhttp3.internal.cache;

import U7.l;
import java.io.IOException;
import kotlin.jvm.internal.A;
import okio.e0;
import okio.y;

public final class o extends y {
    public final l b;
    public boolean c;

    public o(e0 e00, l l0) {
        A.checkNotNullParameter(e00, "delegate");
        A.checkNotNullParameter(l0, "onException");
        super(e00);
        this.b = l0;
    }

    @Override  // okio.y
    public void close() {
        if(this.c) {
            return;
        }
        try {
            super.close();
        }
        catch(IOException iOException0) {
            this.c = true;
            this.b.invoke(iOException0);
        }
    }

    @Override  // okio.y
    public void flush() {
        if(this.c) {
            return;
        }
        try {
            super.flush();
        }
        catch(IOException iOException0) {
            this.c = true;
            this.b.invoke(iOException0);
        }
    }

    public final l getOnException() {
        return this.b;
    }

    @Override  // okio.y
    public void write(okio.l l0, long v) {
        A.checkNotNullParameter(l0, "source");
        if(this.c) {
            l0.skip(v);
            return;
        }
        try {
            super.write(l0, v);
        }
        catch(IOException iOException0) {
            this.c = true;
            this.b.invoke(iOException0);
        }
    }
}

