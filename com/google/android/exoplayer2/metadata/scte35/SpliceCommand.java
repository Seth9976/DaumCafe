package com.google.android.exoplayer2.metadata.scte35;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;

public abstract class SpliceCommand implements Entry {
    public SpliceCommand() {
        super();
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public byte[] getWrappedMetadataBytes() {
        return Entry.super.getWrappedMetadataBytes();
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public Format getWrappedMetadataFormat() {
        return Entry.super.getWrappedMetadataFormat();
    }

    @Override
    public String toString() {
        return "SCTE-35 splice command: type=" + this.getClass().getSimpleName();
    }
}

