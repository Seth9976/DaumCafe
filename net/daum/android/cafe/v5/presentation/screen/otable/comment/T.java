package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Fd.d;
import X7.e;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class t extends e {
    public final OtableCommentWriterView b;

    public t(Object object0, OtableCommentWriterView otableCommentWriterView0) {
        this.b = otableCommentWriterView0;
        super(object0);
    }

    @Override  // X7.e
    public final void afterChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        OtablePostComment otablePostComment0 = (OtablePostComment)object0;
        OtableCommentWriterView otableCommentWriterView0 = this.b;
        d d0 = null;
        otableCommentWriterView0.getBinding().commentWriterEditContent.setText((((OtablePostComment)object1) == null ? null : ((OtablePostComment)object1).getContent()));
        if(((OtablePostComment)object1) != null) {
            List list0 = ((OtablePostComment)object1).getAttachments();
            if(list0 != null) {
                d d1 = otableCommentWriterView0.d;
                if(d1 == null) {
                    A.throwUninitializedPropertyAccessException("attachLayout");
                }
                else {
                    d0 = d1;
                }
                d0.restoreFromOtableAttachments(list0);
            }
        }
        otableCommentWriterView0.g();
    }
}

