package la;

import Ib.I1;
import Qb.m;
import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import com.daimajia.swipe.SwipeLayout.DragEdge;
import com.daimajia.swipe.SwipeLayout.ShowMode;
import ka.e;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.bookmark.Mode;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.bookmark.Bookmark;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.z;

public final class c extends z1 {
    public static final int $stable = 8;
    public final I1 b;
    public final e c;

    public c(I1 i10, int v, e e0) {
        A.checkNotNullParameter(i10, "binding");
        A.checkNotNullParameter(e0, "itemClickListener");
        super(i10.getRoot());
        this.b = i10;
        this.c = e0;
        i10.itemMyBookmarkTextTags.setViewEllipsizeWidth(v);
        i10.itemMyBookmarkSwipeLayout.setSwipeEnabled(false);
        i10.itemMyBookmarkSwipeLayout.setShowMode(ShowMode.PullOut);
        i10.itemMyBookmarkSwipeLayout.addDrag(DragEdge.Left, i10.bottomWrapper);
    }

    public final void bind(Bookmark bookmark0, String s, Mode mode0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(bookmark0, "item");
        A.checkNotNullParameter(s, "filteredTag");
        A.checkNotNullParameter(mode0, "mode");
        I1 i10 = this.b;
        TextView textView0 = i10.itemBookmarkTitle;
        E e0 = new E();
        if(z2) {
            Context context0 = this.itemView.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            e0.appendVerticalCenteredIcon(context0, S0.ic_24_pin_on);
        }
        if(bookmark0.isDeleted()) {
            Context context1 = this.itemView.getContext();
            A.checkNotNullExpressionValue(context1, "getContext(...)");
            e0.appendVerticalCenteredIcon(context1, S0.ic_24_trash);
            String s1 = bookmark0.getTitle();
            A.checkNotNullExpressionValue(s1, "getTitle(...)");
            e0.append(U.fromHtml$default(s1, null, 1, null).toString());
        }
        else {
            String s2 = bookmark0.getTitle();
            A.checkNotNullExpressionValue(s2, "getTitle(...)");
            e0.append(U.fromHtml$default(s2, null, 1, null));
        }
        textView0.setText(e0.build());
        i10.itemBookmarkWriterName.setText(bookmark0.getNickname());
        String s3 = K.defaultMobileDate(K.parse(bookmark0.getRegDttm()));
        i10.itemBookmarkWritingTime.setText(s3);
        i10.itemBookmarkCafeName.setText(bookmark0.getCafeName());
        int v = 0;
        ViewKt.setVisibleOrGone(i10.itemBookmarkChcekbox, mode0 == Mode.Edit);
        i10.itemBookmarkChcekbox.setChecked(z);
        i10.itemBookmarkChcekbox.setEnabled(z1);
        ViewKt.setVisibleOrGone(i10.itemBookmarkBtnMore, mode0 == Mode.List);
        ViewKt.setVisibleOrGone(i10.itemBookmarkMarginMore, mode0 == Mode.List);
        i10.itemBookmarkBtnPinStateIcon.setBackgroundResource((z2 ? S0.ico_48_bookmark_pin_on : S0.ico_48_bookmark_pin));
        int v1 = z2 ? Z0.bookmark_pin_off : Z0.bookmark_pin_on;
        Context context2 = this.itemView.getContext();
        A.checkNotNullExpressionValue(context2, "getContext(...)");
        String s4 = context2.getString(v1);
        A.checkNotNullExpressionValue(s4, "getString(...)");
        i10.itemBookmarkBtnPinStateText.setText(s4);
        i10.itemBookmarkTitle.setEnabled(!bookmark0.isDeleted());
        i10.itemBookmarkWritingTime.setEnabled(!bookmark0.isDeleted());
        i10.itemBookmarkWriterName.setEnabled(!bookmark0.isDeleted());
        i10.itemBookmarkCafeName.setEnabled(!bookmark0.isDeleted());
        i10.itemMyBookmarkTextTags.setVisibility((bookmark0.getTags() == null || bookmark0.getTags().size() == 0 ? 8 : 0));
        i10.itemMyBookmarkTextTags.setTagsList(bookmark0.getTags(), s);
        String s5 = bookmark0.getThumbnail();
        boolean z3 = bookmark0.isDeleted();
        boolean z4 = z.isNotEmpty(s5);
        ImageView imageView0 = i10.itemMyBookmarkImageThumbnail;
        if(!z4) {
            v = 8;
        }
        imageView0.setVisibility(v);
        if(z4) {
            if(z3) {
                i10.itemMyBookmarkImageThumbnail.setImageResource(S0.img_placeholder_cafe_112);
            }
            else {
                A.checkNotNullExpressionValue(i10.itemMyBookmarkImageThumbnail, "itemMyBookmarkImageThumbnail");
                String s6 = net.daum.android.cafe.image.c.convertImageSize(s5, new g(150, 150));
                Qb.z z5 = Qb.z.Companion.getArticleThumbnail();
                m.loadBitmap$default(i10.itemMyBookmarkImageThumbnail, s6, z5, null, null, 12, null);
            }
        }
        a a0 = new a(this, 0);
        i10.itemBookmarkChcekbox.setOnClickListener(a0);
        A.checkNotNullExpressionValue(i10.itemMyBookmarkLayoutPin, "itemMyBookmarkLayoutPin");
        b b0 = new b(this, 0);
        ViewKt.onClick$default(i10.itemMyBookmarkLayoutPin, 0L, 0, false, false, false, b0, 0x1F, null);
        A.checkNotNullExpressionValue(i10.itemMyBookmarkButtonEditTag, "itemMyBookmarkButtonEditTag");
        b b1 = new b(this, 1);
        ViewKt.onClick$default(i10.itemMyBookmarkButtonEditTag, 0L, 0, false, false, false, b1, 0x1F, null);
        A.checkNotNullExpressionValue(i10.itemMyBookmarkLayoutRemove, "itemMyBookmarkLayoutRemove");
        b b2 = new b(this, 2);
        ViewKt.onClick$default(i10.itemMyBookmarkLayoutRemove, 0L, 0, false, false, false, b2, 0x1F, null);
        a a1 = new a(this, 1);
        i10.itemBookmarkBtnMore.setOnClickListener(a1);
        A.checkNotNullExpressionValue(i10.itemMyBookmarkLayoutArticleInfo, "itemMyBookmarkLayoutArticleInfo");
        b b3 = new b(this, 3);
        ViewKt.onClick$default(i10.itemMyBookmarkLayoutArticleInfo, 0L, 0, false, false, true, b3, 15, null);
        D9.b b4 = new D9.b(this, 4);
        i10.itemMyBookmarkLayoutArticleInfo.setOnLongClickListener(b4);
    }

    public final I1 getBinding() {
        return this.b;
    }
}

