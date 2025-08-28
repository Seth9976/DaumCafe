package D3;

import com.google.android.exoplayer2.Format;

public final class x {
    public static final int TRANSFORMATION_CEA608_CDAT = 1;
    public static final int TRANSFORMATION_NONE;
    public final y[] a;
    public final long durationUs;
    public final long[] editListDurations;
    public final long[] editListMediaTimes;
    public final Format format;
    public final int id;
    public final long movieTimescale;
    public final int nalUnitLengthFieldLength;
    public final int sampleTransformation;
    public final long timescale;
    public final int type;

    public x(int v, int v1, long v2, long v3, long v4, Format format0, int v5, y[] arr_y, int v6, long[] arr_v, long[] arr_v1) {
        super();
        this.id = v;
        this.type = v1;
        this.timescale = v2;
        this.movieTimescale = v3;
        this.durationUs = v4;
        this.format = format0;
        this.sampleTransformation = v5;
        this.a = arr_y;
        this.nalUnitLengthFieldLength = v6;
        this.editListDurations = arr_v;
        this.editListMediaTimes = arr_v1;
    }

    public x copyWithFormat(Format format0) {
        return new x(this.id, this.type, this.timescale, this.movieTimescale, this.durationUs, format0, this.sampleTransformation, this.a, this.nalUnitLengthFieldLength, this.editListDurations, this.editListMediaTimes);
    }

    public y getSampleDescriptionEncryptionBox(int v) {
        return this.a == null ? null : this.a[v];
    }
}

