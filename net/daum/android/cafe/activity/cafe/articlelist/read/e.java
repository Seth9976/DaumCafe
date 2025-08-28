package net.daum.android.cafe.activity.cafe.articlelist.read;

import androidx.lifecycle.D0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001A\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000B\u001A\u00020\u0003H\u0096\u0001J\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000B\u001A\u00020\u0003H\u0096A¢\u0006\u0002\u0010\u000EJ\u0019\u0010\u000F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2\u0006\u0010\u000B\u001A\u00020\u0003H\u0096\u0001J\u0016\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u000B\u001A\u00020\u0003H\u0096A¢\u0006\u0002\u0010\u000EJ \u0010\u0013\u001A\u00020\u00142\u0006\u0010\u000B\u001A\u00020\u00032\b\u0010\u0015\u001A\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010\u0016R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateViewModel;", "Landroidx/lifecycle/ViewModel;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "readUnreadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "<init>", "(Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;)V", "contains", "Lkotlinx/coroutines/flow/Flow;", "", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "", "insertReadPost", "", "insertReadPostAndComment", "", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class e extends D0 implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final d e;

    public e(d d0) {
        A.checkNotNullParameter(d0, "readUnreadDelegate");
        super();
        this.e = d0;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.e.contains(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.e.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.e.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.e.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.e.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }
}

