package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import java.util.List;
import kotlin.L;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.f;
import net.daum.android.cafe.v5.data.model.OtablePostCommentDTO;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class e0 implements a {
    public final int b;
    public final OtablePostJavascriptInterface c;
    public final String d;
    public final int e;

    public e0(OtablePostJavascriptInterface otablePostJavascriptInterface0, String s, int v, int v1) {
        this.b = v1;
        this.c = otablePostJavascriptInterface0;
        this.d = s;
        this.e = v;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.c.getSerializersModule();
            OtablePostCommentModel otablePostCommentModel0 = ((OtablePostCommentDTO)this.c.c.decodeFromString(OtablePostCommentDTO.Companion.serializer(), this.d)).toModel();
            OtablePostComment otablePostComment0 = (OtablePostComment)b.from$default(OtablePostComment.Companion, otablePostCommentModel0, null, 2, null);
            ((P)this.c.b).openCommentImage(otablePostComment0, this.e);
            return L.INSTANCE;
        }
        this.c.c.getSerializersModule();
        f f0 = new f(I0.INSTANCE);
        List list0 = (List)this.c.c.decodeFromString(f0, this.d);
        ((P)this.c.b).openArticleImage(list0, this.e);
        return L.INSTANCE;
    }
}

