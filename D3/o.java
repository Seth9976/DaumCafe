package D3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import j4.E;
import j4.a;
import x3.F;

public final class o {
    public final E a;
    public final E b;
    public int currentSampleInTrackRun;
    public int currentSampleIndex;
    public int currentTrackRunIndex;
    public k defaultSampleValues;
    public int firstSampleToOutputIndex;
    public final z fragment;
    public final F output;
    public final E scratch;
    public x track;

    public o(F f0) {
        super();
        this.output = f0;
        this.fragment = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.scratch = new E();
        this.a = new E(1);
        this.b = new E();
    }

    public final y a() {
        y y0 = this.fragment.trackEncryptionBox == null ? this.track.getSampleDescriptionEncryptionBox(this.fragment.header.sampleDescriptionIndex) : this.fragment.trackEncryptionBox;
        return y0 != null && y0.isEncrypted ? y0 : null;
    }

    public void init(x x0, k k0) {
        this.track = (x)a.checkNotNull(x0);
        this.defaultSampleValues = (k)a.checkNotNull(k0);
        this.output.format(x0.format);
        this.reset();
    }

    public boolean next() {
        ++this.currentSampleIndex;
        int v = this.currentSampleInTrackRun + 1;
        this.currentSampleInTrackRun = v;
        int v1 = this.currentTrackRunIndex;
        if(v == this.fragment.trunLength[v1]) {
            this.currentTrackRunIndex = v1 + 1;
            this.currentSampleInTrackRun = 0;
            return false;
        }
        return true;
    }

    public int outputSampleEncryptionData(int v, int v1) {
        E e0;
        y y0 = this.a();
        if(y0 == null) {
            return 0;
        }
        int v2 = y0.perSampleIvSize;
        if(v2 == 0) {
            this.b.reset(y0.defaultInitializationVector, y0.defaultInitializationVector.length);
            v2 = y0.defaultInitializationVector.length;
            e0 = this.b;
        }
        else {
            e0 = this.fragment.sampleEncryptionData;
        }
        boolean z = this.fragment.sampleHasSubsampleEncryptionTable(this.currentSampleIndex);
        boolean z1 = z || v1 != 0;
        this.a.data[0] = (byte)((z1 ? 0x80 : 0) | v2);
        this.a.setPosition(0);
        this.output.sampleData(this.a, 1);
        this.output.sampleData(e0, v2);
        if(!z1) {
            return v2 + 1;
        }
        if(!z) {
            this.scratch.reset(8);
            byte[] arr_b = this.scratch.data;
            arr_b[0] = 0;
            arr_b[1] = 1;
            arr_b[2] = (byte)(v1 >> 8 & 0xFF);
            arr_b[3] = (byte)(v1 & 0xFF);
            arr_b[4] = (byte)(v >> 24 & 0xFF);
            arr_b[5] = (byte)(v >> 16 & 0xFF);
            arr_b[6] = (byte)(v >> 8 & 0xFF);
            arr_b[7] = (byte)(v & 0xFF);
            this.output.sampleData(this.scratch, 8);
            return v2 + 9;
        }
        E e1 = this.fragment.sampleEncryptionData;
        int v3 = e1.readUnsignedShort();
        e1.skipBytes(-2);
        int v4 = v3 * 6 + 2;
        if(v1 != 0) {
            this.scratch.reset(v4);
            this.scratch.readBytes(e1.data, 0, v4);
            e1.skipBytes(v4);
            e1 = this.scratch;
            byte[] arr_b1 = e1.data;
            int v5 = ((arr_b1[2] & 0xFF) << 8 | arr_b1[3] & 0xFF) + v1;
            arr_b1[2] = (byte)(v5 >> 8 & 0xFF);
            arr_b1[3] = (byte)(v5 & 0xFF);
        }
        this.output.sampleData(e1, v4);
        return v2 + 1 + v4;
    }

    public void reset() {
        this.fragment.reset();
        this.currentSampleIndex = 0;
        this.currentTrackRunIndex = 0;
        this.currentSampleInTrackRun = 0;
        this.firstSampleToOutputIndex = 0;
    }

    public void seek(long v) {
        for(int v1 = this.currentSampleIndex; v1 < this.fragment.sampleCount && this.fragment.getSamplePresentationTimeUs(v1) < v; ++v1) {
            if(this.fragment.sampleIsSyncFrameTable[v1]) {
                this.firstSampleToOutputIndex = v1;
            }
        }
    }

    public void updateDrmInitData(DrmInitData drmInitData0) {
        y y0 = this.track.getSampleDescriptionEncryptionBox(this.fragment.header.sampleDescriptionIndex);
        Format format0 = this.track.format.copyWithDrmInitData(drmInitData0.copyWithSchemeType((y0 == null ? null : y0.schemeType)));
        this.output.format(format0);
    }
}

