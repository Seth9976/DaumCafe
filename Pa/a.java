package pa;

import Ea.d;
import Ib.D2;
import Qb.m;
import android.content.Context;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup.LayoutParams;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.text.DecimalFormat;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.j;
import net.daum.android.cafe.util.z;
import qa.i;

public final class a extends ConstraintLayout {
    public static final int $stable = 8;
    public final D2 b;

    public a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 0, 14, null);
    }

    public a(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 0, 12, null);
    }

    public a(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, v, 0, 8, null);
    }

    public a(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        D2 d20 = D2.inflate(LayoutInflater.from(context0), this, true);
        d20.thumbnailLayout.setClipToOutline(true);
        A.checkNotNullExpressionValue(d20, "apply(...)");
        this.b = d20;
    }

    public a(Context context0, AttributeSet attributeSet0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(context0, attributeSet0, v, v1);
    }

    public final void bind(i i0) {
        A.checkNotNullParameter(i0, "item");
        this.setThumbnailImage(i0.getThumbnail());
        this.setTitle(i0.getTitle());
        this.setCafeName(i0.getCafeName());
        this.setCommentCount(i0.getCommentCount());
    }

    public final void initViewBy(boolean z) {
        D2 d20 = this.b;
        TextView textView0 = d20.cafeNameText;
        A.checkNotNullExpressionValue(textView0, "cafeNameText");
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = textView0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        viewGroup$LayoutParams0.width = z ? -2 : 0;
        textView0.setLayoutParams(viewGroup$LayoutParams0);
        int v = z ? this.getContext().getResources().getDimensionPixelSize(R0.subscribe_popular_item_cafe_name_max_width) : 0x7FFFFFFF;
        d20.cafeNameText.setMaxWidth(v);
        ViewKt.setVisibleOrGone(d20.commentCountDot, z);
        ViewKt.setVisibleOrGone(d20.commentCountText, z);
    }

    private final void setCafeName(String s) {
        this.b.cafeNameText.setText(s);
        String s1 = this.getContext().getString(Z0.acc_cafe_name);
        this.b.cafeNameText.setContentDescription(s1 + "," + s);
    }

    private final void setCommentCount(int v) {
        D2 d20 = this.b;
        A.checkNotNullExpressionValue(d20.commentCountText, "commentCountText");
        if(d20.commentCountText.getVisibility() == 0) {
            Spanned spanned0 = z.getTemplateMessage(this.getContext(), Z0.subscribe_content_comment, new String[]{new DecimalFormat("#,###").format(v)});
            d20.commentCountText.setText(spanned0);
        }
    }

    private final void setThumbnailImage(String s) {
        D2 d20 = this.b;
        ViewKt.setVisible(d20.thumbnailPlaceholder);
        String s1 = c.convertImageSize(s, new j(150, 0));
        if(s1 != null && s1.length() != 0) {
            A.checkNotNullExpressionValue(d20.thumbnailImage, "thumbnailImage");
            Qb.z z0 = new Qb.z().centerCrop();
            d d0 = new d(this, 11);
            m.loadImage$default(d20.thumbnailImage, s1, z0, d0, null, null, 24, null);
        }
    }

    private final void setTitle(String s) {
        this.b.titleText.setText(s);
    }
}

