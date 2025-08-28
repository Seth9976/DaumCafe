package v3;

public final class d {
    public int decoderInitCount;
    public int decoderReleaseCount;
    public int droppedBufferCount;
    public int droppedToKeyframeCount;
    public int inputBufferCount;
    public int maxConsecutiveDroppedBufferCount;
    public int renderedOutputBufferCount;
    public int skippedInputBufferCount;
    public int skippedOutputBufferCount;

    public d() {
        super();
    }

    public void ensureUpdated() {
        __monitor_enter(this);
        __monitor_exit(this);
    }

    public void merge(d d0) {
        this.decoderInitCount += d0.decoderInitCount;
        this.decoderReleaseCount += d0.decoderReleaseCount;
        this.inputBufferCount += d0.inputBufferCount;
        this.skippedInputBufferCount += d0.skippedInputBufferCount;
        this.renderedOutputBufferCount += d0.renderedOutputBufferCount;
        this.skippedOutputBufferCount += d0.skippedOutputBufferCount;
        this.droppedBufferCount += d0.droppedBufferCount;
        this.maxConsecutiveDroppedBufferCount = Math.max(this.maxConsecutiveDroppedBufferCount, d0.maxConsecutiveDroppedBufferCount);
        this.droppedToKeyframeCount += d0.droppedToKeyframeCount;
    }
}

