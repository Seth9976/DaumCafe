package net.daum.android.cafe.activity.write.article.setting;

import androidx.lifecycle.D0;
import androidx.lifecycle.r0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.Setting;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;
import net.daum.android.cafe.util.setting.PhotoSize;

public final class e extends D0 {
    public static final int $stable = 8;
    public final Board e;
    public final Member f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public PhotoSize r;

    public e(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        Object object0 = r00.get("WRITE_ARTICLE_SETTING_BOARD");
        A.checkNotNull(object0);
        this.e = (Board)object0;
        Object object1 = r00.get("WRITE_ARTICLE_SETTING_MEMBER");
        A.checkNotNull(object1);
        this.f = (Member)object1;
        Object object2 = r00.get("WRITE_ARTICLE_SETTING_INFO");
        A.checkNotNull(object2);
        this.g = ((Setting)object2).isPublicCafe();
        this.h = ((Setting)object2).isReply();
        this.i = ((Setting)object2).isScrapped();
        this.j = ((Setting)object2).isReadOnlyMode();
        this.k = ((Setting)object2).getNotice();
        this.l = ((Setting)object2).getAllNotice();
        this.m = ((Setting)object2).getMustreadnoti();
        this.n = ((Setting)object2).getScrap();
        this.o = ((Setting)object2).getCopy();
        this.p = ((Setting)object2).getSearchOpen();
        this.q = ((Setting)object2).getGuestOpen();
        this.r = ((Setting)object2).getPhotoSize();
    }

    public final boolean getAllNotice() {
        return this.l;
    }

    public final Board getBoard() {
        return this.e;
    }

    public final boolean getCopy() {
        return this.o;
    }

    public final boolean getGuestOpen() {
        return this.q;
    }

    public final Member getMember() {
        return this.f;
    }

    public final boolean getMustReadNotice() {
        return this.m;
    }

    public final boolean getNotice() {
        return this.k;
    }

    public final PhotoSize getPhotoSize() {
        return this.r;
    }

    public final Setting getResult() {
        Setting setting0 = Setting.Companion.newInstance(this.g);
        setting0.setReply(this.h);
        setting0.setReadOnlyMode(this.j);
        setting0.setScrapped(this.i);
        setting0.setNotice(this.k);
        setting0.setAllNotice(this.l);
        setting0.setMustreadnoti(this.m);
        setting0.setScrap(this.n);
        setting0.setCopy(this.o);
        setting0.setSearchOpen(this.p);
        setting0.setGuestOpen(this.q);
        setting0.setPhotoSize(this.r);
        return setting0;
    }

    public final boolean getScrap() {
        return this.n;
    }

    public final boolean getSearchOpen() {
        return this.p;
    }

    public final boolean isPublicCafe() {
        return this.g;
    }

    public final boolean isReadOnlyMode() {
        return this.j;
    }

    public final boolean isReply() {
        return this.h;
    }

    public final boolean isScrapped() {
        return this.i;
    }

    // 去混淆评级： 低(20)
    public final boolean isSearchAllowBoard() {
        return this.e.isSearchOpen() && !this.e.isUseArticleSearchConf();
    }

    public final void setAllNotice(boolean z) {
        this.l = z;
    }

    public final void setCopy(boolean z) {
        this.o = z;
    }

    public final void setGuestOpen(boolean z) {
        this.q = z;
    }

    public final void setMustReadNotice(boolean z) {
        this.m = z;
    }

    public final void setNotice(boolean z) {
        this.k = z;
    }

    public final void setPhotoSize(PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "<set-?>");
        this.r = photoSize0;
    }

    public final void setScrap(boolean z) {
        this.n = z;
    }

    public final void setSearchOpen(boolean z) {
        this.p = z;
    }
}

