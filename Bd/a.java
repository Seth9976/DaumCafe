package bd;

import U7.l;
import androidx.activity.G;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.ui.semantics.w;
import androidx.lifecycle.G0;
import com.kakao.kphotopicker.PhotoPickerConfig;
import java.util.List;
import kotlin.L;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.sequences.t;
import n1.c;
import net.daum.android.cafe.F;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.activity.popular.table.PopularTableItemListScreenKt;
import net.daum.android.cafe.activity.setting.history.article.j;
import net.daum.android.cafe.activity.setting.history.article.k;
import net.daum.android.cafe.external.retrofit.x;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Comments;

public final class a implements l {
    public final int b;

    public a(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = 0;
        switch(this.b) {
            case 0: {
                ((Long)object0).longValue();
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((w)object0), "$this$semantics");
                return L.INSTANCE;
            }
            case 2: {
                return Boolean.valueOf(((Article)object0).getNotice());
            }
            case 3: {
                return Boolean.valueOf(((Article)object0).getNotice());
            }
            case 4: {
                A.checkNotNullParameter(((Articles)object0), "it");
                List list0 = ((Articles)object0).getArticle();
                A.checkNotNullExpressionValue(list0, "getArticle(...)");
                String s = ((Articles)object0).getSearchCtx();
                A.checkNotNullExpressionValue(s, "getSearchCtx(...)");
                int v1 = list0.size();
                while(v < v1) {
                    Article article0 = (Article)list0.get(v);
                    article0.setSearchCtx(s);
                    article0.setRownum(v);
                    article0.setMode("SEARCH");
                    ++v;
                }
                return (Articles)object0;
            }
            case 5: {
                A.checkNotNullParameter(((t)object0), "it");
                return ((t)object0).iterator();
            }
            case 6: {
                A.checkNotNullParameter(((Iterable)object0), "it");
                return ((Iterable)object0).iterator();
            }
            case 7: {
                return object0;
            }
            case 8: {
                A.checkNotNullParameter(((x0)object0), "it");
                return ((x0)object0).getValue();
            }
            case 9: {
                if(object0 == null) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 10: {
                A.checkNotNullParameter(((String)object0), "line");
                return (String)object0;
            }
            case 11: {
                A.checkNotNullParameter(((CharSequence)object0), "it");
                return ((CharSequence)object0).toString();
            }
            case 12: {
                A.checkNotNullParameter(((CharSequence)object0), "it");
                return ((CharSequence)object0).toString();
            }
            case 13: {
                A.checkNotNullParameter(((CharSequence)object0), "it");
                return ((CharSequence)object0).toString();
            }
            case 14: {
                if(((Character)object0).charValue() == 45) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 15: {
                if(((Character)object0).charValue() == 45) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 16: {
                switch(((Character)object0).charValue()) {
                    case 84: 
                    case 0x74: {
                        return Boolean.valueOf(((boolean)1));
                    }
                    default: {
                        return Boolean.valueOf(((boolean)0));
                    }
                }
            }
            case 17: {
                if(((Character)object0).charValue() == 58) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 18: {
                if(((Character)object0).charValue() == 58) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 19: {
                int v2 = ((Character)object0).charValue();
                if(0x30 <= v2 && v2 < 58) {
                    v = 1;
                }
                return Boolean.valueOf(((boolean)v));
            }
            case 20: {
                return Boolean.valueOf(((Board)object0).isIgnore());
            }
            case 21: {
                return Boolean.valueOf(!((Board)object0).isDisplay());
            }
            case 22: {
                A.checkNotNullParameter(((Comments)object0), "response");
                return (Comments)x.validate(((Comments)object0));
            }
            case 23: {
                A.checkNotNullParameter(((G)object0), "$this$addCallback");
                return L.INSTANCE;
            }
            case 24: {
                A.checkNotNullParameter(((PhotoPickerConfig)object0), "<this>");
                return L.INSTANCE;
            }
            case 25: {
                ((Integer)object0).intValue();
                return L.INSTANCE;
            }
            case 26: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafeLazyColumn");
                PopularTableItemListScreenKt.bindPlaceHolder(((LazyListScope)object0));
                return L.INSTANCE;
            }
            case 27: {
                A.checkNotNullParameter(((net.daum.android.cafe.activity.popular.table.t)object0), "$this$launchInScopeWithState");
                return ((net.daum.android.cafe.activity.popular.table.t)object0).getDataState();
            }
            case 28: {
                Throwable throwable0 = (Throwable)object0;
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((c)object0), "$this$initializer");
                Object object1 = ((c)object0).get(G0.APPLICATION_KEY);
                A.checkNotNull(object1, "null cannot be cast to non-null type net.daum.android.cafe.MainApplication");
                return new k(((F)(((j)i7.a.get(((MainApplication)object1).getApplicationContext(), j.class)))).getHistoryArticleRepository());
            }
        }
    }
}

