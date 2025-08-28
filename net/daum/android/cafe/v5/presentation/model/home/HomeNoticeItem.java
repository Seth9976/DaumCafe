package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.InitNotice;
import net.daum.android.cafe.v5.domain.model.home.HomeNoticeItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeNoticeItem;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHeaderItem;", "title", "", "permLink", "notice", "Lnet/daum/android/cafe/model/InitNotice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/InitNotice;)V", "getTitle", "()Ljava/lang/String;", "getPermLink", "getNotice", "()Lnet/daum/android/cafe/model/InitNotice;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeNoticeItem implements HomeHeaderItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeNoticeItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeNoticeItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeNoticeItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeNoticeItemModel)a0));
        }

        public HomeNoticeItem from(HomeNoticeItemModel homeNoticeItemModel0) {
            A.checkNotNullParameter(homeNoticeItemModel0, "model");
            return new HomeNoticeItem(homeNoticeItemModel0.getTitle(), homeNoticeItemModel0.getPermLink(), homeNoticeItemModel0.getNotice());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final InitNotice notice;
    private final String permLink;
    private final String title;

    static {
        HomeNoticeItem.Companion = new Companion(null);
        HomeNoticeItem.$stable = 8;
    }

    public HomeNoticeItem(String s, String s1, InitNotice initNotice0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "permLink");
        A.checkNotNullParameter(initNotice0, "notice");
        super();
        this.title = s;
        this.permLink = s1;
        this.notice = initNotice0;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.permLink;
    }

    public final InitNotice component3() {
        return this.notice;
    }

    public final HomeNoticeItem copy(String s, String s1, InitNotice initNotice0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "permLink");
        A.checkNotNullParameter(initNotice0, "notice");
        return new HomeNoticeItem(s, s1, initNotice0);
    }

    public static HomeNoticeItem copy$default(HomeNoticeItem homeNoticeItem0, String s, String s1, InitNotice initNotice0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeNoticeItem0.title;
        }
        if((v & 2) != 0) {
            s1 = homeNoticeItem0.permLink;
        }
        if((v & 4) != 0) {
            initNotice0 = homeNoticeItem0.notice;
        }
        return homeNoticeItem0.copy(s, s1, initNotice0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeNoticeItem)) {
            return false;
        }
        if(!A.areEqual(this.title, ((HomeNoticeItem)object0).title)) {
            return false;
        }
        return A.areEqual(this.permLink, ((HomeNoticeItem)object0).permLink) ? A.areEqual(this.notice, ((HomeNoticeItem)object0).notice) : false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public String getContentType() {
        return super.getContentType();
    }

    public final InitNotice getNotice() {
        return this.notice;
    }

    public final String getPermLink() {
        return this.permLink;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override  // net.daum.android.cafe.v5.presentation.model.home.HomeItem
    public boolean hasBottomSpace() {
        return super.hasBottomSpace();
    }

    @Override
    public int hashCode() {
        return this.notice.hashCode() + j0.e(this.title.hashCode() * 0x1F, 0x1F, this.permLink);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HomeNoticeItem(title=", this.title, ", permLink=", this.permLink, ", notice=");
        stringBuilder0.append(this.notice);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

