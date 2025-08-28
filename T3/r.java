package t3;

import android.media.AudioTrack;
import j4.Y;

public final class r {
    public final q a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;

    public r(AudioTrack audioTrack0) {
        super();
        if(Y.SDK_INT >= 19) {
            this.a = new q(audioTrack0);
            this.reset();
            return;
        }
        this.a = null;
        this.a(3);
    }

    public final void a(int v) {
        this.b = v;
        switch(v) {
            case 0: {
                this.e = 0L;
                this.f = -1L;
                this.c = System.nanoTime() / 1000L;
                this.d = 10000L;
                return;
            }
            case 1: {
                this.d = 10000L;
                return;
            }
            case 2: 
            case 3: {
                this.d = 10000000L;
                return;
            }
            case 4: {
                this.d = 500000L;
                return;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }

    public void acceptTimestamp() {
        if(this.b == 4) {
            this.reset();
        }
    }

    public long getTimestampPositionFrames() {
        return this.a == null ? -1L : this.a.getTimestampPositionFrames();
    }

    public long getTimestampSystemTimeUs() {
        return this.a == null ? 0x8000000000000001L : this.a.getTimestampSystemTimeUs();
    }

    public boolean hasAdvancingTimestamp() {
        return this.b == 2;
    }

    public boolean hasTimestamp() {
        return this.b == 1 || this.b == 2;
    }

    public boolean maybePollTimestamp(long v) {
        q q0 = this.a;
        if(q0 != null && v - this.e >= this.d) {
            this.e = v;
            boolean z = q0.maybeUpdateTimestamp();
            int v1 = this.b;
            if(v1 != 0) {
                switch(v1) {
                    case 1: {
                        if(z) {
                            if(q0.getTimestampPositionFrames() <= this.f) {
                                return z;
                            }
                            this.a(2);
                            return true;
                        }
                        this.reset();
                        return false;
                    }
                    case 2: {
                        if(z) {
                            return z;
                        }
                        this.reset();
                        return false;
                    }
                    case 3: {
                        if(!z) {
                            return z;
                        }
                        this.reset();
                        return true;
                    }
                    default: {
                        if(v1 != 4) {
                            throw new IllegalStateException();
                        }
                        return z;
                    }
                }
            }
            if(!z) {
                if(v - this.c > 500000L) {
                    this.a(3);
                }
                return z;
            }
            else if(q0.getTimestampSystemTimeUs() >= this.c) {
                this.f = q0.getTimestampPositionFrames();
                this.a(1);
                return true;
            }
        }
        return false;
    }

    public void rejectTimestamp() {
        this.a(4);
    }

    public void reset() {
        if(this.a != null) {
            this.a(0);
        }
    }
}

