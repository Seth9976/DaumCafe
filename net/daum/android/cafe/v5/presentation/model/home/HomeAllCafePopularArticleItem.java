package net.daum.android.cafe.v5.presentation.model.home;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeAllCafePopularArticleModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked;", "<init>", "(Ljava/util/List;)V", "getArticles", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "Chunked", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeAllCafePopularArticleItem implements HomeItem {
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked;", "", "<init>", "()V", "Single", "Package", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked$Package;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked$Single;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static abstract class Chunked {
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000B\u001A\u00020\f2\b\u0010\r\u001A\u0004\u0018\u00010\u000EHÖ\u0003J\t\u0010\u000F\u001A\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked$Package;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked;", "articles", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;", "<init>", "(Ljava/util/List;)V", "getArticles", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Package extends Chunked {
            public static final int $stable = 8;
            private final List articles;

            public Package(List list0) {
                A.checkNotNullParameter(list0, "articles");
                super(null);
                this.articles = list0;
            }

            public final List component1() {
                return this.articles;
            }

            public final Package copy(List list0) {
                A.checkNotNullParameter(list0, "articles");
                return new Package(list0);
            }

            public static Package copy$default(Package homeAllCafePopularArticleItem$Chunked$Package0, List list0, int v, Object object0) {
                if((v & 1) != 0) {
                    list0 = homeAllCafePopularArticleItem$Chunked$Package0.articles;
                }
                return homeAllCafePopularArticleItem$Chunked$Package0.copy(list0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                return object0 instanceof Package ? A.areEqual(this.articles, ((Package)object0).articles) : false;
            }

            public final List getArticles() {
                return this.articles;
            }

            @Override
            public int hashCode() {
                return this.articles.hashCode();
            }

            @Override
            public String toString() {
                return "Package(articles=" + this.articles + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked$Single;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Chunked;", "article", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;)V", "getArticle", "()Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticle;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Single extends Chunked {
            public static final int $stable;
            private final HomeAllCafePopularArticle article;

            public Single(HomeAllCafePopularArticle homeAllCafePopularArticle0) {
                A.checkNotNullParameter(homeAllCafePopularArticle0, "article");
                super(null);
                this.article = homeAllCafePopularArticle0;
            }

            public final HomeAllCafePopularArticle component1() {
                return this.article;
            }

            public final Single copy(HomeAllCafePopularArticle homeAllCafePopularArticle0) {
                A.checkNotNullParameter(homeAllCafePopularArticle0, "article");
                return new Single(homeAllCafePopularArticle0);
            }

            public static Single copy$default(Single homeAllCafePopularArticleItem$Chunked$Single0, HomeAllCafePopularArticle homeAllCafePopularArticle0, int v, Object object0) {
                if((v & 1) != 0) {
                    homeAllCafePopularArticle0 = homeAllCafePopularArticleItem$Chunked$Single0.article;
                }
                return homeAllCafePopularArticleItem$Chunked$Single0.copy(homeAllCafePopularArticle0);
            }

            @Override
            public boolean equals(Object object0) {
                if(this == object0) {
                    return true;
                }
                return object0 instanceof Single ? A.areEqual(this.article, ((Single)object0).article) : false;
            }

            public final HomeAllCafePopularArticle getArticle() {
                return this.article;
            }

            @Override
            public int hashCode() {
                return this.article.hashCode();
            }

            @Override
            public String toString() {
                return "Single(article=" + this.article + ")";
            }
        }

        public static final int $stable;

        private Chunked() {
            super();
        }

        public Chunked(s s0) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeAllCafePopularArticleItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeAllCafePopularArticleItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeAllCafePopularArticleItemModel)a0));
        }

        public HomeAllCafePopularArticleItem from(HomeAllCafePopularArticleItemModel homeAllCafePopularArticleItemModel0) {
            A.checkNotNullParameter(homeAllCafePopularArticleItemModel0, "model");
            Iterable iterable0 = homeAllCafePopularArticleItemModel0.getArticles();
            net.daum.android.cafe.v5.presentation.model.home.HomeAllCafePopularArticle.Companion homeAllCafePopularArticle$Companion0 = HomeAllCafePopularArticle.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeAllCafePopularArticle$Companion0.from(((HomeAllCafePopularArticleModel)object0)));
            }
            ArrayList arrayList1 = new ArrayList();
            HomeAllCafePopularArticle homeAllCafePopularArticle0 = (HomeAllCafePopularArticle)s0.firstOrNull(arrayList0);
            if(homeAllCafePopularArticle0 != null) {
                arrayList1.add(new Single(homeAllCafePopularArticle0));
            }
            for(Object object1: s0.chunked(s0.drop(arrayList0, 1), 3)) {
                List list0 = (List)object1;
                if(list0.size() == 3) {
                    arrayList1.add(new Package(list0));
                }
                else {
                    for(Object object2: list0) {
                        arrayList1.add(new Single(((HomeAllCafePopularArticle)object2)));
                    }
                }
            }
            return new HomeAllCafePopularArticleItem(arrayList1);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List articles;

    static {
        HomeAllCafePopularArticleItem.Companion = new Companion(null);
        HomeAllCafePopularArticleItem.$stable = 8;
    }

    public HomeAllCafePopularArticleItem(List list0) {
        A.checkNotNullParameter(list0, "articles");
        super();
        this.articles = list0;
    }

    public final List component1() {
        return this.articles;
    }

    public final HomeAllCafePopularArticleItem copy(List list0) {
        A.checkNotNullParameter(list0, "articles");
        return new HomeAllCafePopularArticleItem(list0);
    }

    public static HomeAllCafePopularArticleItem copy$default(HomeAllCafePopularArticleItem homeAllCafePopularArticleItem0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = homeAllCafePopularArticleItem0.articles;
        }
        return homeAllCafePopularArticleItem0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof HomeAllCafePopularArticleItem ? A.areEqual(this.articles, ((HomeAllCafePopularArticleItem)object0).articles) : false;
    }

    public final List getArticles() {
        return this.articles;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return HomeItem.super.getContentType();
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return HomeItem.super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.articles.hashCode();
    }

    @Override
    public String toString() {
        return "HomeAllCafePopularArticleItem(articles=" + this.articles + ")";
    }
}

