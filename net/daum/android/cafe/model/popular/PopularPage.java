package net.daum.android.cafe.model.popular;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.RequestResult;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\u000E\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u0000J\u001C\u0010\u001B\u001A\u00020\u001C2\f\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00060\u001E2\u0006\u0010\u001F\u001A\u00020\u0003J\t\u0010 \u001A\u00020\u0003HÆ\u0003J\u0019\u0010!\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\t\u0010\"\u001A\u00020\tHÆ\u0003J7\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u0018\b\u0002\u0010\u0004\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010$\u001A\u00020\u001C2\b\u0010%\u001A\u0004\u0018\u00010&HÖ\u0003J\t\u0010\'\u001A\u00020\u0003HÖ\u0001J\t\u0010(\u001A\u00020)HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR*\u0010\u0004\u001A\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001A\u0010\b\u001A\u00020\tX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularPage;", "Lnet/daum/android/cafe/model/RequestResult;", "totalCount", "", "cards", "Ljava/util/ArrayList;", "Lnet/daum/android/cafe/model/popular/PopularCard;", "Lkotlin/collections/ArrayList;", "category", "Lnet/daum/android/cafe/model/popular/PopularCategory;", "<init>", "(ILjava/util/ArrayList;Lnet/daum/android/cafe/model/popular/PopularCategory;)V", "getTotalCount", "()I", "setTotalCount", "(I)V", "getCards", "()Ljava/util/ArrayList;", "setCards", "(Ljava/util/ArrayList;)V", "getCategory", "()Lnet/daum/android/cafe/model/popular/PopularCategory;", "setCategory", "(Lnet/daum/android/cafe/model/popular/PopularCategory;)V", "setPopularPage", "", "popularPage", "addPageCards", "", "popularCards", "", "newPage", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularPage extends RequestResult {
    public static final int $stable = 8;
    private ArrayList cards;
    private PopularCategory category;
    private int totalCount;

    public PopularPage() {
        this(0, null, null, 7, null);
    }

    public PopularPage(int v, ArrayList arrayList0, PopularCategory popularCategory0) {
        A.checkNotNullParameter(arrayList0, "cards");
        A.checkNotNullParameter(popularCategory0, "category");
        super();
        this.totalCount = v;
        this.cards = arrayList0;
        this.category = popularCategory0;
    }

    public PopularPage(int v, ArrayList arrayList0, PopularCategory popularCategory0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            arrayList0 = new ArrayList();
        }
        if((v1 & 4) != 0) {
            popularCategory0 = new PopularCategory();
        }
        this(v, arrayList0, popularCategory0);
    }

    public final boolean addPageCards(List list0, int v) {
        A.checkNotNullParameter(list0, "popularCards");
        PopularCategory popularCategory0 = this.category;
        if(popularCategory0.matchRequestPage(v)) {
            if(list0.isEmpty()) {
                this.totalCount = this.cards.size();
                return false;
            }
            this.cards.addAll(list0);
            popularCategory0.setPage(v);
            return true;
        }
        return false;
    }

    public final int component1() {
        return this.totalCount;
    }

    public final ArrayList component2() {
        return this.cards;
    }

    public final PopularCategory component3() {
        return this.category;
    }

    public final PopularPage copy(int v, ArrayList arrayList0, PopularCategory popularCategory0) {
        A.checkNotNullParameter(arrayList0, "cards");
        A.checkNotNullParameter(popularCategory0, "category");
        return new PopularPage(v, arrayList0, popularCategory0);
    }

    public static PopularPage copy$default(PopularPage popularPage0, int v, ArrayList arrayList0, PopularCategory popularCategory0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = popularPage0.totalCount;
        }
        if((v1 & 2) != 0) {
            arrayList0 = popularPage0.cards;
        }
        if((v1 & 4) != 0) {
            popularCategory0 = popularPage0.category;
        }
        return popularPage0.copy(v, arrayList0, popularCategory0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularPage)) {
            return false;
        }
        if(this.totalCount != ((PopularPage)object0).totalCount) {
            return false;
        }
        return A.areEqual(this.cards, ((PopularPage)object0).cards) ? A.areEqual(this.category, ((PopularPage)object0).category) : false;
    }

    public final ArrayList getCards() {
        return this.cards;
    }

    public final PopularCategory getCategory() {
        return this.category;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.category.hashCode() + (this.cards.hashCode() + this.totalCount * 0x1F) * 0x1F;
    }

    public final void setCards(ArrayList arrayList0) {
        A.checkNotNullParameter(arrayList0, "<set-?>");
        this.cards = arrayList0;
    }

    public final void setCategory(PopularCategory popularCategory0) {
        A.checkNotNullParameter(popularCategory0, "<set-?>");
        this.category = popularCategory0;
    }

    public final void setPopularPage(PopularPage popularPage0) {
        A.checkNotNullParameter(popularPage0, "popularPage");
        this.totalCount = popularPage0.totalCount;
        this.cards = popularPage0.cards;
        this.category = popularPage0.category;
    }

    public final void setTotalCount(int v) {
        this.totalCount = v;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "PopularPage(totalCount=" + this.totalCount + ", cards=" + this.cards + ", category=" + this.category + ")";
    }
}

