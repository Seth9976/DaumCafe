package kotlin.io;

import java.io.BufferedInputStream;
import java.util.NoSuchElementException;
import kotlin.collections.d0;

public final class a extends d0 {
    public int b;
    public boolean c;
    public boolean d;
    public final BufferedInputStream e;

    public a(BufferedInputStream bufferedInputStream0) {
        this.e = bufferedInputStream0;
        super();
        this.b = -1;
    }

    public final void a() {
        if(!this.c && !this.d) {
            int v = this.e.read();
            this.b = v;
            boolean z = true;
            this.c = true;
            if(v != -1) {
                z = false;
            }
            this.d = z;
        }
    }

    public final boolean getFinished() {
        return this.d;
    }

    public final int getNextByte() {
        return this.b;
    }

    public final boolean getNextPrepared() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        this.a();
        return !this.d;
    }

    @Override  // kotlin.collections.d0
    public byte nextByte() {
        this.a();
        if(this.d) {
            throw new NoSuchElementException("Input stream is over.");
        }
        this.c = false;
        return (byte)this.b;
    }

    public final void setFinished(boolean z) {
        this.d = z;
    }

    public final void setNextByte(int v) {
        this.b = v;
    }

    public final void setNextPrepared(boolean z) {
        this.c = z;
    }
}

