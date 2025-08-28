package net.daum.android.cafe.v5.domain.usecase.post;

import Dc.h;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.v5.domain.model.PostModel;
import net.daum.android.cafe.v5.domain.model.request.PostPagingInfoRequestModel;

public final class GetOtableLatestPostsUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final h a;

    public GetOtableLatestPostsUseCase(h h0) {
        A.checkNotNullParameter(h0, "repository");
        super();
        this.a = h0;
    }

    public final h getRepository() {
        return this.a;
    }

    public final kotlinx.coroutines.flow.h invoke(long v, String s) {
        PostPagingInfoRequestModel postPagingInfoRequestModel0 = new PostPagingInfoRequestModel(s);
        kotlinx.coroutines.flow.h h0 = ((OcafeRepositoryImpl)this.a).getOtableLatestPosts(v, postPagingInfoRequestModel0);
        return s == null ? BaseUseCase.toAsyncState$default(this, FlowKt.flowZip(h0, j.flowOf(null), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((LatestPostItemsModel)object0), ((PostModel)object1), ((d)object2));
            }

            public final Object invoke(LatestPostItemsModel latestPostItemsModel0, PostModel postModel0, d d0) {
                net.daum.android.cafe.v5.domain.usecase.post.GetOtableLatestPostsUseCase.invoke.1 getOtableLatestPostsUseCase$invoke$10 = new net.daum.android.cafe.v5.domain.usecase.post.GetOtableLatestPostsUseCase.invoke.1(d0);
                getOtableLatestPostsUseCase$invoke$10.L$0 = latestPostItemsModel0;
                getOtableLatestPostsUseCase$invoke$10.L$1 = postModel0;
                return getOtableLatestPostsUseCase$invoke$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = (LatestPostItemsModel)this.L$0;
                PostModel postModel0 = (PostModel)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ((LatestPostItemsModel)object1).setNoticePost(postModel0);
                return object1;
            }
        }), false, 1, null) : BaseUseCase.toAsyncState$default(this, FlowKt.flowZip(h0, j.catch(((OcafeRepositoryImpl)this.a).getNotice(v), new GetOtableLatestPostsUseCase.getNotice.1(null)), new q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((LatestPostItemsModel)object0), ((PostModel)object1), ((d)object2));
            }

            public final Object invoke(LatestPostItemsModel latestPostItemsModel0, PostModel postModel0, d d0) {
                net.daum.android.cafe.v5.domain.usecase.post.GetOtableLatestPostsUseCase.invoke.1 getOtableLatestPostsUseCase$invoke$10 = new net.daum.android.cafe.v5.domain.usecase.post.GetOtableLatestPostsUseCase.invoke.1(d0);
                getOtableLatestPostsUseCase$invoke$10.L$0 = latestPostItemsModel0;
                getOtableLatestPostsUseCase$invoke$10.L$1 = postModel0;
                return getOtableLatestPostsUseCase$invoke$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = (LatestPostItemsModel)this.L$0;
                PostModel postModel0 = (PostModel)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                ((LatestPostItemsModel)object1).setNoticePost(postModel0);
                return object1;
            }
        }), false, 1, null);
    }

    public static kotlinx.coroutines.flow.h invoke$default(GetOtableLatestPostsUseCase getOtableLatestPostsUseCase0, long v, String s, int v1, Object object0) {
        if((v1 & 2) != 0) {
            s = null;
        }
        return getOtableLatestPostsUseCase0.invoke(v, s);
    }
}

