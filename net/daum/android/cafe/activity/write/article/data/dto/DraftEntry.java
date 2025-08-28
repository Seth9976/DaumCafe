package net.daum.android.cafe.activity.write.article.data.dto;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/DraftEntry;", "", "id", "", "regdt", "", "title", "", "<init>", "(JILjava/lang/String;)V", "getId", "()J", "getRegdt", "()I", "getTitle", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DraftEntry {
    public static final int $stable;
    private final long id;
    private final int regdt;
    private final String title;

    public DraftEntry(long v, int v1, String s) {
        A.checkNotNullParameter(s, "title");
        super();
        this.id = v;
        this.regdt = v1;
        this.title = s;
    }

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.regdt;
    }

    public final String component3() {
        return this.title;
    }

    public final DraftEntry copy(long v, int v1, String s) {
        A.checkNotNullParameter(s, "title");
        return new DraftEntry(v, v1, s);
    }

    public static DraftEntry copy$default(DraftEntry draftEntry0, long v, int v1, String s, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = draftEntry0.id;
        }
        if((v2 & 2) != 0) {
            v1 = draftEntry0.regdt;
        }
        if((v2 & 4) != 0) {
            s = draftEntry0.title;
        }
        return draftEntry0.copy(v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof DraftEntry)) {
            return false;
        }
        if(this.id != ((DraftEntry)object0).id) {
            return false;
        }
        return this.regdt == ((DraftEntry)object0).regdt ? A.areEqual(this.title, ((DraftEntry)object0).title) : false;
    }

    public final long getId() {
        return this.id;
    }

    public final int getRegdt() {
        return this.regdt;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.title.hashCode() + j0.c(this.regdt, Long.hashCode(this.id) * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DraftEntry(id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", regdt=");
        stringBuilder0.append(this.regdt);
        return a.s(stringBuilder0, ", title=", this.title, ")");
    }
}

