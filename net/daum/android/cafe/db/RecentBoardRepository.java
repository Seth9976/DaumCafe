package net.daum.android.cafe.db;

import A7.g;
import Ab.r;
import Bd.d;
import Pa.e;
import U7.l;
import Vc.m0;
import com.airbnb.lottie.q;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.legacy.SavedBoard;
import v7.N;
import y7.c;

public final class RecentBoardRepository {
    public static final int $stable;
    public static final j Companion;

    static {
        RecentBoardRepository.Companion = new j(null);
    }

    public RecentBoardRepository() {
        super();
    }

    public final void addRecentBoard(SavedBoard savedBoard0, g g0) {
        A.checkNotNullParameter(savedBoard0, "item");
        A.checkNotNullParameter(g0, "onComplete");
        N.fromCallable(new r(savedBoard0, 10)).subscribeOn(G7.j.io()).observeOn(c.mainThread()).subscribe(new e(new l() {
            {
                super(1, object0, g.class, "accept", "accept(Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0));
                return L.INSTANCE;
            }

            public final void invoke(Boolean boolean0) {
                ((g)this.receiver).accept(boolean0);
            }
        }, 20), new d(new o(3), 9));
    }

    public final void getRecentBoardList(String s, l l0, l l1) {
        A.checkNotNullParameter(s, "grpcode");
        A.checkNotNullParameter(l0, "onSuccess");
        A.checkNotNullParameter(l1, "onError");
        N.fromCallable(new q(LoginFacade.INSTANCE.getUserId(), s, 1)).subscribeOn(G7.j.io()).observeOn(c.mainThread()).subscribe(new C9.g(new net.daum.android.cafe.activity.setting.keyword.j(1, l0, l1), 27), new C9.g(new m0(l1, 8), 28));
    }
}

