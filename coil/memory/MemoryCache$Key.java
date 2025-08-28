package coil.memory;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import i2.d;
import i2.e;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\u0018\u00002\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u0003\u001A\u00020\u00022\u0014\b\u0002\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001A\u0010\u000E\u001A\u00020\r2\b\u0010\f\u001A\u0004\u0018\u00010\u000BH\u0096\u0002¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0011\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000F\u0010\u0015\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u001F\u0010\u001A\u001A\u00020\u00192\u0006\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0018\u001A\u00020\u0010H\u0016¢\u0006\u0004\b\u001A\u0010\u001BR\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001E\u0010\u0014R#\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001F\u0010 \u001A\u0004\b!\u0010\"¨\u0006$"}, d2 = {"coil/memory/MemoryCache$Key", "Landroid/os/Parcelable;", "", "key", "", "extras", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcoil/memory/MemoryCache$Key;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lcoil/memory/MemoryCache$Key;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "b", "Ljava/lang/String;", "getKey", "c", "Ljava/util/Map;", "getExtras", "()Ljava/util/Map;", "i2/e", "coil-base_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MemoryCache.Key implements Parcelable {
    @Deprecated
    public static final Parcelable.Creator CREATOR;
    public final String b;
    public final Map c;

    static {
        new e(null);
        MemoryCache.Key.CREATOR = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public MemoryCache.Key(String s, Map map0) {
        super();
        this.b = s;
        this.c = map0;
    }

    public MemoryCache.Key(String s, Map map0, int v, s s1) {
        if((v & 2) != 0) {
            map0 = G0.emptyMap();
        }
        this(s, map0);
    }

    public final MemoryCache.Key copy(String s, Map map0) {
        return new MemoryCache.Key(s, map0);
    }

    public static MemoryCache.Key copy$default(MemoryCache.Key memoryCache$Key0, String s, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            s = memoryCache$Key0.b;
        }
        if((v & 2) != 0) {
            map0 = memoryCache$Key0.c;
        }
        return memoryCache$Key0.copy(s, map0);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof MemoryCache.Key && A.areEqual(this.b, ((MemoryCache.Key)object0).b) && A.areEqual(this.c, ((MemoryCache.Key)object0).c);
    }

    public final Map getExtras() {
        return this.c;
    }

    public final String getKey() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Key(key=" + this.b + ", extras=" + this.c + ')';
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.b);
        parcel0.writeInt(this.c.size());
        for(Object object0: this.c.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            String s1 = (String)((Map.Entry)object0).getValue();
            parcel0.writeString(s);
            parcel0.writeString(s1);
        }
    }
}

