package pa;

import Ea.d;
import Ib.A2;
import Qb.m;
import Qb.z;
import android.text.Spanned;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import java.text.DecimalFormat;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ThumbnailType;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.K;
import qa.g;

public final class u extends z1 {
    public static final int $stable;
    public static final o Companion;
    public final A2 b;
    public final p c;
    public final String[] d;

    static {
        u.Companion = new o(null);
        u.$stable = 8;
    }

    public u(A2 a20, p p0) {
        A.checkNotNullParameter(a20, "binding");
        A.checkNotNullParameter(p0, "onClickListener");
        super(a20.getRoot());
        this.b = a20;
        this.c = p0;
        String[] arr_s = this.itemView.getContext().getResources().getStringArray(P0.subscribe_type);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        this.d = arr_s;
    }

    public static final p access$getOnClickListener$p(u u0) {
        return u0.c;
    }

    public final void bind(g g0, int v) {
        int v3;
        String s5;
        CharSequence charSequence0;
        String s3;
        String s2;
        A.checkNotNullParameter(g0, "feedItem");
        String s = g0.getType().isFriend() ? g0.getUserProfileImage() : g0.getCafeProfileImage();
        int v1 = s.length();
        A2 a20 = this.b;
        if(v1 > 0) {
            String s1 = c.convertImageSize(s, new net.daum.android.cafe.image.g(100, 100));
            A.checkNotNullExpressionValue(a20.profileImage, "profileImage");
            z z0 = z.Companion.getProfileCircleIcon();
            m.loadImage$default(a20.profileImage, s1, z0, null, null, null, 28, null);
        }
        else {
            a20.profileImage.setImageResource(S0.img_default_98_cafe_circle);
        }
        a20.cafeNameText.setText(g0.getCafeName());
        TextView textView0 = a20.typeText;
        if(!g0.getType().isKeyword() || g0.getKeyword().length() <= 0) {
            s2 = !g0.getType().isBoard() || g0.getBoardName().length() <= 0 ? this.d[g0.getType().ordinal()] : net.daum.android.cafe.util.z.replaceFullSpaceToHalfSpace(g0.getBoardName());
            A.checkNotNull(s2);
        }
        else {
            s2 = g0.getKeyword();
        }
        textView0.setText(s2);
        ViewKt.setVisibleOrInVisible(a20.nickNameText, g0.isValid());
        ViewKt.setVisibleOrGone(a20.nickNameDot, g0.isValid());
        TextView textView1 = a20.nickNameText;
        if(g0.isAnonymous()) {
            s3 = this.itemView.getContext().getString(Z0.ArticleItem_text_anonymous);
            A.checkNotNull(s3);
        }
        else {
            s3 = g0.getNickName();
        }
        textView1.setText(s3);
        String s4 = K.formatTimeline(this.itemView.getContext(), K.parse(g0.getRegdttm()));
        a20.dateText.setText(s4);
        Spanned spanned0 = net.daum.android.cafe.util.z.getTemplateMessage(this.itemView.getContext(), Z0.subscribe_content_comment, new String[]{new DecimalFormat("#,###").format(g0.getCommentCount())});
        a20.commentText.setText(spanned0);
        TextView textView2 = a20.titleText;
        if(g0.isValid()) {
            charSequence0 = g0.getTitle();
        }
        else {
            charSequence0 = new E().appendVerticalCenteredIcon(this.itemView.getContext(), S0.ic_24_trash).append(g0.getTitle()).build();
            A.checkNotNullExpressionValue(charSequence0, "build(...)");
        }
        textView2.setText(charSequence0);
        a20.titleText.setEnabled(g0.isValid());
        TextView textView3 = a20.contentText;
        if(g0.isValid()) {
            s5 = g0.getContent();
            if(s5.length() <= 0) {
                s5 = this.itemView.getContext().getString(Z0.subscribe_content_default);
                A.checkNotNullExpressionValue(s5, "getString(...)");
            }
        }
        else {
            s5 = this.itemView.getContext().getString(Z0.subscribe_content_deleted);
            A.checkNotNullExpressionValue(s5, "getString(...)");
        }
        textView3.setText(s5);
        a20.contentText.setEnabled(g0.isValid());
        String s6 = g0.getThumbnail();
        boolean z1 = g0.isValid() && s6.length() > 0;
        a20.contentText.setMaxLines((z1 ? 2 : 4));
        ViewKt.setVisibleOrGone(a20.thumbnailLayout, z1);
        if(z1) {
            ThumbnailType thumbnailType0 = g0.getThumbnailType();
            int v2 = g0.getAddFileCount();
            ViewKt.setVisible(a20.thumbnailPlaceholder);
            String s7 = c.convertImageSize(s6, new net.daum.android.cafe.image.g(480, 0xF0));
            A.checkNotNullExpressionValue(a20.thumbnailImage, "thumbnailImage");
            d d0 = new d(this, 12);
            m.loadImage$default(a20.thumbnailImage, s7, null, d0, null, null, 26, null);
            ImageView imageView0 = a20.thumbnailTypeImage;
            switch(q.$EnumSwitchMapping$0[thumbnailType0.ordinal()]) {
                case 1: {
                    v3 = S0.ico_56_gif;
                    break;
                }
                case 2: {
                    v3 = S0.ico_56_play_c;
                    break;
                }
                default: {
                    v3 = 0x106000D;
                }
            }
            imageView0.setImageResource(v3);
            boolean z2 = thumbnailType0.isGifOrVideo();
            ViewKt.setVisibleOrGone(a20.thumbnailTypeImage, z2);
            a20.addFileCountText.setText(String.valueOf(v2));
            ViewKt.setVisibleOrGone(a20.addFileCountText, v2 > 1);
        }
        int v4 = D.dp2px((v == 0 ? 16 : 24));
        int v5 = z1 ? 0 : D.dp2px(24);
        this.itemView.setPadding(0, v4, 0, v5);
        if(g0.isValid()) {
            if(g0.getType().isFriend()) {
                a20.profileImage.setOnClickListener(null);
                a20.profileImage.setClickable(false);
            }
            else {
                a20.profileImage.setClickable(true);
                pa.m m0 = new pa.m(this, g0, 0);
                a20.profileImage.setOnClickListener(m0);
            }
            pa.m m1 = new pa.m(this, g0, 1);
            a20.cafeNameText.setOnClickListener(m1);
            pa.m m2 = new pa.m(g0, this, 2);
            a20.typeText.setOnClickListener(m2);
        }
        else {
            a20.profileImage.setClickable(false);
            a20.cafeNameText.setClickable(false);
            a20.typeText.setClickable(false);
            a20.nickNameText.setClickable(false);
        }
        pa.m m3 = new pa.m(g0, this, 3);
        a20.moreImage.setOnClickListener(m3);
        pa.m m4 = new pa.m(g0, this, 4);
        this.itemView.setOnClickListener(m4);
    }
}

