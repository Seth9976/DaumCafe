package X3;

public final class f {
    public int a;
    public final byte[] packetData;
    public final int packetSize;
    public final int sequenceNumber;

    public f(int v, int v1) {
        super();
        this.sequenceNumber = v;
        this.packetSize = v1;
        this.packetData = new byte[v1 * 2 - 1];
        this.a = 0;
    }
}

