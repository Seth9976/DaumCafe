package qb;

import androidx.compose.animation.j0;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.z;

public final class g extends h {
    public static final int $stable = 8;
    public final Article b;
    public final String c;
    public final String d;
    public final String e;

    public g(Article article0, String s, String s1) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        super(article0, null);
        this.b = article0;
        this.c = s;
        this.d = s1;
        this.e = "popular";
    }

    public final Article component1() {
        return this.b;
    }

    public final String component2() {
        return this.c;
    }

    public final String component3() {
        return this.d;
    }

    public final g copy(Article article0, String s, String s1) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        return new g(article0, s, s1);
    }

    public static g copy$default(g g0, Article article0, String s, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = g0.b;
        }
        if((v & 2) != 0) {
            s = g0.c;
        }
        if((v & 4) != 0) {
            s1 = g0.d;
        }
        return g0.copy(article0, s, s1);
    }

    @Override  // qb.h
    public String createPermalink() {
        String s = z.createPermalink(this.getArticle(), "popular");
        A.checkNotNullExpressionValue(s, "createPermalink(...)");
        return s;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return false;
        }
        if(!A.areEqual(this.b, ((g)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((g)object0).c) ? A.areEqual(this.d, ((g)object0).d) : false;
    }

    @Override  // qb.h
    public String getAction() {
        return this.e;
    }

    @Override  // qb.h
    public Article getArticle() {
        return this.b;
    }

    public final String getCategoryId() {
        return this.d;
    }

    public final String getCategoryType() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + j0.e(this.b.hashCode() * 0x1F, 0x1F, this.c);
    }

    @Override  // qb.h
    public Map schemeParams() {
        return G0.plus(this.a(), G0.mapOf(new Pair[]{t.to("categorytype", this.c), t.to("categoryid", this.d)}));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Popular(article=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", categoryType=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", categoryId=");
        return j0.r(stringBuilder0, this.d, ")");
    }
}

