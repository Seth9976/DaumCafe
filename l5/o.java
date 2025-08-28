package L5;

import java.io.InputStream;
import jeb.synthetic.TWR;

public final class o implements m {
    public final byte[] a;
    public final int[] b;

    public o(byte[] arr_b, int[] arr_v) {
        super();
        this.a = arr_b;
        this.b = arr_v;
    }

    @Override  // L5.m
    public void read(InputStream inputStream0, int v) {
        try {
            inputStream0.read(this.a, this.b[0], v);
            this.b[0] += v;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
    }
}

