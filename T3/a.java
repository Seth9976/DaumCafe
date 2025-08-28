package t3;

public final class a {
    public static final int STREAM_TYPE_TYPE0 = 0;
    public static final int STREAM_TYPE_TYPE1 = 1;
    public static final int STREAM_TYPE_TYPE2 = 2;
    public static final int STREAM_TYPE_UNDEFINED = -1;
    public final int channelCount;
    public final int frameSize;
    public final String mimeType;
    public final int sampleCount;
    public final int sampleRate;
    public final int streamType;

    public a(String s, int v, int v1, int v2, int v3, int v4) {
        super();
        this.mimeType = s;
        this.streamType = v;
        this.channelCount = v1;
        this.sampleRate = v2;
        this.frameSize = v3;
        this.sampleCount = v4;
    }
}

