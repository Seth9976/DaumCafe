package net.daum.android.cafe.model.block;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import r6.c;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000F\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0006HÆ\u0003J1\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u000BR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0016\u0010\u0007\u001A\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000E¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/model/block/AddBlockRequestFromComment;", "", "grpid", "", "fldid", "dataid", "", "seq", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "getGrpid", "()Ljava/lang/String;", "getFldid", "getDataid", "()I", "getSeq", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AddBlockRequestFromComment {
    public static final int $stable;
    private final int dataid;
    private final String fldid;
    private final String grpid;
    @c("cmtdataid")
    private final int seq;

    public AddBlockRequestFromComment(String s, String s1, int v, int v1) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        super();
        this.grpid = s;
        this.fldid = s1;
        this.dataid = v;
        this.seq = v1;
    }

    public final String component1() {
        return this.grpid;
    }

    public final String component2() {
        return this.fldid;
    }

    public final int component3() {
        return this.dataid;
    }

    public final int component4() {
        return this.seq;
    }

    public final AddBlockRequestFromComment copy(String s, String s1, int v, int v1) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        return new AddBlockRequestFromComment(s, s1, v, v1);
    }

    public static AddBlockRequestFromComment copy$default(AddBlockRequestFromComment addBlockRequestFromComment0, String s, String s1, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = addBlockRequestFromComment0.grpid;
        }
        if((v2 & 2) != 0) {
            s1 = addBlockRequestFromComment0.fldid;
        }
        if((v2 & 4) != 0) {
            v = addBlockRequestFromComment0.dataid;
        }
        if((v2 & 8) != 0) {
            v1 = addBlockRequestFromComment0.seq;
        }
        return addBlockRequestFromComment0.copy(s, s1, v, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AddBlockRequestFromComment)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((AddBlockRequestFromComment)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((AddBlockRequestFromComment)object0).fldid)) {
            return false;
        }
        return this.dataid == ((AddBlockRequestFromComment)object0).dataid ? this.seq == ((AddBlockRequestFromComment)object0).seq : false;
    }

    public final int getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final int getSeq() {
        return this.seq;
    }

    @Override
    public int hashCode() {
        return this.seq + j0.c(this.dataid, j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.fldid), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("AddBlockRequestFromComment(grpid=", this.grpid, ", fldid=", this.fldid, ", dataid=");
        stringBuilder0.append(this.dataid);
        stringBuilder0.append(", seq=");
        stringBuilder0.append(this.seq);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

