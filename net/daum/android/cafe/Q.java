package net.daum.android.cafe;

import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.v5.di.l0;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.A;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.B;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.C;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterView;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentWriterViewDelegator;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableWriteCommentViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.x;

public final class q implements A {
    public final r a;

    public q(r r0) {
        super();
        this.a = r0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.A
    public OtableCommentWriterViewDelegator create(x x0, OtableCommentWriterView otableCommentWriterView0, OtableWriteCommentViewModel otableWriteCommentViewModel0, long v) {
        OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0 = B.newInstance(l0.provideCafeNewBaseFragment(this.a.a.a), otableWriteCommentViewModel0, x0, otableCommentWriterView0, v);
        C.injectPickPhotoProcessorFactory(otableCommentWriterViewDelegator0, ((t)this.a.a.d.t.get()));
        return otableCommentWriterViewDelegator0;
    }
}

