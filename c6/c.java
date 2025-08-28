package C6;

import B6.e;
import O6.a;
import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.emoticon.activity.EmoticonSettingActivity;
import kotlin.jvm.internal.A;

public final class c implements View.OnClickListener {
    public final EmoticonSettingActivity b;

    public c(EmoticonSettingActivity emoticonSettingActivity0) {
        super();
        this.b = emoticonSettingActivity0;
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        EmoticonSettingActivity emoticonSettingActivity0 = this.b;
        if(A.areEqual(EmoticonSettingActivity.access$getBinding$p(emoticonSettingActivity0).radioEdit, view0)) {
            a a0 = EmoticonSettingActivity.access$getBinding$p(emoticonSettingActivity0);
            A.checkNotNullExpressionValue(a0.container, "binding.container");
            a0.container.setCurrentItem(0);
            return;
        }
        if(A.areEqual(EmoticonSettingActivity.access$getBinding$p(emoticonSettingActivity0).radioDownload, view0)) {
            a a1 = EmoticonSettingActivity.access$getBinding$p(emoticonSettingActivity0);
            A.checkNotNullExpressionValue(a1.container, "binding.container");
            a1.container.setCurrentItem(1);
            EmoticonSettingActivity.access$startDownloadRefreshing(emoticonSettingActivity0);
            return;
        }
        A.checkNotNullExpressionValue(view0, "v");
        if(view0.getId() == e.rl_back) {
            emoticonSettingActivity0.onBackPressed();
            return;
        }
        if(view0.getId() == e.rl_go_store) {
            com.kakao.emoticon.util.e.goToEmoticonStoreAlert(emoticonSettingActivity0, emoticonSettingActivity0.getPackageName(), "my");
        }
    }
}

