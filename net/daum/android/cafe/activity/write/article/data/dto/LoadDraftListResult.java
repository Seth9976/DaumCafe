package net.daum.android.cafe.activity.write.article.data.dto;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000B\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R \u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/dto/LoadDraftListResult;", "Lnet/daum/android/cafe/model/RequestResult;", "drafts", "", "Lnet/daum/android/cafe/activity/write/article/data/dto/DraftEntry;", "<init>", "(Ljava/util/List;)V", "getDrafts", "()Ljava/util/List;", "setDrafts", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoadDraftListResult extends RequestResult {
    public static final int $stable = 8;
    private List drafts;

    public LoadDraftListResult(List list0) {
        A.checkNotNullParameter(list0, "drafts");
        super();
        this.drafts = list0;
    }

    public final List component1() {
        return this.drafts;
    }

    public final LoadDraftListResult copy(List list0) {
        A.checkNotNullParameter(list0, "drafts");
        return new LoadDraftListResult(list0);
    }

    public static LoadDraftListResult copy$default(LoadDraftListResult loadDraftListResult0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = loadDraftListResult0.drafts;
        }
        return loadDraftListResult0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof LoadDraftListResult ? A.areEqual(this.drafts, ((LoadDraftListResult)object0).drafts) : false;
    }

    public final List getDrafts() {
        return this.drafts;
    }

    @Override
    public int hashCode() {
        return this.drafts.hashCode();
    }

    public final void setDrafts(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.drafts = list0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "LoadDraftListResult(drafts=" + this.drafts + ")";
    }
}

