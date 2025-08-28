package net.daum.android.cafe.activity.write.article.data;

import androidx.databinding.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.data.dto.ArticleForModify;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.util.p0;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.util.setting.SettingManager;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000E\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,J\u0006\u0010-\u001A\u00020.R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0003\u0010\u0007R\u001A\u0010\b\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\b\u0010\u0007\"\u0004\b\t\u0010\u0006R\u001A\u0010\n\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u0007\"\u0004\b\u000B\u0010\u0006R\u001A\u0010\f\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\u0006R\u001A\u0010\u000E\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0007\"\u0004\b\u0010\u0010\u0006R\u001A\u0010\u0011\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0007\"\u0004\b\u0013\u0010\u0006R\u001A\u0010\u0014\u001A\u00020\u0015X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001A\u0010\u001A\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u0007\"\u0004\b\u001C\u0010\u0006R\u001A\u0010\u001D\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001E\u0010\u0007\"\u0004\b\u001F\u0010\u0006R\u001A\u0010 \u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\u0006R\u001A\u0010#\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b$\u0010\u0007\"\u0004\b%\u0010\u0006R\u001A\u0010&\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\'\u0010\u0007\"\u0004\b(\u0010\u0006¨\u00060"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/Setting;", "Ljava/io/Serializable;", "Landroidx/databinding/BaseObservable;", "isPublicCafe", "", "<init>", "(Z)V", "()Z", "isReadOnlyMode", "setReadOnlyMode", "isScrapped", "setScrapped", "isReply", "setReply", "scrap", "getScrap", "setScrap", "copy", "getCopy", "setCopy", "photoSize", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "getPhotoSize", "()Lnet/daum/android/cafe/util/setting/PhotoSize;", "setPhotoSize", "(Lnet/daum/android/cafe/util/setting/PhotoSize;)V", "searchOpen", "getSearchOpen", "setSearchOpen", "guestOpen", "getGuestOpen", "setGuestOpen", "notice", "getNotice", "setNotice", "allNotice", "getAllNotice", "setAllNotice", "mustreadnoti", "getMustreadnoti", "setMustreadnoti", "change", "", "board", "Lnet/daum/android/cafe/model/Board;", "getResizeWidth", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Setting extends a implements Serializable {
    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\b\u001A\u00020\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/data/Setting$Companion;", "", "<init>", "()V", "newInstance", "Lnet/daum/android/cafe/activity/write/article/data/Setting;", "isPublicCafe", "", "articleForUpdate", "Lnet/daum/android/cafe/activity/write/article/data/dto/ArticleForModify;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Setting newInstance(ArticleForModify articleForModify0) {
            A.checkNotNullParameter(articleForModify0, "articleForUpdate");
            Setting setting0 = new Setting(articleForModify0.cafeInfo.getPublic(), null);
            setting0.setReadOnlyMode(articleForModify0.isNotMineButManagerOrAdmin());
            setting0.setScrapped(articleForModify0.isScrapped());
            Boolean boolean0 = articleForModify0.isReply();
            A.checkNotNullExpressionValue(boolean0, "isReply(...)");
            setting0.setReply(boolean0.booleanValue());
            setting0.setNotice(articleForModify0.notice);
            setting0.setMustreadnoti(articleForModify0.mustreadnoti);
            setting0.setAllNotice(articleForModify0.isHomeNotice());
            setting0.setScrap(articleForModify0.scrap);
            setting0.setCopy(articleForModify0.copy);
            setting0.setSearchOpen(articleForModify0.searchopenyn);
            setting0.setGuestOpen(articleForModify0.guestopenyn);
            return setting0;
        }

        public final Setting newInstance(boolean z) {
            return new Setting(z, null);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private boolean allNotice;
    private boolean copy;
    private boolean guestOpen;
    private final boolean isPublicCafe;
    private boolean isReadOnlyMode;
    private boolean isReply;
    private boolean isScrapped;
    private boolean mustreadnoti;
    private boolean notice;
    private PhotoSize photoSize;
    private boolean scrap;
    private boolean searchOpen;

    static {
        Setting.Companion = new Companion(null);
        Setting.$stable = 8;
    }

    private Setting(boolean z) {
        super();
        this.isPublicCafe = z;
        this.scrap = SettingManager.isWriteScrapSetting();
        this.copy = SettingManager.isWriteCopySetting();
        this.photoSize = SettingManager.getWriteAttachImageSetting();
    }

    public Setting(boolean z, s s0) {
        this(z);
    }

    public final void change(Board board0) {
        A.checkNotNullParameter(board0, "board");
        this.notice = false;
        this.allNotice = false;
        this.mustreadnoti = false;
        if(board0.isAnonymous()) {
            this.searchOpen = false;
            this.guestOpen = false;
            return;
        }
        if(board0.isUseArticleSearchConf()) {
            boolean z = p0.checkReadPermissionLevel(board0, 5);
            boolean z1 = p0.checkReadPermissionLevel(board0, 22, 0x1F);
            boolean z2 = p0.checkReadPermissionLevel(board0, 0x20);
            if(z) {
                this.searchOpen = true;
                this.guestOpen = true;
                return;
            }
            if(z1) {
                this.searchOpen = true;
                this.guestOpen = false;
                return;
            }
            if(z2) {
                this.searchOpen = false;
                this.guestOpen = false;
            }
        }
        else {
            this.searchOpen = board0.isSearchOpen();
            this.guestOpen = false;
        }
    }

    public final boolean getAllNotice() {
        return this.allNotice;
    }

    public final boolean getCopy() {
        return this.copy;
    }

    public final boolean getGuestOpen() {
        return this.guestOpen;
    }

    public final boolean getMustreadnoti() {
        return this.mustreadnoti;
    }

    public final boolean getNotice() {
        return this.notice;
    }

    public final PhotoSize getPhotoSize() {
        return this.photoSize;
    }

    public final int getResizeWidth() {
        return this.photoSize.getSize();
    }

    public final boolean getScrap() {
        return this.scrap;
    }

    public final boolean getSearchOpen() {
        return this.searchOpen;
    }

    public final boolean isPublicCafe() {
        return this.isPublicCafe;
    }

    public final boolean isReadOnlyMode() {
        return this.isReadOnlyMode;
    }

    public final boolean isReply() {
        return this.isReply;
    }

    public final boolean isScrapped() {
        return this.isScrapped;
    }

    public final void setAllNotice(boolean z) {
        this.allNotice = z;
    }

    public final void setCopy(boolean z) {
        this.copy = z;
    }

    public final void setGuestOpen(boolean z) {
        this.guestOpen = z;
    }

    public final void setMustreadnoti(boolean z) {
        this.mustreadnoti = z;
    }

    public final void setNotice(boolean z) {
        this.notice = z;
    }

    public final void setPhotoSize(PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "<set-?>");
        this.photoSize = photoSize0;
    }

    public final void setReadOnlyMode(boolean z) {
        this.isReadOnlyMode = z;
    }

    public final void setReply(boolean z) {
        this.isReply = z;
    }

    public final void setScrap(boolean z) {
        this.scrap = z;
    }

    public final void setScrapped(boolean z) {
        this.isScrapped = z;
    }

    public final void setSearchOpen(boolean z) {
        this.searchOpen = z;
    }
}

