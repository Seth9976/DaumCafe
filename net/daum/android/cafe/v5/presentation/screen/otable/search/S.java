package net.daum.android.cafe.v5.presentation.screen.otable.search;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.h;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.CommentsInTable;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u0004:\u0001\u001FB-\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\b\u0001\u0010\t\u001A\u00020\n\u0012\b\b\u0001\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\u0006\u0010\u0013\u001A\u00020\u0014J\u0018\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0002J\u0006\u0010\u0019\u001A\u00020\u0014J\u000E\u0010\u001A\u001A\u00020\u00142\u0006\u0010\u001B\u001A\u00020\u001CJ(\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0002R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u000E\u0010\t\u001A\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchCommentsResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchCommentUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateStoreFlow;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "searchOtableCommentsUseCase", "Lnet/daum/android/cafe/activity/search/result/post/SearchOtableCommentsUseCase;", "tableId", "", "keyword", "", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/search/result/post/SearchOtableCommentsUseCase;JLjava/lang/String;)V", "getHandle", "()Landroidx/lifecycle/SavedStateHandle;", "getSearchOtableCommentsUseCase", "()Lnet/daum/android/cafe/activity/search/result/post/SearchOtableCommentsUseCase;", "searchComments", "", "page", "", "filter", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafeCommentSearchFilter;", "moreComments", "setSearchSortOrder", "order", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafeCommentSearchFilter$SortOrder;", "toRequestModel", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$CommentsInTable;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class s extends CafeStateViewModel {
    public static final int $stable = 8;
    public final r0 r;
    public final h s;
    public final long t;

    public s(r0 r00, h h0, long v, String s) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(h0, "searchOtableCommentsUseCase");
        A.checkNotNullParameter(s, "keyword");
        super(new j(s, 0, null, 0, null, null, 62, null));
        this.r = r00;
        this.s = h0;
        this.t = v;
    }

    public static final long access$getTableId$p(s s0) {
        return s0.t;
    }

    public static final CommentsInTable access$toRequestModel(s s0, String s1, long v, int v1, f f0) {
        s0.getClass();
        return new CommentsInTable(s1, v1, f0.getSortOrder().toRequest(), v);
    }

    public final r0 getHandle() {
        return this.r;
    }

    public final h getSearchOtableCommentsUseCase() {
        return this.s;
    }

    public final void moreComments() {
        this.withState(new n(this, 0));
    }

    public final void searchComments() {
        this.withState(new n(this, 1));
    }

    public final void setSearchSortOrder(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "order");
        this.withState(new o(this, ocafeCommentSearchFilter$SortOrder0, 0));
    }
}

