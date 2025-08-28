package r3;

import R3.a;
import R3.b;
import j4.Y;

public final class h0 {
    public long a;
    public b b;
    public long durationUs;
    public Object id;
    public Object uid;
    public int windowIndex;

    public h0() {
        super();
        this.b = b.NONE;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return h0.class.equals(class0) && (Y.areEqual(this.id, ((h0)object0).id) && Y.areEqual(this.uid, ((h0)object0).uid) && this.windowIndex == ((h0)object0).windowIndex && this.durationUs == ((h0)object0).durationUs && this.a == ((h0)object0).a && Y.areEqual(this.b, ((h0)object0).b));
        }
        return false;
    }

    public int getAdCountInAdGroup(int v) {
        return this.b.adGroups[v].count;
    }

    public long getAdDurationUs(int v, int v1) {
        a a0 = this.b.adGroups[v];
        return a0.count == -1 ? 0x8000000000000001L : a0.durationsUs[v1];
    }

    public int getAdGroupCount() {
        return this.b.adGroupCount;
    }

    public int getAdGroupIndexAfterPositionUs(long v) {
        return this.b.getAdGroupIndexAfterPositionUs(v, this.durationUs);
    }

    public int getAdGroupIndexForPositionUs(long v) {
        return this.b.getAdGroupIndexForPositionUs(v, this.durationUs);
    }

    public long getAdGroupTimeUs(int v) {
        return this.b.adGroupTimesUs[v];
    }

    public long getAdResumePositionUs() {
        return this.b.adResumePositionUs;
    }

    public long getDurationMs() {
        return k.usToMs(this.durationUs);
    }

    public long getDurationUs() {
        return this.durationUs;
    }

    public int getFirstAdIndexToPlay(int v) {
        return this.b.adGroups[v].getFirstAdIndexToPlay();
    }

    public int getNextAdIndexToPlay(int v, int v1) {
        return this.b.adGroups[v].getNextAdIndexToPlay(v1);
    }

    public long getPositionInWindowMs() {
        return k.usToMs(this.a);
    }

    public long getPositionInWindowUs() {
        return this.a;
    }

    public boolean hasPlayedAdGroup(int v) {
        return !this.b.adGroups[v].hasUnplayedAds();
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((((((this.id == null ? 0 : this.id.hashCode()) + 0xD9) * 0x1F + (this.uid == null ? 0 : this.uid.hashCode())) * 0x1F + this.windowIndex) * 0x1F + ((int)(this.durationUs ^ this.durationUs >>> 0x20))) * 0x1F + ((int)(this.a ^ this.a >>> 0x20))) * 0x1F;
        b b0 = this.b;
        if(b0 != null) {
            v = b0.hashCode();
        }
        return v1 + v;
    }

    public boolean isAdAvailable(int v, int v1) {
        a a0 = this.b.adGroups[v];
        return a0.count != -1 && a0.states[v1] != 0;
    }

    public h0 set(Object object0, Object object1, int v, long v1, long v2) {
        return this.set(object0, object1, v, v1, v2, b.NONE);
    }

    public h0 set(Object object0, Object object1, int v, long v1, long v2, b b0) {
        this.id = object0;
        this.uid = object1;
        this.windowIndex = v;
        this.durationUs = v1;
        this.a = v2;
        this.b = b0;
        return this;
    }
}

