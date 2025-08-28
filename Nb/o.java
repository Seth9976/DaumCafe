package Nb;

import Bc.c;
import android.app.Activity;
import com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener.Requester;
import com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.f;
import net.daum.android.cafe.external.editor.i;

public final class o extends Requester {
    public final i a;
    public final PollPluginSpec b;

    public o(PollPluginSpec pollPluginSpec0, i i0) {
        this.a = i0;
        this.b = pollPluginSpec0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.poll.PollImagePickerOpener$Requester
    public void openPollImagePicker(Activity activity0, List list0, List list1) {
        A.checkNotNullParameter(activity0, "pollCreatorActivity");
        A.checkNotNullParameter(list1, "currentPollImages");
        c c0 = new c(5, this.a, this.b);
        activity0.startActivityForResult(((f)this.a).newIntent(activity0, 1, c0), this.b.getPollImagePickerRequestCode());
    }
}

