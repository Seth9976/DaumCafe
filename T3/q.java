package t3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

public final class q {
    public final AudioTrack a;
    public final AudioTimestamp b;
    public long c;
    public long d;
    public long e;

    public q(AudioTrack audioTrack0) {
        super();
        this.a = audioTrack0;
        this.b = new AudioTimestamp();
    }

    public long getTimestampPositionFrames() {
        return this.e;
    }

    public long getTimestampSystemTimeUs() {
        return this.b.nanoTime / 1000L;
    }

    public boolean maybeUpdateTimestamp() {
        AudioTimestamp audioTimestamp0 = this.b;
        boolean z = this.a.getTimestamp(audioTimestamp0);
        if(z) {
            long v = audioTimestamp0.framePosition;
            if(this.d > v) {
                ++this.c;
            }
            this.d = v;
            this.e = v + (this.c << 0x20);
        }
        return z;
    }
}

