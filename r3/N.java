package r3;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.t;
import h4.b;
import h4.l;
import j4.Y;
import j4.a;

public class n implements G {
    public static final int DEFAULT_AUDIO_BUFFER_SIZE = 0x360000;
    public static final int DEFAULT_BACK_BUFFER_DURATION_MS = 0;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
    public static final int DEFAULT_CAMERA_MOTION_BUFFER_SIZE = 0x20000;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_METADATA_BUFFER_SIZE = 0x20000;
    public static final int DEFAULT_MIN_BUFFER_MS = 15000;
    public static final int DEFAULT_MUXED_BUFFER_SIZE = 0x22C0000;
    public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS = true;
    public static final boolean DEFAULT_RETAIN_BACK_BUFFER_FROM_KEYFRAME = false;
    public static final int DEFAULT_TARGET_BUFFER_BYTES = -1;
    public static final int DEFAULT_TEXT_BUFFER_SIZE = 0x20000;
    public static final int DEFAULT_VIDEO_BUFFER_SIZE = 0x1F40000;
    private final l allocator;
    private final long backBufferDurationUs;
    private final long bufferForPlaybackAfterRebufferUs;
    private final long bufferForPlaybackUs;
    private boolean hasVideo;
    private boolean isBuffering;
    private final long maxBufferUs;
    private final long minBufferAudioUs;
    private final long minBufferVideoUs;
    private final boolean prioritizeTimeOverSizeThresholds;
    private final boolean retainBackBufferFromKeyframe;
    private final int targetBufferBytesOverwrite;
    private int targetBufferSize;

    public n() {
        this(new l(true, 0x10000));
    }

    @Deprecated
    public n(l l0) {
        this(l0, 15000, 50000, 50000, 2500, 5000, -1, true);
    }

    public n(l l0, int v, int v1, int v2, int v3, int v4, int v5, boolean z) {
        super();
        n.a(v3, 0, "bufferForPlaybackMs", "0");
        n.a(v4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        n.a(v, v3, "minBufferAudioMs", "bufferForPlaybackMs");
        n.a(v1, v3, "minBufferVideoMs", "bufferForPlaybackMs");
        n.a(v, v4, "minBufferAudioMs", "bufferForPlaybackAfterRebufferMs");
        n.a(v1, v4, "minBufferVideoMs", "bufferForPlaybackAfterRebufferMs");
        n.a(v2, v, "maxBufferMs", "minBufferAudioMs");
        n.a(v2, v1, "maxBufferMs", "minBufferVideoMs");
        n.a(0, 0, "backBufferDurationMs", "0");
        this.allocator = l0;
        this.minBufferAudioUs = k.msToUs(v);
        this.minBufferVideoUs = k.msToUs(v1);
        this.maxBufferUs = k.msToUs(v2);
        this.bufferForPlaybackUs = k.msToUs(v3);
        this.bufferForPlaybackAfterRebufferUs = k.msToUs(v4);
        this.targetBufferBytesOverwrite = v5;
        this.prioritizeTimeOverSizeThresholds = z;
        this.backBufferDurationUs = k.msToUs(0L);
        this.retainBackBufferFromKeyframe = false;
    }

    @Deprecated
    public n(l l0, int v, int v1, int v2, int v3, int v4, boolean z) {
        this(l0, v, v, v1, v2, v3, v4, z);
    }

    public static void a(int v, int v1, String s, String s1) {
        a.checkArgument(v >= v1, s + " cannot be less than " + s1);
    }

    public static void access$000(int v, int v1, String s, String s1) {
        n.a(v, v1, s, s1);
    }

    public int calculateTargetBufferSize(X[] arr_x, t t0) {
        int v1 = 0;
        for(int v = 0; v < arr_x.length; ++v) {
            if(t0.get(v) != null) {
                int v2 = 0x20000;
                switch(((j)arr_x[v]).getTrackType()) {
                    case 0: {
                        v2 = 0x22C0000;
                        break;
                    }
                    case 1: {
                        v2 = 0x360000;
                        break;
                    }
                    case 2: {
                        v2 = 0x1F40000;
                        break;
                    }
                    case 3: 
                    case 4: 
                    case 5: {
                        break;
                    }
                    case 6: {
                        v2 = 0;
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException();
                    }
                }
                v1 += v2;
            }
        }
        return v1;
    }

    @Override  // r3.G
    public b getAllocator() {
        return this.allocator;
    }

    @Override  // r3.G
    public long getBackBufferDurationUs() {
        return this.backBufferDurationUs;
    }

    @Override  // r3.G
    public void onPrepared() {
        this.targetBufferSize = 0;
        this.isBuffering = false;
    }

    @Override  // r3.G
    public void onReleased() {
        this.targetBufferSize = 0;
        this.isBuffering = false;
        this.allocator.reset();
    }

    @Override  // r3.G
    public void onStopped() {
        this.targetBufferSize = 0;
        this.isBuffering = false;
        this.allocator.reset();
    }

    @Override  // r3.G
    public void onTracksSelected(X[] arr_x, TrackGroupArray trackGroupArray0, t t0) {
        boolean z = false;
        for(int v = 0; v < arr_x.length; ++v) {
            if(((j)arr_x[v]).getTrackType() == 2 && t0.get(v) != null) {
                z = true;
                break;
            }
        }
        this.hasVideo = z;
        int v1 = this.targetBufferBytesOverwrite == -1 ? this.calculateTargetBufferSize(arr_x, t0) : this.targetBufferBytesOverwrite;
        this.targetBufferSize = v1;
        this.allocator.setTargetBufferSize(v1);
    }

    @Override  // r3.G
    public boolean retainBackBufferFromKeyframe() {
        return this.retainBackBufferFromKeyframe;
    }

    @Override  // r3.G
    public boolean shouldContinueLoading(long v, float f) {
        boolean z = true;
        boolean z1 = this.allocator.getTotalBytesAllocated() >= this.targetBufferSize;
        long v1 = this.hasVideo ? this.minBufferVideoUs : this.minBufferAudioUs;
        if(f > 1.0f) {
            v1 = Math.min(Y.getMediaDurationForPlayoutDuration(v1, f), this.maxBufferUs);
        }
        if(v < v1) {
            if(!this.prioritizeTimeOverSizeThresholds && z1) {
                z = false;
            }
            this.isBuffering = z;
            return this.isBuffering;
        }
        if(v >= this.maxBufferUs || z1) {
            this.isBuffering = false;
        }
        return this.isBuffering;
    }

    @Override  // r3.G
    public boolean shouldStartPlayback(long v, float f, boolean z) {
        long v1 = z ? this.bufferForPlaybackAfterRebufferUs : this.bufferForPlaybackUs;
        return v1 <= 0L || Y.getPlayoutDurationForMediaDuration(v, f) >= v1 || !this.prioritizeTimeOverSizeThresholds && this.allocator.getTotalBytesAllocated() >= this.targetBufferSize;
    }
}

