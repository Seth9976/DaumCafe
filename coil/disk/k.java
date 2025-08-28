package coil.disk;

import U7.l;
import java.io.IOException;
import okio.e0;
import okio.y;

public final class k extends y {
    public final l b;
    public boolean c;

    public k(e0 e00, l l0) {
        super(e00);
        this.b = l0;
    }

    @Override  // okio.y
    public void close() {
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
        try {
            super.flush();
        }
        catch(IOException iOException0) {
            this.c = true;
            this.b.invoke(iOException0);
        }
    }

    @Override  // okio.y
    public void write(okio.l l0, long v) {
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

