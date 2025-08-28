package net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter;

import Z7.B;
import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.image.ImageViewerActivity.Mode;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class f implements View.OnClickListener {
    public final OtableCommentPhotoLayout b;
    public final ArrayList c;
    public final int d;
    public final long e;
    public final String f;

    public f(OtableCommentPhotoLayout otableCommentPhotoLayout0, ArrayList arrayList0, int v, long v1, String s) {
        super();
        this.b = otableCommentPhotoLayout0;
        this.c = arrayList0;
        this.d = v;
        this.e = v1;
        this.f = s;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        Context context0 = this.b.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        ImageViewerActivity.Companion.intent(context0).mode(Mode.TABLE_COMMENTS).imageItems(this.c).currentIndex(B.coerceIn(this.d, 0, this.c.size() - 1)).isCopyEnabled(true).tableId(this.e).postId(this.f).start();
        t.click$default(Section.table, Page.comment_view, Layer.comment_image, null, null, null, 56, null);
    }
}

