package F9;

import B1.b;
import C1.n;
import Ib.K1;
import Ib.b2;
import Ib.c2;
import U7.l;
import Vc.N;
import Vc.g0;
import android.content.Context;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.widget.Button;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.w;
import java.util.Set;
import jeb.synthetic.TWR;
import kotlin.L;
import kotlin.collections.S0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.json.g;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.external.retrofit.x;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.CommentsSearchResult;
import net.daum.android.cafe.model.commentwrite.CommentAttachment.Emoticon;
import net.daum.android.cafe.model.commentwrite.CommentAttachment;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableGender;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem;
import net.daum.android.cafe.v5.presentation.model.request.OtableCreateDraft;

public final class d implements l {
    public final int b;

    public d(int v) {
        this.b = v;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                boolean z = true;
                A.checkNotNullParameter(((CharacterStyle)object0), "it");
                if(!(((CharacterStyle)object0) instanceof StyleSpan) || ((StyleSpan)(((CharacterStyle)object0))).getStyle() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            case 1: {
                A.checkNotNullParameter(((Context)object0), "context");
                return b2.inflate(LayoutInflater.from(((Context)object0)), null, false).getRoot();
            }
            case 2: {
                A.checkNotNullParameter(((Context)object0), "context");
                return c2.inflate(LayoutInflater.from(((Context)object0)), null, false).getRoot();
            }
            case 3: {
                A.checkNotNullParameter(((w)object0), "$this$semantics");
                SemanticsPropertiesKt.heading(((w)object0));
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((CommentAttachment)object0), "it");
                return Boolean.valueOf(((CommentAttachment)object0) instanceof Emoticon);
            }
            case 5: {
                A.checkNotNullParameter(((b)object0), "_connection");
                B1.d d0 = ((b)object0).prepare("DELETE FROM cafeReadUnreadHistory WHERE autoId NOT IN (SELECT autoId from cafeReadUnreadHistory ORDER BY updateDate DESC LIMIT 10000)");
                try {
                    d0.step();
                }
                catch(Throwable throwable0) {
                    TWR.safeClose$NT(d0, throwable0);
                    throw throwable0;
                }
                d0.close();
                return L.INSTANCE;
            }
            case 6: {
                A.checkNotNullParameter(((b)object0), "_connection");
                B1.d d1 = ((b)object0).prepare("DELETE FROM otableReadUnreadHistory where autoId NOT IN (SELECT autoId from otableReadUnreadHistory ORDER BY updateDate DESC LIMIT 10000)");
                try {
                    d1.step();
                }
                catch(Throwable throwable1) {
                    TWR.safeClose$NT(d1, throwable1);
                    throw throwable1;
                }
                d1.close();
                return L.INSTANCE;
            }
            case 7: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                return L.INSTANCE;
            }
            case 8: {
                return OtableCreateDraft.b(((CertifiedTableGender)object0));
            }
            case 9: {
                return OtableCreateDraft.a(((CertifiedTableYearOfBirth)object0));
            }
            case 10: {
                A.checkNotNullParameter(((Comments)object0), "response");
                return (Comments)x.validate(((Comments)object0));
            }
            case 11: {
                A.checkNotNullParameter(((CommentsSearchResult)object0), "response");
                return (CommentsSearchResult)x.validate(((CommentsSearchResult)object0));
            }
            case 12: {
                A.checkNotNullParameter(((g)object0), "$this$Json");
                ((g)object0).setIgnoreUnknownKeys(true);
                ((g)object0).setCoerceInputValues(true);
                ((g)object0).setLenient(true);
                return L.INSTANCE;
            }
            case 13: {
                A.checkNotNullParameter(((Context)object0), "context");
                K1 k10 = K1.inflate(LayoutInflater.from(((Context)object0)), null, false);
                A.checkNotNullExpressionValue(k10.itemPopularCardTouchArea, "itemPopularCardTouchArea");
                kotlin.reflect.d d2 = G.getOrCreateKotlinClass(Button.class);
                j.applyAccessibilityInfo$default(k10.itemPopularCardTouchArea, d2, null, null, null, null, null, 62, null);
                A.checkNotNullExpressionValue(k10, "apply(...)");
                return k10.getRoot();
            }
            case 14: {
                A.checkNotNullParameter(((N)object0), "it");
                return L.INSTANCE;
            }
            case 15: {
                A.checkNotNullParameter(((N)object0), "it");
                return L.INSTANCE;
            }
            case 16: {
                A.checkNotNullParameter(((N)object0), "it");
                return L.INSTANCE;
            }
            case 17: {
                A.checkNotNullParameter(((g0)object0), "it");
                return L.INSTANCE;
            }
            case 18: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$CafePagingLazyColumn");
                LazyListScope.item$default(((LazyListScope)object0), null, null, Vc.b.INSTANCE.getLambda$-799421470$app_prodRelease(), 3, null);
                return L.INSTANCE;
            }
            case 19: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                return L.INSTANCE;
            }
            case 20: {
                A.checkNotNullParameter(((B1.d)object0), "it");
                return L.INSTANCE;
            }
            case 21: {
                A.checkNotNullParameter(((B1.d)object0), "it");
                return Boolean.valueOf(((B1.d)object0).step());
            }
            case 22: {
                A.checkNotNullParameter(((B1.d)object0), "statement");
                Set set0 = S0.createSetBuilder();
                while(((B1.d)object0).step()) {
                    set0.add(((int)((B1.d)object0).getLong(0)));
                }
                return S0.build(set0);
            }
            case 23: {
                A.checkNotNullParameter(((C1.d)object0), "it");
                return null;
            }
            case 24: {
                A.checkNotNullParameter(((n)object0), "obj");
                return ((n)object0).simpleQueryForLong();
            }
            case 25: {
                A.checkNotNullParameter(((n)object0), "obj");
                return ((n)object0).simpleQueryForString();
            }
            case 26: {
                A.checkNotNullParameter(((n)object0), "obj");
                return ((n)object0).executeUpdateDelete();
            }
            case 27: {
                A.checkNotNullParameter(((n)object0), "obj");
                return ((n)object0).executeInsert();
            }
            case 28: {
                A.checkNotNullParameter(((n)object0), "statement");
                ((n)object0).execute();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((OtableExploreNewPostItem)object0), "it");
                return L.INSTANCE;
            }
        }
    }
}

