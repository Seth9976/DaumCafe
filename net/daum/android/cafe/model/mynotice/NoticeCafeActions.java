package net.daum.android.cafe.model.mynotice;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J#\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR \u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeCafeActions;", "Lnet/daum/android/cafe/model/RequestResult;", "Ljava/io/Serializable;", "listCnt", "", "list", "", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "<init>", "(ILjava/util/List;)V", "getListCnt", "()I", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeActions extends RequestResult implements Serializable {
    public static final int $stable = 8;
    private List list;
    private final int listCnt;

    public NoticeCafeActions() {
        this(0, null, 3, null);
    }

    public NoticeCafeActions(int v, List list0) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.listCnt = v;
        this.list = list0;
    }

    public NoticeCafeActions(int v, List list0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(v, list0);
    }

    public final int component1() {
        return this.listCnt;
    }

    public final List component2() {
        return this.list;
    }

    public final NoticeCafeActions copy(int v, List list0) {
        A.checkNotNullParameter(list0, "list");
        return new NoticeCafeActions(v, list0);
    }

    public static NoticeCafeActions copy$default(NoticeCafeActions noticeCafeActions0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = noticeCafeActions0.listCnt;
        }
        if((v1 & 2) != 0) {
            list0 = noticeCafeActions0.list;
        }
        return noticeCafeActions0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticeCafeActions)) {
            return false;
        }
        return this.listCnt == ((NoticeCafeActions)object0).listCnt ? A.areEqual(this.list, ((NoticeCafeActions)object0).list) : false;
    }

    public final List getList() {
        return this.list;
    }

    public final int getListCnt() {
        return this.listCnt;
    }

    @Override
    public int hashCode() {
        return this.list.hashCode() + this.listCnt * 0x1F;
    }

    public final void setList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.list = list0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "NoticeCafeActions(listCnt=" + this.listCnt + ", list=" + this.list + ")";
    }
}

