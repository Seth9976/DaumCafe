package net.daum.android.cafe.activity.image;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.util.X;

public final class g {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public g(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        Intent intent0 = new Intent(context0, ImageViewerActivity.class);
        intent0.setFlags(0x20000000);
        this.b = intent0;
    }

    public final Intent build() {
        return this.b;
    }

    public final g comments(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "comments");
        String s = X.INSTANCE.put(arrayList0);
        this.b.putExtra("COMMENT_LIST_KEY", s);
        return this;
    }

    public final g currentIndex(int v) {
        this.b.putExtra("CURRENT_INDEX", v);
        return this;
    }

    public final g dataId(String s) {
        A.checkNotNullParameter(s, "dataId");
        this.b.putExtra("DATAID", s);
        return this;
    }

    public final g flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final g fldId(String s) {
        A.checkNotNullParameter(s, "fldId");
        this.b.putExtra("FLDID", s);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final g grpCode(String s) {
        A.checkNotNullParameter(s, "grpCode");
        this.b.putExtra("GRPCODE", s);
        return this;
    }

    public final g imageItems(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "imageItems");
        String s = X.INSTANCE.put(arrayList0);
        this.b.putExtra("IMAGE_ITEM_LIST_KEY", s);
        return this;
    }

    public final g isCopyEnabled(boolean z) {
        this.b.putExtra("IS_COPY_ENABLED", z);
        return this;
    }

    public final g isFromComment(boolean z) {
        this.b.putExtra("IS_FROM_COMMENT", z);
        return this;
    }

    public final g mode(Mode imageViewerActivity$Mode0) {
        A.checkNotNullParameter(imageViewerActivity$Mode0, "mode");
        this.b.putExtra("MODE", imageViewerActivity$Mode0);
        return this;
    }

    public final g postId(String s) {
        A.checkNotNullParameter(s, "postId");
        this.b.putExtra("POSTID", s);
        return this;
    }

    public final g selectedComment(Comment comment0) {
        this.b.putExtra("SELECTED_COMMENT", comment0);
        return this;
    }

    public final g showDownloadButton(boolean z) {
        this.b.putExtra("SHOW_DOWNLOAD_BUTTON", z);
        return this;
    }

    public final void start() {
        this.a.startActivity(this.b);
    }

    public final void startForResult(int v) {
        Context context0 = this.a;
        Intent intent0 = this.b;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }

    public final g tableId(long v) {
        this.b.putExtra("TABLEID", v);
        return this;
    }
}

