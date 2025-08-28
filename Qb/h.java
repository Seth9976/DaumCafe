package qb;

import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.model.Article;

public abstract class h {
    public static final int $stable;
    public static final d Companion;
    public final Article a;

    static {
        h.Companion = new d(null);
        h.$stable = 8;
    }

    public h(Article article0, s s0) {
        super();
        this.a = article0;
    }

    public final Map a() {
        return G0.mapOf(new Pair[]{t.to("action", this.getAction()), t.to("grpcode", this.getArticle().getCafeInfo().getGrpcode()), t.to("fldid", this.getArticle().getFldid()), t.to("dataid", String.valueOf(this.getArticle().getDataid()))});
    }

    public abstract String createPermalink();

    public abstract String getAction();

    public Article getArticle() {
        return this.a;
    }

    public Map schemeParams() {
        return this.a();
    }
}

