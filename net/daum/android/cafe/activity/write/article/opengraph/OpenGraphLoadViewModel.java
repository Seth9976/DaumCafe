package net.daum.android.cafe.activity.write.article.opengraph;

import Ob.c;
import Ob.f;
import U7.l;
import U7.p;
import androidx.lifecycle.D0;
import bc.a;
import java.io.IOException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.LinkInfo;
import net.daum.android.cafe.model.LinkInfoKt;
import net.daum.android.cafe.model.LinkInfoModel;
import retrofit2.d0;
import ub.e;

public final class OpenGraphLoadViewModel extends D0 {
    public static final int $stable = 8;
    public final e e;

    public OpenGraphLoadViewModel() {
        super();
        this.e = v.INSTANCE.getOpengraphLoaderApi();
    }

    public final void loadOpenGraph(String s, l l0) {
        A.checkNotNullParameter(s, "sourceUrl");
        A.checkNotNullParameter(l0, "callback");
        kotlinx.coroutines.l.launch$default(W.CoroutineScope(j0.getDefault()), null, null, new p(s, l0, null) {
            final l $callback;
            final String $sourceUrl;
            private Object L$0;
            int label;

            {
                OpenGraphLoadViewModel.this = openGraphLoadViewModel0;
                this.$sourceUrl = s;
                this.$callback = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.write.article.opengraph.OpenGraphLoadViewModel.loadOpenGraph.1(OpenGraphLoadViewModel.this, this.$sourceUrl, this.$callback, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.write.article.opengraph.OpenGraphLoadViewModel.loadOpenGraph.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v0 = (V)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                try {
                    kotlinx.coroutines.l.launch$default(v0, j0.getMain(), null, new p(this.$sourceUrl, this.$callback, null) {
                        final l $callback;
                        final d0 $response;
                        final String $sourceUrl;
                        int label;

                        {
                            this.$response = d00;
                            this.$sourceUrl = s;
                            this.$callback = l0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.activity.write.article.opengraph.OpenGraphLoadViewModel.loadOpenGraph.1.1(this.$response, this.$sourceUrl, this.$callback, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.activity.write.article.opengraph.OpenGraphLoadViewModel.loadOpenGraph.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            c c0;
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            if(this.$response.isSuccessful()) {
                                LinkInfoModel linkInfoModel0 = (LinkInfoModel)this.$response.body();
                                if(linkInfoModel0 == null || !linkInfoModel0.isResultOk()) {
                                    c0 = c.INSTANCE;
                                }
                                else {
                                    Object object1 = this.$response.body();
                                    A.checkNotNull(object1);
                                    LinkInfo linkInfo0 = ((LinkInfoModel)object1).getLinkInfo();
                                    if(linkInfo0 == null) {
                                        c0 = Ob.d.INSTANCE;
                                    }
                                    else if(LinkInfoKt.isOpenGraphType(linkInfo0)) {
                                        c0 = new Ob.e(this.$sourceUrl, linkInfo0);
                                    }
                                    else {
                                        c0 = new f(linkInfo0);
                                    }
                                }
                            }
                            else {
                                c0 = c.INSTANCE;
                            }
                            this.$callback.invoke(c0);
                            return L.INSTANCE;
                        }
                    }, 2, null);
                }
                catch(IOException iOException0) {
                    String s = iOException0.getMessage();
                    if(s == null) {
                        s = "";
                    }
                    a.d(("Opengraph Loader Exception(" + s + ")"), new Object[0]);
                }
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

