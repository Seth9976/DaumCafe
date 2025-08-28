package net.daum.android.cafe.model.mynotice;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR \u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeOcafeActions;", "Lnet/daum/android/cafe/model/RequestResult;", "Ljava/io/Serializable;", "listCnt", "", "list", "", "Lnet/daum/android/cafe/model/mynotice/NoticeOcafeAction;", "<init>", "(ILjava/util/List;)V", "getListCnt", "()I", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeOcafeActions extends RequestResult implements Serializable {
    public static final int $stable = 8;
    private List list;
    private final int listCnt;

    public NoticeOcafeActions() {
        this(0, null, 3, null);
    }

    public NoticeOcafeActions(int v, List list0) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.listCnt = v;
        this.list = list0;
    }

    public NoticeOcafeActions(int v, List list0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        this(v, list0);
    }

    public final List getList() {
        return this.list;
    }

    public final int getListCnt() {
        return this.listCnt;
    }

    public final void setList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.list = list0;
    }
}

