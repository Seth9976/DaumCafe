package com.google.android.exoplayer2.metadata.icy;

import B.e;
import M3.b;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import j4.Y;
import j4.a;
import j4.v;
import java.util.List;
import java.util.Map;

public final class IcyHeaders implements Entry {
    public static final Parcelable.Creator CREATOR = null;
    public static final String REQUEST_HEADER_ENABLE_METADATA_NAME = "Icy-MetaData";
    public static final String REQUEST_HEADER_ENABLE_METADATA_VALUE = "1";
    public final int bitrate;
    public final String genre;
    public final boolean isPublic;
    public final int metadataInterval;
    public final String name;
    public final String url;

    static {
        IcyHeaders.CREATOR = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public IcyHeaders(int v, String s, String s1, String s2, boolean z, int v1) {
        super();
        a.checkArgument(v1 == -1 || v1 > 0);
        this.bitrate = v;
        this.genre = s;
        this.name = s1;
        this.url = s2;
        this.isPublic = z;
        this.metadataInterval = v1;
    }

    public IcyHeaders(Parcel parcel0) {
        super();
        this.bitrate = parcel0.readInt();
        this.genre = parcel0.readString();
        this.name = parcel0.readString();
        this.url = parcel0.readString();
        this.isPublic = Y.readBoolean(parcel0);
        this.metadataInterval = parcel0.readInt();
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
            return IcyHeaders.class == class0 && (this.bitrate == ((IcyHeaders)object0).bitrate && Y.areEqual(this.genre, ((IcyHeaders)object0).genre) && Y.areEqual(this.name, ((IcyHeaders)object0).name) && Y.areEqual(this.url, ((IcyHeaders)object0).url) && this.isPublic == ((IcyHeaders)object0).isPublic && this.metadataInterval == ((IcyHeaders)object0).metadataInterval);
        }
        return false;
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
    public int hashCode() {
        int v = (this.bitrate + 0x20F) * 0x1F;
        int v1 = 0;
        int v2 = this.genre == null ? 0 : this.genre.hashCode();
        int v3 = this.name == null ? 0 : this.name.hashCode();
        String s = this.url;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((((v + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F + this.isPublic) * 0x1F + this.metadataInterval;
    }

    public static IcyHeaders parse(Map map0) {
        int v3;
        boolean z1;
        String s3;
        String s2;
        String s1;
        int v2;
        boolean z;
        int v1;
        List list0 = (List)map0.get("icy-br");
        int v = -1;
        if(list0 == null) {
            z = false;
            v2 = -1;
        }
        else {
            String s = (String)list0.get(0);
            try {
                v1 = -1;
                v1 = Integer.parseInt(s) * 1000;
                if(v1 <= 0) {
                    v.w("IcyHeaders", "Invalid bitrate: " + s);
                    z = false;
                    v1 = -1;
                }
                else {
                    z = true;
                }
            }
            catch(NumberFormatException unused_ex) {
                e.C("Invalid bitrate header: ", s, "IcyHeaders");
                z = false;
            }
            v2 = v1;
        }
        List list1 = (List)map0.get("icy-genre");
        if(list1 == null) {
            s1 = null;
        }
        else {
            s1 = (String)list1.get(0);
            z = true;
        }
        List list2 = (List)map0.get("icy-name");
        if(list2 == null) {
            s2 = null;
        }
        else {
            s2 = (String)list2.get(0);
            z = true;
        }
        List list3 = (List)map0.get("icy-url");
        if(list3 == null) {
            s3 = null;
        }
        else {
            s3 = (String)list3.get(0);
            z = true;
        }
        List list4 = (List)map0.get("icy-pub");
        if(list4 == null) {
            z1 = false;
        }
        else {
            z1 = ((String)list4.get(0)).equals("1");
            z = true;
        }
        List list5 = (List)map0.get("icy-metaint");
        if(list5 != null) {
            String s4 = (String)list5.get(0);
            try {
                v3 = Integer.parseInt(s4);
                if(v3 > 0) {
                    return new IcyHeaders(v2, s1, s2, s3, z1, v3);
                }
                goto label_49;
            }
            catch(NumberFormatException unused_ex) {
                e.C("Invalid metadata interval: ", s4, "IcyHeaders");
                return z ? new IcyHeaders(v2, s1, s2, s3, z1, v) : null;
            }
            return new IcyHeaders(v2, s1, s2, s3, z1, v3);
            try {
            label_49:
                v.w("IcyHeaders", "Invalid metadata interval: " + s4);
                return z ? new IcyHeaders(v2, s1, s2, s3, z1, -1) : null;
            }
            catch(NumberFormatException unused_ex) {
                v = v3;
            }
            e.C("Invalid metadata interval: ", s4, "IcyHeaders");
            return z ? new IcyHeaders(v2, s1, s2, s3, z1, v) : null;
        }
        return z ? new IcyHeaders(v2, s1, s2, s3, z1, -1) : null;
    }

    @Override
    public String toString() {
        return "IcyHeaders: name=\"" + this.name + "\", genre=\"" + this.genre + "\", bitrate=" + this.bitrate + ", metadataInterval=" + this.metadataInterval;
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeInt(this.bitrate);
        parcel0.writeString(this.genre);
        parcel0.writeString(this.name);
        parcel0.writeString(this.url);
        Y.writeBoolean(parcel0, this.isPublic);
        parcel0.writeInt(this.metadataInterval);
    }
}

