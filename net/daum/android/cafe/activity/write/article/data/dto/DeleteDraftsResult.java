package net.daum.android.cafe.activity.write.article.data.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R \u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/DeleteDraftsResult;", "Lnet/daum/android/cafe/model/RequestResult;", "unDeletedIds", "", "", "<init>", "(Ljava/util/List;)V", "getUnDeletedIds", "()Ljava/util/List;", "setUnDeletedIds", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class DeleteDraftsResult extends RequestResult {
    public static final int $stable = 8;
    private List unDeletedIds;

    public DeleteDraftsResult(List list0) {
        A.checkNotNullParameter(list0, "unDeletedIds");
        super();
        this.unDeletedIds = list0;
    }

    public final List component1() {
        return this.unDeletedIds;
    }

    public final DeleteDraftsResult copy(List list0) {
        A.checkNotNullParameter(list0, "unDeletedIds");
        return new DeleteDraftsResult(list0);
    }

    public static DeleteDraftsResult copy$default(DeleteDraftsResult deleteDraftsResult0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = deleteDraftsResult0.unDeletedIds;
        }
        return deleteDraftsResult0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof DeleteDraftsResult ? A.areEqual(this.unDeletedIds, ((DeleteDraftsResult)object0).unDeletedIds) : false;
    }

    public final List getUnDeletedIds() {
        return this.unDeletedIds;
    }

    @Override
    public int hashCode() {
        return this.unDeletedIds.hashCode();
    }

    public final void setUnDeletedIds(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.unDeletedIds = list0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "DeleteDraftsResult(unDeletedIds=" + this.unDeletedIds + ")";
    }
}

