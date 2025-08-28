package L5;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import jeb.synthetic.TWR;

public final class n implements Closeable {
    public final RandomAccessFile b;
    public int c;
    public int d;
    public k e;
    public k f;
    public final byte[] g;
    public static final Logger h;

    static {
        n.h = Logger.getLogger(n.class.getName());
    }

    public n(File file0) {
        super();
        byte[] arr_b = new byte[16];
        this.g = arr_b;
        if(!file0.exists()) {
            File file1 = new File(file0.getPath() + ".tmp");
            RandomAccessFile randomAccessFile0 = new RandomAccessFile(file1, "rwd");
            try {
                randomAccessFile0.setLength(0x1000L);
                randomAccessFile0.seek(0L);
                byte[] arr_b1 = new byte[16];
                int v = 0;
                for(int v1 = 0; v1 < 4; ++v1) {
                    n.h(arr_b1, v, new int[]{0x1000, 0, 0, 0}[v1]);
                    v += 4;
                }
                randomAccessFile0.write(arr_b1);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(randomAccessFile0, throwable0);
                throw throwable0;
            }
            randomAccessFile0.close();
            if(!file1.renameTo(file0)) {
                throw new IOException("Rename failed!");
            }
        }
        RandomAccessFile randomAccessFile1 = new RandomAccessFile(file0, "rwd");
        this.b = randomAccessFile1;
        randomAccessFile1.seek(0L);
        randomAccessFile1.readFully(arr_b);
        int v2 = n.c(0, arr_b);
        this.c = v2;
        if(((long)v2) > randomAccessFile1.length()) {
            throw new IOException("File is truncated. Expected length: " + this.c + ", Actual length: " + randomAccessFile1.length());
        }
        this.d = n.c(4, arr_b);
        int v3 = n.c(8, arr_b);
        int v4 = n.c(12, arr_b);
        this.e = this.b(v3);
        this.f = this.b(v4);
    }

    public final void a(int v) {
        int v1 = this.c - this.usedBytes();
        if(v1 >= v + 4) {
            return;
        }
        int v2 = this.c;
        do {
            v1 += v2;
            v2 <<= 1;
        }
        while(v1 < v + 4);
        RandomAccessFile randomAccessFile0 = this.b;
        randomAccessFile0.setLength(((long)v2));
        randomAccessFile0.getChannel().force(true);
        int v3 = this.f(this.f.a + 4 + this.f.b);
        if(v3 < this.e.a) {
            FileChannel fileChannel0 = randomAccessFile0.getChannel();
            fileChannel0.position(((long)this.c));
            if(fileChannel0.transferTo(16L, ((long)(v3 - 4)), fileChannel0) != ((long)(v3 - 4))) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int v4 = this.f.a;
        int v5 = this.e.a;
        if(v4 < v5) {
            int v6 = this.c + v4 - 16;
            this.g(v2, this.d, v5, v6);
            this.f = new k(v6, this.f.b);
        }
        else {
            this.g(v2, this.d, v5, v4);
        }
        this.c = v2;
    }

    public void add(byte[] arr_b) {
        this.add(arr_b, 0, arr_b.length);
    }

    public void add(byte[] arr_b, int v, int v1) {
        __monitor_enter(this);
        try {
            if(arr_b == null) {
                throw new NullPointerException("buffer");
            }
            if((v | v1) < 0 || v1 > arr_b.length - v) {
                throw new IndexOutOfBoundsException();
            }
            this.a(v1);
            boolean z = this.isEmpty();
            int v2 = z ? 16 : this.f(this.f.a + 4 + this.f.b);
            k k0 = new k(v2, v1);
            n.h(this.g, 0, v1);
            this.e(v2, 0, 4, this.g);
            this.e(v2 + 4, v, v1, arr_b);
            this.g(this.c, this.d + 1, (z ? v2 : this.e.a), v2);
            this.f = k0;
            ++this.d;
            if(z) {
                this.e = k0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final k b(int v) {
        if(v == 0) {
            return k.c;
        }
        this.b.seek(((long)v));
        return new k(v, this.b.readInt());
    }

    public static int c(int v, byte[] arr_b) {
        return ((arr_b[v] & 0xFF) << 24) + ((arr_b[v + 1] & 0xFF) << 16) + ((arr_b[v + 2] & 0xFF) << 8) + (arr_b[v + 3] & 0xFF);
    }

    public void clear() {
        __monitor_enter(this);
        try {
            this.g(0x1000, 0, 0, 0);
            this.d = 0;
            this.e = k.c;
            this.f = k.c;
            if(this.c > 0x1000) {
                this.b.setLength(0x1000L);
                this.b.getChannel().force(true);
            }
            this.c = 0x1000;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override
    public void close() {
        __monitor_enter(this);
        try {
            this.b.close();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void d(int v, int v1, int v2, byte[] arr_b) {
        int v3 = this.f(v);
        int v4 = this.c;
        RandomAccessFile randomAccessFile0 = this.b;
        if(v3 + v2 <= v4) {
            randomAccessFile0.seek(((long)v3));
            randomAccessFile0.readFully(arr_b, v1, v2);
            return;
        }
        int v5 = v4 - v3;
        randomAccessFile0.seek(((long)v3));
        randomAccessFile0.readFully(arr_b, v1, v5);
        randomAccessFile0.seek(16L);
        randomAccessFile0.readFully(arr_b, v1 + v5, v2 - v5);
    }

    public final void e(int v, int v1, int v2, byte[] arr_b) {
        int v3 = this.f(v);
        int v4 = this.c;
        RandomAccessFile randomAccessFile0 = this.b;
        if(v3 + v2 <= v4) {
            randomAccessFile0.seek(((long)v3));
            randomAccessFile0.write(arr_b, v1, v2);
            return;
        }
        int v5 = v4 - v3;
        randomAccessFile0.seek(((long)v3));
        randomAccessFile0.write(arr_b, v1, v5);
        randomAccessFile0.seek(16L);
        randomAccessFile0.write(arr_b, v1 + v5, v2 - v5);
    }

    public final int f(int v) {
        return v < this.c ? v : v + 16 - this.c;
    }

    public void forEach(m m0) {
        __monitor_enter(this);
        try {
            int v = this.e.a;
            for(int v1 = 0; v1 < this.d; ++v1) {
                k k0 = this.b(v);
                m0.read(new l(this, k0), k0.b);
                v = this.f(k0.a + 4 + k0.b);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void g(int v, int v1, int v2, int v3) {
        int[] arr_v = {v, v1, v2, v3};
        byte[] arr_b = this.g;
        int v4 = 0;
        for(int v5 = 0; v5 < 4; ++v5) {
            n.h(arr_b, v4, arr_v[v5]);
            v4 += 4;
        }
        this.b.seek(0L);
        this.b.write(arr_b);
    }

    public static void h(byte[] arr_b, int v, int v1) {
        arr_b[v] = (byte)(v1 >> 24);
        arr_b[v + 1] = (byte)(v1 >> 16);
        arr_b[v + 2] = (byte)(v1 >> 8);
        arr_b[v + 3] = (byte)v1;
    }

    public boolean hasSpaceFor(int v, int v1) {
        return this.usedBytes() + 4 + v <= v1;
    }

    public boolean isEmpty() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d == 0;
    }

    public void peek(m m0) {
        __monitor_enter(this);
        try {
            if(this.d > 0) {
                m0.read(new l(this, this.e), this.e.b);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public byte[] peek() {
        byte[] arr_b;
        __monitor_enter(this);
        try {
            if(!this.isEmpty()) {
                k k0 = this.e;
                arr_b = new byte[k0.b];
                this.d(k0.a + 4, 0, k0.b, arr_b);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return arr_b;
    label_11:
        __monitor_exit(this);
        return null;
    }

    public void remove() {
        __monitor_enter(this);
        try {
            if(this.isEmpty()) {
                throw new NoSuchElementException();
            }
            if(this.d == 1) {
                this.clear();
            }
            else {
                int v = this.f(this.e.a + 4 + this.e.b);
                this.d(v, 0, 4, this.g);
                int v1 = n.c(0, this.g);
                this.g(this.c, this.d - 1, v, this.f.a);
                --this.d;
                this.e = new k(v, v1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public int size() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(n.class.getSimpleName());
        stringBuilder0.append("[fileLength=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", size=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", first=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", last=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", element lengths=[");
        try {
            this.forEach(new j(stringBuilder0));
        }
        catch(IOException iOException0) {
            n.h.log(Level.WARNING, "read error", iOException0);
        }
        stringBuilder0.append("]]");
        return stringBuilder0.toString();
    }

    public int usedBytes() {
        if(this.d == 0) {
            return 16;
        }
        int v = this.f.a;
        int v1 = this.e.a;
        return v < v1 ? v + 4 + this.f.b + this.c - v1 : v - v1 + 4 + this.f.b + 16;
    }
}

