package net.daum.android.cafe.v5.domain.usecase.home;

import Dc.f;
import U7.p;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryTypeModel;

public final class GetHomeCategoryArticlesUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final f a;

    public GetHomeCategoryArticlesUseCase(f f0) {
        A.checkNotNullParameter(f0, "repository");
        super();
        this.a = f0;
    }

    public final f getRepository() {
        return this.a;
    }

    public final h invoke(String s, long v, HomeCategoryTypeModel homeCategoryTypeModel0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(homeCategoryTypeModel0, "categoryType");
        return BaseUseCase.toAsyncState$default(this, ((HomeRepositoryImpl)this.a).getSpecificCategoryPopularArticle(s, v, homeCategoryTypeModel0), false, null, null, new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.home.GetHomeCategoryArticlesUseCase.invoke.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeCategoryPopularArticleItemModel)object0), ((d)object1));
            }

            public final Object invoke(HomeCategoryPopularArticleItemModel homeCategoryPopularArticleItemModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.home.GetHomeCategoryArticlesUseCase.invoke.1)this.create(homeCategoryPopularArticleItemModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                HomeCategoryPopularArticleItemModel homeCategoryPopularArticleItemModel0 = (HomeCategoryPopularArticleItemModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return s0.first(homeCategoryPopularArticleItemModel0.getArticles());
            }
        }, 7, null);
    }
}

