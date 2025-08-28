package net.daum.android.cafe.model.search;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J1\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/model/search/SearchableBoard;", "", "grpid", "", "fldid", "fldname", "fldtype", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGrpid", "()Ljava/lang/String;", "getFldid", "getFldname", "getFldtype", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchableBoard {
    public static final int $stable;
    private final String fldid;
    private final String fldname;
    private final String fldtype;
    private final String grpid;

    public SearchableBoard(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "fldname");
        A.checkNotNullParameter(s3, "fldtype");
        super();
        this.grpid = s;
        this.fldid = s1;
        this.fldname = s2;
        this.fldtype = s3;
    }

    public final String component1() {
        return this.grpid;
    }

    public final String component2() {
        return this.fldid;
    }

    public final String component3() {
        return this.fldname;
    }

    public final String component4() {
        return this.fldtype;
    }

    public final SearchableBoard copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        A.checkNotNullParameter(s2, "fldname");
        A.checkNotNullParameter(s3, "fldtype");
        return new SearchableBoard(s, s1, s2, s3);
    }

    public static SearchableBoard copy$default(SearchableBoard searchableBoard0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = searchableBoard0.grpid;
        }
        if((v & 2) != 0) {
            s1 = searchableBoard0.fldid;
        }
        if((v & 4) != 0) {
            s2 = searchableBoard0.fldname;
        }
        if((v & 8) != 0) {
            s3 = searchableBoard0.fldtype;
        }
        return searchableBoard0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchableBoard)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((SearchableBoard)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((SearchableBoard)object0).fldid)) {
            return false;
        }
        return A.areEqual(this.fldname, ((SearchableBoard)object0).fldname) ? A.areEqual(this.fldtype, ((SearchableBoard)object0).fldtype) : false;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFldname() {
        return this.fldname;
    }

    public final String getFldtype() {
        return this.fldtype;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    @Override
    public int hashCode() {
        return this.fldtype.hashCode() + j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.fldid), 0x1F, this.fldname);
    }

    @Override
    public String toString() {
        return a.t(a.w("SearchableBoard(grpid=", this.grpid, ", fldid=", this.fldid, ", fldname="), this.fldname, ", fldtype=", this.fldtype, ")");
    }
}

