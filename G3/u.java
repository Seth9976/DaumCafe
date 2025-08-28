package G3;

import j4.a;
import java.util.Arrays;

public final class u {
    public final int a;
    public boolean b;
    public boolean c;
    public byte[] nalData;
    public int nalLength;

    public u(int v, int v1) {
        super();
        this.a = v;
        byte[] arr_b = new byte[v1 + 3];
        this.nalData = arr_b;
        arr_b[2] = 1;
    }

    public void appendToNalUnit(byte[] arr_b, int v, int v1) {
        if(!this.b) {
            return;
        }
        int v2 = v1 - v;
        byte[] arr_b1 = this.nalData;
        int v3 = this.nalLength;
        if(arr_b1.length < v3 + v2) {
            this.nalData = Arrays.copyOf(arr_b1, (v3 + v2) * 2);
        }
        System.arraycopy(arr_b, v, this.nalData, this.nalLength, v2);
        this.nalLength += v2;
    }

    public boolean endNalUnit(int v) {
        if(!this.b) {
            return false;
        }
        this.nalLength -= v;
        this.b = false;
        this.c = true;
        return true;
    }

    public boolean isCompleted() {
        return this.c;
    }

    public void reset() {
        this.b = false;
        this.c = false;
    }

    public void startNalUnit(int v) {
        boolean z = true;
        a.checkState(!this.b);
        if(v != this.a) {
            z = false;
        }
        this.b = z;
        if(z) {
            this.nalLength = 3;
            this.c = false;
        }
    }
}

