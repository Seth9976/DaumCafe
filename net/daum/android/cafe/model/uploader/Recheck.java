package net.daum.android.cafe.model.uploader;

import B.e;
import androidx.compose.animation.j0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/model/uploader/Recheck;", "", "count", "", "interval", "key", "", "<init>", "(IIJ)V", "getCount", "()I", "getInterval", "getKey", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Recheck {
    public static final int $stable;
    private final int count;
    private final int interval;
    private final long key;

    public Recheck(int v, int v1, long v2) {
        super();
        this.count = v;
        this.interval = v1;
        this.key = v2;
    }

    public final int component1() {
        return this.count;
    }

    public final int component2() {
        return this.interval;
    }

    public final long component3() {
        return this.key;
    }

    public final Recheck copy(int v, int v1, long v2) {
        return new Recheck(v, v1, v2);
    }

    public static Recheck copy$default(Recheck recheck0, int v, int v1, long v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = recheck0.count;
        }
        if((v3 & 2) != 0) {
            v1 = recheck0.interval;
        }
        if((v3 & 4) != 0) {
            v2 = recheck0.key;
        }
        return recheck0.copy(v, v1, v2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Recheck)) {
            return false;
        }
        if(this.count != ((Recheck)object0).count) {
            return false;
        }
        return this.interval == ((Recheck)object0).interval ? this.key == ((Recheck)object0).key : false;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final long getKey() {
        return this.key;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.key) + j0.c(this.interval, this.count * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.t(this.count, this.interval, "Recheck(count=", ", interval=", ", key=");
        return e.n(this.key, ")", stringBuilder0);
    }
}

