package com.google.android.exoplayer2.metadata;

import J3.a;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.google.android.exoplayer2.Format;
import j4.Y;
import java.util.Arrays;
import java.util.List;

public final class Metadata implements Parcelable {
    public interface Entry extends Parcelable {
        default byte[] getWrappedMetadataBytes() {
            return null;
        }

        default Format getWrappedMetadataFormat() {
            return null;
        }
    }

    public static final Parcelable.Creator CREATOR;
    public final Entry[] b;

    static {
        Metadata.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public Metadata(Parcel parcel0) {
        super();
        this.b = new Entry[parcel0.readInt()];
        for(int v = 0; true; ++v) {
            Entry[] arr_metadata$Entry = this.b;
            if(v >= arr_metadata$Entry.length) {
                break;
            }
            arr_metadata$Entry[v] = (Entry)parcel0.readParcelable(Entry.class.getClassLoader());
        }
    }

    public Metadata(List list0) {
        super();
        Entry[] arr_metadata$Entry = new Entry[list0.size()];
        this.b = arr_metadata$Entry;
        list0.toArray(arr_metadata$Entry);
    }

    public Metadata(Entry[] arr_metadata$Entry) {
        super();
        this.b = arr_metadata$Entry;
    }

    public Metadata copyWithAppendedEntries(Entry[] arr_metadata$Entry) {
        return arr_metadata$Entry.length == 0 ? this : new Metadata(((Entry[])Y.nullSafeArrayConcatenation(this.b, arr_metadata$Entry)));
    }

    public Metadata copyWithAppendedEntriesFrom(Metadata metadata0) {
        return metadata0 == null ? this : this.copyWithAppendedEntries(metadata0.b);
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
            return Metadata.class == class0 ? Arrays.equals(this.b, ((Metadata)object0).b) : false;
        }
        return false;
    }

    public Entry get(int v) {
        return this.b[v];
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(this.b);
    }

    public int length() {
        return this.b.length;
    }

    @Override
    public String toString() {
        return "entries=" + Arrays.toString(this.b);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        Entry[] arr_metadata$Entry = this.b;
        parcel0.writeInt(arr_metadata$Entry.length);
        for(int v1 = 0; v1 < arr_metadata$Entry.length; ++v1) {
            parcel0.writeParcelable(arr_metadata$Entry[v1], 0);
        }
    }
}

