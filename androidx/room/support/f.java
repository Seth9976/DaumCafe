package androidx.room.support;

import C1.d;
import U7.l;
import bd.a;
import java.util.List;
import kotlin.L;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.ArticleViewUiState;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;
import net.daum.android.cafe.v5.presentation.screen.drawer.E;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.G;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.C;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.TableExploreFloatingButtonType;
import net.daum.android.cafe.v5.presentation.screen.ocafe.t;

public final class f implements l {
    public final int b;
    public final boolean c;

    public f(boolean z, int v) {
        this.b = v;
        this.c = z;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        boolean z = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((d)object0), "db");
                ((d)object0).setForeignKeyConstraintsEnabled(z);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Articles)object0), "it");
                if(!z) {
                    List list0 = ((Articles)object0).getArticle();
                    A.checkNotNullExpressionValue(list0, "getArticle(...)");
                    n0.removeAll(list0, new a(3));
                }
                ((Articles)object0).trimFolderNames();
                return (Articles)object0;
            }
            case 2: {
                A.checkNotNullParameter(((ArticleViewUiState)object0), "$this$setState");
                return ArticleViewUiState.copy$default(((ArticleViewUiState)object0), null, null, null, null, null, this.c, false, 0x5F, null);
            }
            case 3: {
                A.checkNotNullParameter(((E)object0), "$this$setState");
                return E.copy$default(((E)object0), null, null, this.c, 3, null);
            }
            case 4: {
                A.checkNotNullParameter(((t)object0), "$this$setState");
                return t.copy$default(((t)object0), null, null, false, null, null, this.c, null, false, null, 0, null, 0x7DF, null);
            }
            case 5: {
                A.checkNotNullParameter(((G)object0), "$this$setState");
                return G.copy$default(((G)object0), null, OtableCreateDraft.copy$default(((G)object0).getDraft(), null, null, null, null, null, this.c, null, null, 0xDF, null), null, 5, null);
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$setState");
                return z ? C.copy$default(((C)object0), null, null, null, TableExploreFloatingButtonType.ScrollTop, false, 7, null) : C.copy$default(((C)object0), null, null, null, TableExploreFloatingButtonType.CreateTable, false, 7, null);
            }
        }
    }
}

