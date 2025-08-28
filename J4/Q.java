package j4;

import B.e;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class q {
    public static final int NOT_IN_LOOKUP_TABLE = -1;
    public final Metadata a;
    public final int bitsPerSample;
    public final int bitsPerSampleLookupKey;
    public final int channels;
    public final int maxBlockSizeSamples;
    public final int maxFrameSize;
    public final int minBlockSizeSamples;
    public final int minFrameSize;
    public final int sampleRate;
    public final int sampleRateLookupKey;
    public final p seekTable;
    public final long totalSamples;

    public q(int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7, p p0, Metadata metadata0) {
        super();
        this.minBlockSizeSamples = v;
        this.maxBlockSizeSamples = v1;
        this.minFrameSize = v2;
        this.maxFrameSize = v3;
        this.sampleRate = v4;
        this.sampleRateLookupKey = q.c(v4);
        this.channels = v5;
        this.bitsPerSample = v6;
        this.bitsPerSampleLookupKey = q.b(v6);
        this.totalSamples = v7;
        this.seekTable = p0;
        this.a = metadata0;
    }

    public q(int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7, ArrayList arrayList0, ArrayList arrayList1) {
        this(v, v1, v2, v3, v4, v5, v6, v7, null, q.a(arrayList0, arrayList1));
    }

    public q(byte[] arr_b, int v) {
        super();
        D d0 = new D(arr_b);
        d0.setPosition(v * 8);
        this.minBlockSizeSamples = d0.readBits(16);
        this.maxBlockSizeSamples = d0.readBits(16);
        this.minFrameSize = d0.readBits(24);
        this.maxFrameSize = d0.readBits(24);
        int v1 = d0.readBits(20);
        this.sampleRate = v1;
        this.sampleRateLookupKey = q.c(v1);
        this.channels = d0.readBits(3) + 1;
        int v2 = d0.readBits(5);
        this.bitsPerSample = v2 + 1;
        this.bitsPerSampleLookupKey = q.b(v2 + 1);
        this.totalSamples = d0.readBitsToLong(36);
        this.seekTable = null;
        this.a = null;
    }

    public static Metadata a(List list0, List list1) {
        if(list0.isEmpty() && list1.isEmpty()) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < list0.size(); ++v) {
            String s = (String)list0.get(v);
            String[] arr_s = Y.splitAtFirst(s, "=");
            if(arr_s.length == 2) {
                arrayList0.add(new VorbisComment(arr_s[0], arr_s[1]));
            }
            else {
                e.C("Failed to parse Vorbis comment: ", s, "FlacStreamMetadata");
            }
        }
        arrayList0.addAll(list1);
        return arrayList0.isEmpty() ? null : new Metadata(arrayList0);
    }

    public static int b(int v) {
        switch(v) {
            case 8: {
                return 1;
            }
            case 12: {
                return 2;
            }
            case 16: {
                return 4;
            }
            case 20: {
                return 5;
            }
            case 24: {
                return 6;
            }
            default: {
                return -1;
            }
        }
    }

    public static int c(int v) {
        switch(v) {
            case 8000: {
                return 4;
            }
            case 16000: {
                return 5;
            }
            case 22050: {
                return 6;
            }
            case 24000: {
                return 7;
            }
            case 32000: {
                return 8;
            }
            case 44100: {
                return 9;
            }
            case 48000: {
                return 10;
            }
            case 88200: {
                return 1;
            }
            case 96000: {
                return 11;
            }
            case 176400: {
                return 2;
            }
            case 192000: {
                return 3;
            }
            default: {
                return -1;
            }
        }
    }

    public q copyWithPictureFrames(List list0) {
        Metadata metadata0 = this.getMetadataCopyWithAppendedEntriesFrom(q.a(Collections.emptyList(), list0));
        return new q(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, this.seekTable, metadata0);
    }

    public q copyWithSeekTable(p p0) {
        return new q(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, p0, this.a);
    }

    public q copyWithVorbisComments(List list0) {
        Metadata metadata0 = this.getMetadataCopyWithAppendedEntriesFrom(q.a(list0, Collections.emptyList()));
        return new q(this.minBlockSizeSamples, this.maxBlockSizeSamples, this.minFrameSize, this.maxFrameSize, this.sampleRate, this.channels, this.bitsPerSample, this.totalSamples, this.seekTable, metadata0);
    }

    public long getApproxBytesPerFrame() {
        int v = this.maxFrameSize;
        if(v > 0) {
            return (((long)v) + ((long)this.minFrameSize)) / 2L + 1L;
        }
        return this.minBlockSizeSamples != this.maxBlockSizeSamples || this.minBlockSizeSamples <= 0 ? 0x1000L * ((long)this.channels) * ((long)this.bitsPerSample) / 8L + 0x40L : ((long)this.minBlockSizeSamples) * ((long)this.channels) * ((long)this.bitsPerSample) / 8L + 0x40L;
    }

    public int getBitRate() {
        return this.bitsPerSample * this.sampleRate * this.channels;
    }

    public long getDurationUs() {
        return this.totalSamples == 0L ? 0x8000000000000001L : this.totalSamples * 1000000L / ((long)this.sampleRate);
    }

    public Format getFormat(byte[] arr_b, Metadata metadata0) {
        arr_b[4] = (byte)0x80;
        Metadata metadata1 = this.getMetadataCopyWithAppendedEntriesFrom(metadata0);
        List list0 = Collections.singletonList(arr_b);
        return Format.createAudioSampleFormat(null, "audio/flac", null, this.getBitRate(), (this.maxFrameSize > 0 ? this.maxFrameSize : -1), this.channels, this.sampleRate, -1, 0, 0, list0, null, 0, null, metadata1);
    }

    public int getMaxDecodedFrameSize() {
        return this.bitsPerSample / 8 * (this.maxBlockSizeSamples * this.channels);
    }

    public Metadata getMetadataCopyWithAppendedEntriesFrom(Metadata metadata0) {
        return this.a == null ? metadata0 : this.a.copyWithAppendedEntriesFrom(metadata0);
    }

    public long getSampleNumber(long v) {
        return Y.constrainValue(v * ((long)this.sampleRate) / 1000000L, 0L, this.totalSamples - 1L);
    }
}

