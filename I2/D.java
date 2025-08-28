package i2;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import coil.memory.MemoryCache.Key;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.A;

public final class d implements Parcelable.Creator {
    public MemoryCache.Key createFromParcel(Parcel parcel0) {
        String s = parcel0.readString();
        A.checkNotNull(s);
        int v = parcel0.readInt();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
        for(int v1 = 0; v1 < v; ++v1) {
            String s1 = parcel0.readString();
            A.checkNotNull(s1);
            String s2 = parcel0.readString();
            A.checkNotNull(s2);
            linkedHashMap0.put(s1, s2);
        }
        return new MemoryCache.Key(s, linkedHashMap0);
    }

    @Override  // android.os.Parcelable$Creator
    public Object createFromParcel(Parcel parcel0) {
        return this.createFromParcel(parcel0);
    }

    public MemoryCache.Key[] newArray(int v) {
        return new MemoryCache.Key[v];
    }

    @Override  // android.os.Parcelable$Creator
    public Object[] newArray(int v) {
        return this.newArray(v);
    }
}

