package net.daum.android.cafe.model.popular;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001A\u00020\u0015HÖ\u0001J\t\u0010$\u001A\u00020\u0003HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001C\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001A\u00020\u00158F¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001A\u00020\u00198F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u001B¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/model/popular/PopularCard;", "Ljava/io/Serializable;", "type", "", "content", "Lnet/daum/android/cafe/model/popular/PopularContent;", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/model/popular/PopularContent;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getContent", "()Lnet/daum/android/cafe/model/popular/PopularContent;", "cafeAdState", "Lnet/daum/android/cafe/v5/presentation/screen/composable/ad/CafeAdState;", "getCafeAdState", "()Lnet/daum/android/cafe/v5/presentation/screen/composable/ad/CafeAdState;", "setCafeAdState", "(Lnet/daum/android/cafe/v5/presentation/screen/composable/ad/CafeAdState;)V", "viewType", "", "getViewType", "()I", "cardType", "Lnet/daum/android/cafe/model/popular/PopularCardType;", "getCardType", "()Lnet/daum/android/cafe/model/popular/PopularCardType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularCard implements Serializable {
    public static final int $stable = 8;
    private i cafeAdState;
    private final PopularContent content;
    private String type;

    public PopularCard(String s, PopularContent popularContent0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(popularContent0, "content");
        super();
        this.type = s;
        this.content = popularContent0;
    }

    public final String component1() {
        return this.type;
    }

    public final PopularContent component2() {
        return this.content;
    }

    public final PopularCard copy(String s, PopularContent popularContent0) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(popularContent0, "content");
        return new PopularCard(s, popularContent0);
    }

    public static PopularCard copy$default(PopularCard popularCard0, String s, PopularContent popularContent0, int v, Object object0) {
        if((v & 1) != 0) {
            s = popularCard0.type;
        }
        if((v & 2) != 0) {
            popularContent0 = popularCard0.content;
        }
        return popularCard0.copy(s, popularContent0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PopularCard)) {
            return false;
        }
        return A.areEqual(this.type, ((PopularCard)object0).type) ? A.areEqual(this.content, ((PopularCard)object0).content) : false;
    }

    public final i getCafeAdState() {
        return this.cafeAdState;
    }

    public final PopularCardType getCardType() {
        return PopularCardType.Companion.byType(this.type);
    }

    public final PopularContent getContent() {
        return this.content;
    }

    public final String getType() {
        return this.type;
    }

    public final int getViewType() {
        PopularCardType popularCardType0 = PopularCardType.Companion.byType(this.type);
        if(popularCardType0 == PopularCardType.TYPE_ARTICLE && !this.content.hasThumb()) {
            popularCardType0 = PopularCardType.TYPE_ARTICLE_NOIMAGE;
        }
        return popularCardType0.getViewType();
    }

    @Override
    public int hashCode() {
        return this.content.hashCode() + this.type.hashCode() * 0x1F;
    }

    public final void setCafeAdState(i i0) {
        this.cafeAdState = i0;
    }

    public final void setType(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.type = s;
    }

    @Override
    public String toString() {
        return "PopularCard(type=" + this.type + ", content=" + this.content + ")";
    }
}

