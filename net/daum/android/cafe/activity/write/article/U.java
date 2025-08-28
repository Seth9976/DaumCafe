package net.daum.android.cafe.activity.write.article;

import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.Mode;
import net.daum.android.cafe.v5.presentation.base.i;
import wb.a;
import wb.b;

public final class u implements ToolbarOverlayMenuClickedListener {
    public final CafeWriteArticleActivity a;
    public final b b;

    public u(CafeWriteArticleActivity cafeWriteArticleActivity0, b b0) {
        super();
        this.a = cafeWriteArticleActivity0;
        this.b = b0;
    }

    public void onOverlayMenuClicked(ColorType colorType0) {
        A.checkNotNullParameter(colorType0, "item");
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.a;
        cafeWriteArticleActivity0.l().setSubjectColor(colorType0);
        this.b.dismiss();
        cafeWriteArticleActivity0.o(false);
        Mode mode0 = (Mode)((i)cafeWriteArticleActivity0.l().getEditMode()).getValue();
        if(Mode.Companion.isNotEditable(mode0)) {
            a.hideSoftInput(cafeWriteArticleActivity0);
        }
    }

    @Override  // com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlayMenuClickedListener
    public void onOverlayMenuClicked(Object object0) {
        this.onOverlayMenuClicked(((ColorType)object0));
    }
}

