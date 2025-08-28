package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.g;
import androidx.lifecycle.X;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.model.bookmark.DeletedRequestResult;
import net.daum.android.cafe.model.bookmark.ListBookmarksResult;

public final class y implements g {
    public final int b;
    public final BookmarkViewModel c;

    public y(BookmarkViewModel bookmarkViewModel0, int v) {
        this.b = v;
        this.c = bookmarkViewModel0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        List list0 = null;
        BookmarkViewModel bookmarkViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                NestedCafeException nestedCafeException0 = ((Throwable)object0) instanceof NestedCafeException ? ((NestedCafeException)(((Throwable)object0))) : null;
                if(nestedCafeException0 != null) {
                    list0 = nestedCafeException0.getInternalResultCode();
                }
                if(A.areEqual(list0, "31001")) {
                    bookmarkViewModel0.x.postValue(ActionFailure.MaxPined);
                    return;
                }
                ActionFailure.PinAddFailure.setThrowable(((Throwable)object0));
                bookmarkViewModel0.x.postValue(ActionFailure.PinAddFailure);
                return;
            }
            case 1: {
                X x0 = bookmarkViewModel0.D;
                List list1 = (List)x0.getValue();
                if(list1 != null) {
                    list0 = B.join(list1, ((ListBookmarksResult)object0).getBookmarks());
                }
                x0.postValue(list0);
                Integer integer0 = ((ListBookmarksResult)object0).getTotalCount();
                bookmarkViewModel0.E.postValue(integer0);
                bookmarkViewModel0.t.postValue(LoadingStatus.Idle);
                return;
            }
            case 2: {
                Throwable throwable0 = (Throwable)object0;
                bookmarkViewModel0.t.postValue(LoadingStatus.LoadMoreError);
                return;
            }
            case 3: {
                int v = ((DeletedRequestResult)object0).getDeleteCount();
                DeleteApiSuccess.RemoveAllInvalid.setDeletedCount(v);
                bookmarkViewModel0.w.postValue(DeleteApiSuccess.RemoveAllInvalid);
                BookmarkViewModel.loadInit$default(bookmarkViewModel0, null, 1, null);
                bookmarkViewModel0.changeListMode();
                return;
            }
            case 4: {
                ActionFailure.CleaningFailure.setThrowable(((Throwable)object0));
                bookmarkViewModel0.x.postValue(ActionFailure.CleaningFailure);
                return;
            }
            case 5: {
                ActionFailure.FailureDeleteSelected.setThrowable(((Throwable)object0));
                bookmarkViewModel0.x.postValue(ActionFailure.FailureDeleteSelected);
                return;
            }
            case 6: {
                bookmarkViewModel0.t.postValue(LoadingStatus.LoadInitError);
                ((Throwable)object0).printStackTrace();
                return;
            }
            default: {
                ActionFailure.PinRemoveFailure.setThrowable(((Throwable)object0));
                bookmarkViewModel0.x.postValue(ActionFailure.PinRemoveFailure);
            }
        }
    }
}

