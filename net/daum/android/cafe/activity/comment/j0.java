package net.daum.android.cafe.activity.comment;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;

public final class j0 extends k0 {
    public static final int $stable = 8;
    public final Article a;
    public final Board b;
    public final Member c;
    public final boolean d;

    public j0(Article article0, Board board0, Member member0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        super(null);
        this.a = article0;
        this.b = board0;
        this.c = member0;
        this.d = z;
    }

    public final Article component1() {
        return this.a;
    }

    public final Board component2() {
        return this.b;
    }

    public final Member component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final j0 copy(Article article0, Board board0, Member member0, boolean z) {
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        return new j0(article0, board0, member0, z);
    }

    public static j0 copy$default(j0 j00, Article article0, Board board0, Member member0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            article0 = j00.a;
        }
        if((v & 2) != 0) {
            board0 = j00.b;
        }
        if((v & 4) != 0) {
            member0 = j00.c;
        }
        if((v & 8) != 0) {
            z = j00.d;
        }
        return j00.copy(article0, board0, member0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j0)) {
            return false;
        }
        if(!A.areEqual(this.a, ((j0)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((j0)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((j0)object0).c) ? this.d == ((j0)object0).d : false;
    }

    public final Article getArticle() {
        return this.a;
    }

    public final Board getBoard() {
        return this.b;
    }

    public final Member getMember() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    public final boolean isPopularArticle() {
        return this.d;
    }

    @Override
    public String toString() {
        return "UpdateArticleInfo(article=" + this.a + ", board=" + this.b + ", member=" + this.c + ", isPopularArticle=" + this.d + ")";
    }
}

