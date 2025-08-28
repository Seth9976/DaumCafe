package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import X7.e;
import kotlin.jvm.internal.A;
import kotlin.reflect.z;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class s extends e {
    public final OtableCommentWriterView b;

    public s(Object object0, OtableCommentWriterView otableCommentWriterView0) {
        this.b = otableCommentWriterView0;
        super(object0);
    }

    @Override  // X7.e
    public final void afterChange(z z0, Object object0, Object object1) {
        A.checkNotNullParameter(z0, "property");
        OtablePostComment otablePostComment0 = (OtablePostComment)object1;
        OtablePostComment otablePostComment1 = (OtablePostComment)object0;
        this.b.g();
    }
}

