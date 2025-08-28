package j4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class b extends OutputStream {
    public final FileOutputStream b;
    public boolean c;

    public b(File file0) {
        super();
        this.c = false;
        this.b = new FileOutputStream(file0);
    }

    @Override
    public void close() {
        FileOutputStream fileOutputStream0 = this.b;
        if(this.c) {
            return;
        }
        this.c = true;
        this.flush();
        try {
            fileOutputStream0.getFD().sync();
        }
        catch(IOException iOException0) {
            v.w("AtomicFile", "Failed to sync file descriptor:", iOException0);
        }
        fileOutputStream0.close();
    }

    @Override
    public void flush() {
        this.b.flush();
    }

    @Override
    public void write(int v) {
        this.b.write(v);
    }

    @Override
    public void write(byte[] arr_b) {
        this.b.write(arr_b);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.b.write(arr_b, v, v1);
    }
}

