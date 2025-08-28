package sa;

import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ArticleType;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.SubscribeItemType;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.ThumbnailType;
import net.daum.android.cafe.model.myfeed.Feed;
import net.daum.android.cafe.model.myfeed.Image;
import net.daum.android.cafe.model.myfeed.KeywordConfig;
import net.daum.android.cafe.model.myfeed.Movie;
import net.daum.android.cafe.model.myfeed.NotiConfig;
import net.daum.android.cafe.model.myfeed.Writer;
import net.daum.android.cafe.model.popular.category.Article;
import net.daum.android.cafe.model.popular.category.PopularCategoryArticle;
import net.daum.android.cafe.model.popular.category.PopularCategoryArticleResult;
import qa.d;
import qa.e;
import qa.g;
import qa.h;
import qa.i;
import qa.j;
import qa.k;
import qa.p;

public final class b {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final e createAdPlaceHolder() {
        return e.INSTANCE;
    }

    public final d toAd(NativeAdBinder nativeAdBinder0) {
        A.checkNotNullParameter(nativeAdBinder0, "<this>");
        return new d(nativeAdBinder0);
    }

    public final k toPopular(PopularCategoryArticleResult popularCategoryArticleResult0) {
        A.checkNotNullParameter(popularCategoryArticleResult0, "<this>");
        Iterable iterable0 = popularCategoryArticleResult0.getPopularCategoryArticles();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            b.INSTANCE.getClass();
            String s = ((PopularCategoryArticle)object0).getCategory().getName();
            Iterable iterable1 = ((PopularCategoryArticle)object0).getArticles();
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                b.INSTANCE.getClass();
                arrayList1.add(new i(((Article)object1).getContent().getRepresentationImage(), ((Article)object1).getContent().getTitle(), ((Article)object1).getCafeName(), ((Article)object1).getContent().getCommentCnt(), ((Article)object1).getContent().getSchemeUrl()));
            }
            arrayList0.add(new j(s, arrayList1));
        }
        return new k(arrayList0, popularCategoryArticleResult0.getViewCommentCnt());
    }

    public final List toSubscribeItemList(List list0) {
        String s32;
        String s30;
        String s28;
        e e0;
        String s26;
        String s24;
        String s22;
        String s20;
        String s18;
        String s16;
        String s14;
        String s12;
        int v1;
        String s10;
        String s7;
        String s5;
        String s3;
        A.checkNotNullParameter(list0, "<this>");
        List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            Feed feed0 = (Feed)object0;
            b b0 = b.INSTANCE;
            b0.getClass();
            SubscribeItemType subscribeItemType0 = SubscribeItemType.Companion.from(feed0.getCategory());
            boolean z = true;
            switch(a.$EnumSwitchMapping$0[subscribeItemType0.ordinal()]) {
                case 1: {
                    e0 = b0.createAdPlaceHolder();
                    break;
                }
                case 2: {
                    e0 = h.INSTANCE;
                    break;
                }
                default: {
                    FeedItemType feedItemType0 = subscribeItemType0.toFeedItemType();
                    String s = feed0.getId() == null ? String.valueOf(System.nanoTime()) : feed0.getId();
                    qa.a a0 = ArticleType.Companion;
                    net.daum.android.cafe.model.myfeed.Article article0 = feed0.getArticle();
                    String s1 = "";
                    if(article0 == null) {
                        s3 = "";
                    }
                    else {
                        String s2 = article0.getFldtype();
                        if(s2 != null) {
                            s3 = s2;
                        }
                    }
                    ArticleType articleType0 = a0.from(s3);
                    net.daum.android.cafe.model.myfeed.Article article1 = feed0.getArticle();
                    boolean z1 = article1 != null && !article1.getDeleted();
                    net.daum.android.cafe.model.myfeed.Article article2 = feed0.getArticle();
                    if(article2 == null) {
                        s5 = "";
                    }
                    else {
                        String s4 = article2.getCafeProfileImage();
                        if(s4 != null) {
                            s5 = s4;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article3 = feed0.getArticle();
                    if(article3 == null) {
                        s7 = "";
                    }
                    else {
                        String s6 = article3.getGrpname();
                        if(s6 != null) {
                            s7 = s6;
                        }
                    }
                    String s8 = feed0.getKeyword();
                    net.daum.android.cafe.model.myfeed.Article article4 = feed0.getArticle();
                    if(article4 == null) {
                        s10 = "";
                    }
                    else {
                        String s9 = article4.getFldname();
                        if(s9 != null) {
                            s10 = s9;
                        }
                    }
                    Long long0 = feed0.getRegdttm();
                    long v = long0 == null ? 0L : ((long)long0);
                    net.daum.android.cafe.model.myfeed.Article article5 = feed0.getArticle();
                    if(article5 == null) {
                        v1 = 0;
                    }
                    else {
                        Integer integer0 = article5.getCommentCnt();
                        if(integer0 != null) {
                            v1 = (int)integer0;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article6 = feed0.getArticle();
                    if(article6 == null) {
                        s12 = "";
                    }
                    else {
                        String s11 = article6.getTitle();
                        if(s11 != null) {
                            s12 = s11;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article7 = feed0.getArticle();
                    if(article7 == null) {
                        s14 = "";
                    }
                    else {
                        String s13 = article7.getGrpid();
                        if(s13 != null) {
                            s14 = s13;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article8 = feed0.getArticle();
                    if(article8 == null) {
                        s16 = "";
                    }
                    else {
                        String s15 = article8.getGrpcode();
                        if(s15 != null) {
                            s16 = s15;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article9 = feed0.getArticle();
                    if(article9 == null) {
                        s18 = "";
                    }
                    else {
                        String s17 = article9.getFldid();
                        if(s17 != null) {
                            s18 = s17;
                        }
                    }
                    net.daum.android.cafe.model.myfeed.Article article10 = feed0.getArticle();
                    if(article10 == null) {
                        s20 = "";
                    }
                    else {
                        String s19 = article10.getDataid();
                        if(s19 != null) {
                            s20 = s19;
                        }
                    }
                    Writer writer0 = feed0.getWriter();
                    if(writer0 == null) {
                        s22 = "";
                    }
                    else {
                        String s21 = writer0.getUserid();
                        if(s21 != null) {
                            s22 = s21;
                        }
                    }
                    NotiConfig notiConfig0 = feed0.getNotiConfig();
                    Movie movie0 = null;
                    if(notiConfig0 == null) {
                        s24 = "";
                    }
                    else {
                        List list2 = notiConfig0.getKeywordConfigList();
                        if(list2 != null) {
                            for(Object object1: list2) {
                                if(A.areEqual(((KeywordConfig)object1).getFldid(), "_all")) {
                                    continue;
                                }
                                goto label_109;
                            }
                            object1 = null;
                        label_109:
                            if(((KeywordConfig)object1) != null) {
                                String s23 = ((KeywordConfig)object1).getFldid();
                                if(s23 != null) {
                                    s24 = s23;
                                }
                            }
                        }
                    }
                    NotiConfig notiConfig1 = feed0.getNotiConfig();
                    if(notiConfig1 == null) {
                        s26 = "";
                    }
                    else {
                        List list3 = notiConfig1.getKeywordConfigList();
                        if(list3 != null) {
                            for(Object object2: list3) {
                                if(!A.areEqual(((KeywordConfig)object2).getFldid(), "_all")) {
                                    continue;
                                }
                                goto label_125;
                            }
                            object2 = null;
                        label_125:
                            if(((KeywordConfig)object2) != null) {
                                String s25 = ((KeywordConfig)object2).getFldid();
                                if(s25 != null) {
                                    s26 = s25;
                                }
                            }
                        }
                    }
                    e0 = new g(s, feedItemType0, articleType0, z1, s5, null, s7, (s8 == null ? "" : s8), s10, null, v, v1, s12, null, false, null, null, 0, s14, s16, s18, s20, s22, s24, s26, null, 0x203E220, null);
                    if(((g)e0).isValid()) {
                        Writer writer1 = feed0.getWriter();
                        if(writer1 == null) {
                            s28 = "";
                        }
                        else {
                            String s27 = writer1.getUserProfileImage();
                            if(s27 != null) {
                                s28 = s27;
                            }
                        }
                        ((g)e0).setUserProfileImage(s28);
                        Writer writer2 = feed0.getWriter();
                        if(writer2 == null) {
                            s30 = "";
                        }
                        else {
                            String s29 = writer2.getNickName();
                            if(s29 != null) {
                                s30 = s29;
                            }
                        }
                        ((g)e0).setNickName(s30);
                        net.daum.android.cafe.model.myfeed.Article article11 = feed0.getArticle();
                        if(article11 == null) {
                            s32 = "";
                        }
                        else {
                            String s31 = article11.getSummary();
                            if(s31 != null) {
                                s32 = s31;
                            }
                        }
                        ((g)e0).setContent(s32);
                        if(feed0.getWriter() != null) {
                            z = false;
                        }
                        ((g)e0).setAnonymous(z);
                        net.daum.android.cafe.model.myfeed.Article article12 = feed0.getArticle();
                        if((article12 == null ? null : article12.getMainImage()) == null) {
                            net.daum.android.cafe.model.myfeed.Article article13 = feed0.getArticle();
                            if((article13 == null ? null : article13.getMainMovie()) != null) {
                                s1 = feed0.getArticle().getMainMovie().getThumbnail();
                            }
                        }
                        else {
                            s1 = feed0.getArticle().getMainImage().getUrl();
                        }
                        ((g)e0).setThumbnail(s1);
                        p p0 = ThumbnailType.Companion;
                        net.daum.android.cafe.model.myfeed.Article article14 = feed0.getArticle();
                        Image image0 = article14 == null ? null : article14.getMainImage();
                        net.daum.android.cafe.model.myfeed.Article article15 = feed0.getArticle();
                        if(article15 != null) {
                            movie0 = article15.getMainMovie();
                        }
                        ((g)e0).setThumbnailType(p0.from(image0, movie0));
                        ((g)e0).setAddFileCount((feed0.getArticle() == null ? 0 : feed0.getArticle().getImageCount() + feed0.getArticle().getMovieCount()));
                    }
                }
            }
            list1.add(e0);
        }
        return list1;
    }
}

