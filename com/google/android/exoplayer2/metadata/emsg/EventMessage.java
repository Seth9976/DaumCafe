package com.google.android.exoplayer2.metadata.emsg;

import K3.a;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import j4.Y;
import java.util.Arrays;

public final class EventMessage implements Entry {
    public static final Parcelable.Creator CREATOR = null;
    public static final String ID3_SCHEME_ID_AOM = "https://aomedia.org/emsg/ID3";
    public static final String SCTE35_SCHEME_ID = "urn:scte:scte35:2014:bin";
    public int b;
    public static final Format c;
    public static final Format d;
    public final long durationMs;
    public final long id;
    public final byte[] messageData;
    public final String schemeIdUri;
    public final String value;

    static {
        EventMessage.c = Format.createSampleFormat(null, "application/id3", 0x7FFFFFFFFFFFFFFFL);
        EventMessage.d = Format.createSampleFormat(null, "application/x-scte35", 0x7FFFFFFFFFFFFFFFL);
        EventMessage.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public EventMessage(Parcel parcel0) {
        super();
        this.schemeIdUri = (String)Y.castNonNull(parcel0.readString());
        this.value = (String)Y.castNonNull(parcel0.readString());
        this.durationMs = parcel0.readLong();
        this.id = parcel0.readLong();
        this.messageData = (byte[])Y.castNonNull(parcel0.createByteArray());
    }

    public EventMessage(String s, String s1, long v, long v1, byte[] arr_b) {
        super();
        this.schemeIdUri = s;
        this.value = s1;
        this.durationMs = v;
        this.id = v1;
        this.messageData = arr_b;
    }

    @Override  // android.os.Parcelable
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
            return EventMessage.class == class0 && (this.durationMs == ((EventMessage)object0).durationMs && this.id == ((EventMessage)object0).id && Y.areEqual(this.schemeIdUri, ((EventMessage)object0).schemeIdUri) && Y.areEqual(this.value, ((EventMessage)object0).value) && Arrays.equals(this.messageData, ((EventMessage)object0).messageData));
        }
        return false;
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public byte[] getWrappedMetadataBytes() {
        return this.getWrappedMetadataFormat() == null ? null : this.messageData;
    }

    @Override  // com.google.android.exoplayer2.metadata.Metadata$Entry
    public Format getWrappedMetadataFormat() {
        this.schemeIdUri.getClass();
        switch(this.schemeIdUri) {
            case "https://aomedia.org/emsg/ID3": {
                return EventMessage.c;
            }
            case "https://developer.apple.com/streaming/emsg-id3": {
                return EventMessage.c;
            }
            case "urn:scte:scte35:2014:bin": {
                return EventMessage.d;
            }
            default: {
                return null;
            }
        }
    }

    @Override
    public int hashCode() {
        if(this.b == 0) {
            int v = 0;
            int v1 = this.schemeIdUri == null ? 0 : this.schemeIdUri.hashCode();
            String s = this.value;
            if(s != null) {
                v = s.hashCode();
            }
            this.b = Arrays.hashCode(this.messageData) + ((((v1 + 0x20F) * 0x1F + v) * 0x1F + ((int)(this.durationMs ^ this.durationMs >>> 0x20))) * 0x1F + ((int)(this.id ^ this.id >>> 0x20))) * 0x1F;
        }
        return this.b;
    }

    @Override
    public String toString() {
        return "EMSG: scheme=" + this.schemeIdUri + ", id=" + this.id + ", durationMs=" + this.durationMs + ", value=" + this.value;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.schemeIdUri);
        parcel0.writeString(this.value);
        parcel0.writeLong(this.durationMs);
        parcel0.writeLong(this.id);
        parcel0.writeByteArray(this.messageData);
    }
}

