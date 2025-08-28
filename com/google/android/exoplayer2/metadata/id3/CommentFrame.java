package com.google.android.exoplayer2.metadata.id3;

import N3.e;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import j4.Y;

public final class CommentFrame extends Id3Frame {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ID = "COMM";
    public final String description;
    public final String language;
    public final String text;

    static {
        CommentFrame.CREATOR = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public CommentFrame(Parcel parcel0) {
        super("COMM");
        this.language = (String)Y.castNonNull(parcel0.readString());
        this.description = (String)Y.castNonNull(parcel0.readString());
        this.text = (String)Y.castNonNull(parcel0.readString());
    }

    public CommentFrame(String s, String s1, String s2) {
        super("COMM");
        this.language = s;
        this.description = s1;
        this.text = s2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return CommentFrame.class == class0 && (Y.areEqual(this.description, ((CommentFrame)object0).description) && Y.areEqual(this.language, ((CommentFrame)object0).language) && Y.areEqual(this.text, ((CommentFrame)object0).text));
        }
        return false;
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
        int v = 0;
        int v1 = this.language == null ? 0 : this.language.hashCode();
        int v2 = this.description == null ? 0 : this.description.hashCode();
        String s = this.text;
        if(s != null) {
            v = s.hashCode();
        }
        return ((v1 + 0x20F) * 0x1F + v2) * 0x1F + v;
    }

    @Override  // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": language=" + this.language + ", description=" + this.description;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.id);
        parcel0.writeString(this.language);
        parcel0.writeString(this.text);
    }
}

