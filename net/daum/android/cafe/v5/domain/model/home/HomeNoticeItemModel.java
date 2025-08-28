package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.InitNotice;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\t\u0010\u000F\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001A\u00020\u0006HÆ\u0003J\'\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeNoticeItemModel;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHeaderItemModel;", "title", "", "permLink", "notice", "Lnet/daum/android/cafe/model/InitNotice;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/model/InitNotice;)V", "getTitle", "()Ljava/lang/String;", "getPermLink", "getNotice", "()Lnet/daum/android/cafe/model/InitNotice;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeNoticeItemModel implements HomeHeaderItemModel {
    public static final int $stable = 8;
    private final InitNotice notice;
    private final String permLink;
    private final String title;

    public HomeNoticeItemModel(String s, String s1, InitNotice initNotice0) {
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

    public final HomeNoticeItemModel copy(String s, String s1, InitNotice initNotice0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "permLink");
        A.checkNotNullParameter(initNotice0, "notice");
        return new HomeNoticeItemModel(s, s1, initNotice0);
    }

    public static HomeNoticeItemModel copy$default(HomeNoticeItemModel homeNoticeItemModel0, String s, String s1, InitNotice initNotice0, int v, Object object0) {
        if((v & 1) != 0) {
            s = homeNoticeItemModel0.title;
        }
        if((v & 2) != 0) {
            s1 = homeNoticeItemModel0.permLink;
        }
        if((v & 4) != 0) {
            initNotice0 = homeNoticeItemModel0.notice;
        }
        return homeNoticeItemModel0.copy(s, s1, initNotice0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeNoticeItemModel)) {
            return false;
        }
        if(!A.areEqual(this.title, ((HomeNoticeItemModel)object0).title)) {
            return false;
        }
        return A.areEqual(this.permLink, ((HomeNoticeItemModel)object0).permLink) ? A.areEqual(this.notice, ((HomeNoticeItemModel)object0).notice) : false;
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

    @Override
    public int hashCode() {
        return this.notice.hashCode() + j0.e(this.title.hashCode() * 0x1F, 0x1F, this.permLink);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("HomeNoticeItemModel(title=", this.title, ", permLink=", this.permLink, ", notice=");
        stringBuilder0.append(this.notice);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

