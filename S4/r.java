package s4;

import java.util.Arrays;

public final class r extends q {
    public final byte[] b;

    public r(byte[] arr_b) {
        super(Arrays.copyOfRange(arr_b, 0, 25));
        this.b = arr_b;
    }

    @Override  // s4.q
    public final byte[] c() {
        return this.b;
    }
}

