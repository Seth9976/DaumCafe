package net.daum.android.cafe.v5.presentation.screen.otable.write.setting;

import androidx.lifecycle.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.otable.write.PostSetting;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\r\u001A\u00020\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R$\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0011\u001A\u00020\u00128F@FX\u0086\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00120\u0018¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0019R$\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0011\u001A\u00020\u001A8F@FX\u0086\u000E¢\u0006\f\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR\u0017\u0010 \u001A\b\u0012\u0004\u0012\u00020\u001A0\u0018¢\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0019¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/setting/OtableWriteSettingViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "postSetting", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;", "getPostSetting", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/PostSetting;", "value", "", "isAllowCopy", "()Z", "setAllowCopy", "(Z)V", "isAllowCopyLiveData", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "photoSize", "getPhotoSize", "()Lnet/daum/android/cafe/util/setting/PhotoSize;", "setPhotoSize", "(Lnet/daum/android/cafe/util/setting/PhotoSize;)V", "photoSizeLiveData", "getPhotoSizeLiveData", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class h extends CafeStateViewModel {
    public static final int $stable = 8;
    public final TableType r;
    public final PostSetting s;
    public final t t;
    public final t u;

    public h(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        this.r = (TableType)r00.get("TABLE_TYPE");
        Object object0 = r00.get("POST_SETTING");
        A.checkNotNull(object0);
        this.s = (PostSetting)object0;
        Boolean boolean0 = Boolean.valueOf(((PostSetting)object0).isCopyAllowed());
        this.t = CafeFlow.Companion.stateFlow(boolean0);
        PhotoSize photoSize0 = this.getPhotoSize();
        this.u = CafeFlow.Companion.stateFlow(photoSize0);
    }

    public final PhotoSize getPhotoSize() {
        return this.s.getPhotoSize();
    }

    public final t getPhotoSizeLiveData() {
        return this.u;
    }

    public final PostSetting getPostSetting() {
        return this.s;
    }

    public final TableType getTableType() {
        return this.r;
    }

    public final boolean isAllowCopy() {
        return this.s.isCopyAllowed();
    }

    public final t isAllowCopyLiveData() {
        return this.t;
    }

    public final void setAllowCopy(boolean z) {
        this.s.setCopyAllowed(z);
        this.tryEmit(this.t, Boolean.valueOf(z));
    }

    public final void setPhotoSize(PhotoSize photoSize0) {
        A.checkNotNullParameter(photoSize0, "value");
        this.s.setPhotoSize(photoSize0);
        this.tryEmit(this.u, photoSize0);
    }
}

