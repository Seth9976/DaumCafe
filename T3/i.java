package t3;

import B.e;
import j4.Y;

public final class i {
    public static final i NOT_SET;
    public final int bytesPerFrame;
    public final int channelCount;
    public final int encoding;
    public final int sampleRate;

    static {
        i.NOT_SET = new i(-1, -1, -1);
    }

    public i(int v, int v1, int v2) {
        super();
        this.sampleRate = v;
        this.channelCount = v1;
        this.encoding = v2;
        this.bytesPerFrame = Y.isEncodingLinearPcm(v2) ? Y.getPcmFrameSize(v2, v1) : -1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AudioFormat[sampleRate=");
        stringBuilder0.append(this.sampleRate);
        stringBuilder0.append(", channelCount=");
        stringBuilder0.append(this.channelCount);
        stringBuilder0.append(", encoding=");
        return e.r(stringBuilder0, this.encoding, ']');
    }
}

