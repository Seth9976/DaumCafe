package net.daum.android.cafe.external.tiara;

import com.kakao.tiara.data.Meta.Builder;
import com.kakao.tiara.data.Meta;
import java.util.Map;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;

public final class u {
    public static final int $stable;
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void click(Board board0, Page page0, Layer layer0) {
        A.checkNotNullParameter(page0, "page");
        A.checkNotNullParameter(layer0, "layer");
        t.click$default(Section.Companion.getSectionByBoard(board0), page0, layer0, null, null, null, 56, null);
    }

    public static final void pageViewWithQuery(Section section0, Page page0, Article article0) {
        Map map0;
        A.checkNotNullParameter(section0, "section");
        A.checkNotNullParameter(page0, "page");
        Meta meta0 = null;
        String s = "";
        if(article0 == null) {
            map0 = null;
        }
        else {
            u.INSTANCE.getClass();
            String s1 = article0.getGrpcode();
            map0 = new c((s1 == null ? "" : s1), null, article0.getFldid(), article0.getDataidToString(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFF2, null).toMap();
        }
        if(article0 != null) {
            u.INSTANCE.getClass();
            String s2 = article0.getGrpcode();
            if(s2 != null) {
                s = s2;
            }
            meta0 = new Builder().id(s + "_" + article0.getFldid() + "_" + article0.getDataid()).name(article0.getPlainTextOfName()).authorId(article0.getUserid()).author(article0.getUsername()).build();
            A.checkNotNullExpressionValue(meta0, "build(...)");
        }
        t.pageViewWithQuery(section0, page0, map0, meta0);
    }
}

