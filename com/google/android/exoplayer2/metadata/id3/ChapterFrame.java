package com.google.android.exoplayer2.metadata.id3;

import N3.c;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.Arrays;

public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ID = "CHAP";
    public final Id3Frame[] b;
    public final String chapterId;
    public final long endOffset;
    public final int endTimeMs;
    public final long startOffset;
    public final int startTimeMs;

    static {
        ChapterFrame.CREATOR = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public ChapterFrame(Parcel parcel0) {
        super("CHAP");
        this.chapterId = (String)Y.castNonNull(parcel0.readString());
        this.startTimeMs = parcel0.readInt();
        this.endTimeMs = parcel0.readInt();
        this.startOffset = parcel0.readLong();
        this.endOffset = parcel0.readLong();
        int v = parcel0.readInt();
        this.b = new Id3Frame[v];
        for(int v1 = 0; v1 < v; ++v1) {
            this.b[v1] = (Id3Frame)parcel0.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String s, int v, int v1, long v2, long v3, Id3Frame[] arr_id3Frame) {
        super("CHAP");
        this.chapterId = s;
        this.startTimeMs = v;
        this.endTimeMs = v1;
        this.startOffset = v2;
        this.endOffset = v3;
        this.b = arr_id3Frame;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return ChapterFrame.class == class0 && (this.startTimeMs == ((ChapterFrame)object0).startTimeMs && this.endTimeMs == ((ChapterFrame)object0).endTimeMs && this.startOffset == ((ChapterFrame)object0).startOffset && this.endOffset == ((ChapterFrame)object0).endOffset && Y.areEqual(this.chapterId, ((ChapterFrame)object0).chapterId) && Arrays.equals(this.b, ((ChapterFrame)object0).b));
        }
        return false;
    }

    public Id3Frame getSubFrame(int v) {
        return this.b[v];
    }

    public int getSubFrameCount() {
        return this.b.length;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public byte[] getWrappedMetadataBytes() {
        return super.getWrappedMetadataBytes();
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public Format getWrappedMetadataFormat() {
        return super.getWrappedMetadataFormat();
    }

    @Override
    public int hashCode() {
        int v = ((((this.startTimeMs + 0x20F) * 0x1F + this.endTimeMs) * 0x1F + ((int)this.startOffset)) * 0x1F + ((int)this.endOffset)) * 0x1F;
        return this.chapterId == null ? v : v + this.chapterId.hashCode();
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.chapterId);
        parcel0.writeInt(this.startTimeMs);
        parcel0.writeInt(this.endTimeMs);
        parcel0.writeLong(this.startOffset);
        parcel0.writeLong(this.endOffset);
        Id3Frame[] arr_id3Frame = this.b;
        parcel0.writeInt(arr_id3Frame.length);
        for(int v1 = 0; v1 < arr_id3Frame.length; ++v1) {
            parcel0.writeParcelable(arr_id3Frame[v1], 0);
        }
    }
}

