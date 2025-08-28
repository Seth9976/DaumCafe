package D3;

import com.google.android.exoplayer2.Format;

public final class f {
    public static final int STSD_HEADER_SIZE = 8;
    public Format format;
    public int nalUnitLengthFieldLength;
    public int requiredSampleTransformation;
    public final y[] trackEncryptionBoxes;

    public f(int v) {
        super();
        this.trackEncryptionBoxes = new y[v];
        this.requiredSampleTransformation = 0;
    }
}

