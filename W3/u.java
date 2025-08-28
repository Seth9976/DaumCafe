package w3;

public final class u {
    public final int a;
    public final byte[] b;

    public u(int v, byte[] arr_b) {
        super();
        this.a = v;
        this.b = arr_b;
    }

    public byte[] getKeyId() {
        return this.b;
    }

    public int getStatusCode() {
        return this.a;
    }
}

