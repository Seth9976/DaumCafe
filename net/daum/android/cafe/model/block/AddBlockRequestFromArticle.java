package net.daum.android.cafe.model.block;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/model/block/AddBlockRequestFromArticle;", "", "grpid", "", "fldid", "dataid", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getGrpid", "()Ljava/lang/String;", "getFldid", "getDataid", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class AddBlockRequestFromArticle {
    public static final int $stable;
    private final int dataid;
    private final String fldid;
    private final String grpid;

    public AddBlockRequestFromArticle(String s, String s1, int v) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        super();
        this.grpid = s;
        this.fldid = s1;
        this.dataid = v;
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

    public final AddBlockRequestFromArticle copy(String s, String s1, int v) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "fldid");
        return new AddBlockRequestFromArticle(s, s1, v);
    }

    public static AddBlockRequestFromArticle copy$default(AddBlockRequestFromArticle addBlockRequestFromArticle0, String s, String s1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = addBlockRequestFromArticle0.grpid;
        }
        if((v1 & 2) != 0) {
            s1 = addBlockRequestFromArticle0.fldid;
        }
        if((v1 & 4) != 0) {
            v = addBlockRequestFromArticle0.dataid;
        }
        return addBlockRequestFromArticle0.copy(s, s1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AddBlockRequestFromArticle)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((AddBlockRequestFromArticle)object0).grpid)) {
            return false;
        }
        return A.areEqual(this.fldid, ((AddBlockRequestFromArticle)object0).fldid) ? this.dataid == ((AddBlockRequestFromArticle)object0).dataid : false;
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

    @Override
    public int hashCode() {
        return this.dataid + j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.fldid);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("AddBlockRequestFromArticle(grpid=", this.grpid, ", fldid=", this.fldid, ", dataid=");
        return e.l(this.dataid, ")", stringBuilder0);
    }
}

