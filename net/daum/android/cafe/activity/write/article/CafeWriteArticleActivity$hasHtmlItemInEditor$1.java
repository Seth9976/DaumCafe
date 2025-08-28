package net.daum.android.cafe.activity.write.article;

import O7.a;
import O7.d;
import U7.p;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.itemspec.html.HtmlItem;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity$hasHtmlItemInEditor$1", f = "CafeWriteArticleActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeWriteArticleActivity.hasHtmlItemInEditor.1 extends SuspendLambda implements p {
    int label;

    public CafeWriteArticleActivity.hasHtmlItemInEditor.1(CafeWriteArticleActivity cafeWriteArticleActivity0, kotlin.coroutines.d d0) {
        CafeWriteArticleActivity.this = cafeWriteArticleActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CafeWriteArticleActivity.hasHtmlItemInEditor.1(CafeWriteArticleActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CafeWriteArticleActivity.hasHtmlItemInEditor.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        CafeWriteArticleActivity.access$getKeditor(CafeWriteArticleActivity.this).getItems(new v(ref$BooleanRef0, 0));
        return a.boxBoolean(ref$BooleanRef0.element);
    }

    private static final L invokeSuspend$lambda$1(Ref.BooleanRef ref$BooleanRef0, List list0) {
        if(!(list0 instanceof Collection) || !list0.isEmpty()) {
            for(Object object0: list0) {
                if(((KeditorItem)object0) instanceof HtmlItem) {
                    ref$BooleanRef0.element = true;
                    return L.INSTANCE;
                }
                if(false) {
                    break;
                }
            }
        }
        return L.INSTANCE;
    }
}

