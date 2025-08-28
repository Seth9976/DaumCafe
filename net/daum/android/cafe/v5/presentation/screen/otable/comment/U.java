package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.activity.photo.G;
import net.daum.android.cafe.g;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableAttach;

public final class u implements a {
    public final int b;
    public final OtableCommentWriterViewDelegator c;

    public u(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0, int v) {
        this.b = v;
        this.c = otableCommentWriterViewDelegator0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.e.showKeyboard(false);
            return L.INSTANCE;
        }
        return ((g)this.c.getPickPhotoProcessorFactory()).create(new G(new TableAttach(this.c.f), this.c.b));
    }
}

