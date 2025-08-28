package net.daum.android.cafe.activity.photo;

import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class i implements z {
    public final PickPhotoActivity a;

    public i(PickPhotoActivity pickPhotoActivity0) {
        super();
        this.a = pickPhotoActivity0;
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onFailed(int v) {
        Intent intent0 = new Intent();
        intent0.putExtra("pickerErrorCode", v);
        this.a.setResult(0, intent0);
        this.a.finish();
    }

    @Override  // net.daum.android.cafe.activity.photo.z
    public void onSucceed(List list0, List list1) {
        A.checkNotNullParameter(list0, "urlList");
        A.checkNotNullParameter(list1, "pickPhotoExtras");
        ArrayList arrayList0 = new ArrayList(list0);
        Intent intent0 = new Intent();
        intent0.putStringArrayListExtra("RESULT", arrayList0);
        intent0.putParcelableArrayListExtra("RESULT_KEY_WITH_PROPS", new ArrayList(list1));
        this.a.setResult(-1, intent0);
        this.a.finish();
    }
}

