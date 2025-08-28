package r3;

import j4.Y;

public final class i0 {
    public static final Object SINGLE_WINDOW_UID;
    public long defaultPositionUs;
    public long durationUs;
    public int firstPeriodIndex;
    public boolean isDynamic;
    public boolean isLive;
    public boolean isSeekable;
    public int lastPeriodIndex;
    public Object manifest;
    public long positionInFirstPeriodUs;
    public long presentationStartTimeMs;
    public Object tag;
    public Object uid;
    public long windowStartTimeMs;

    static {
        i0.SINGLE_WINDOW_UID = new Object();
    }

    public i0() {
        super();
        this.uid = i0.SINGLE_WINDOW_UID;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return i0.class.equals(class0) && (Y.areEqual(this.uid, ((i0)object0).uid) && Y.areEqual(this.tag, ((i0)object0).tag) && Y.areEqual(this.manifest, ((i0)object0).manifest) && this.presentationStartTimeMs == ((i0)object0).presentationStartTimeMs && this.windowStartTimeMs == ((i0)object0).windowStartTimeMs && this.isSeekable == ((i0)object0).isSeekable && this.isDynamic == ((i0)object0).isDynamic && this.isLive == ((i0)object0).isLive && this.defaultPositionUs == ((i0)object0).defaultPositionUs && this.durationUs == ((i0)object0).durationUs && this.firstPeriodIndex == ((i0)object0).firstPeriodIndex && this.lastPeriodIndex == ((i0)object0).lastPeriodIndex && this.positionInFirstPeriodUs == ((i0)object0).positionInFirstPeriodUs);
        }
        return false;
    }

    public long getDefaultPositionMs() {
        return k.usToMs(this.defaultPositionUs);
    }

    public long getDefaultPositionUs() {
        return this.defaultPositionUs;
    }

    public long getDurationMs() {
        return k.usToMs(this.durationUs);
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public long getPositionInFirstPeriodMs() {
        return k.usToMs(this.positionInFirstPeriodUs);
    }

    public long getPositionInFirstPeriodUs() {
        return this.positionInFirstPeriodUs;
    }

    @Override
    public int hashCode() {
        int v = this.uid.hashCode();
        int v1 = 0;
        int v2 = this.tag == null ? 0 : this.tag.hashCode();
        Object object0 = this.manifest;
        if(object0 != null) {
            v1 = object0.hashCode();
        }
        return ((((((((((((v + 0xD9) * 0x1F + v2) * 0x1F + v1) * 0x1F + ((int)(this.presentationStartTimeMs ^ this.presentationStartTimeMs >>> 0x20))) * 0x1F + ((int)(this.windowStartTimeMs ^ this.windowStartTimeMs >>> 0x20))) * 0x1F + this.isSeekable) * 0x1F + this.isDynamic) * 0x1F + this.isLive) * 0x1F + ((int)(this.defaultPositionUs ^ this.defaultPositionUs >>> 0x20))) * 0x1F + ((int)(this.durationUs ^ this.durationUs >>> 0x20))) * 0x1F + this.firstPeriodIndex) * 0x1F + this.lastPeriodIndex) * 0x1F + ((int)(this.positionInFirstPeriodUs ^ this.positionInFirstPeriodUs >>> 0x20));
    }

    public i0 set(Object object0, Object object1, Object object2, long v, long v1, boolean z, boolean z1, boolean z2, long v2, long v3, int v4, int v5, long v6) {
        this.uid = object0;
        this.tag = object1;
        this.manifest = object2;
        this.presentationStartTimeMs = v;
        this.windowStartTimeMs = v1;
        this.isSeekable = z;
        this.isDynamic = z1;
        this.isLive = z2;
        this.defaultPositionUs = v2;
        this.durationUs = v3;
        this.firstPeriodIndex = v4;
        this.lastPeriodIndex = v5;
        this.positionInFirstPeriodUs = v6;
        return this;
    }
}

