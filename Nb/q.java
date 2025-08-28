package Nb;

import Fa.v;
import Ob.m;
import android.app.Activity;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.PickerOpener.Requester;
import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.i;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorUploadableType;

public final class q extends Requester {
    public final i a;
    public final VideoPluginSpec b;

    public q(VideoPluginSpec videoPluginSpec0, i i0) {
        this.a = i0;
        this.b = videoPluginSpec0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.PickerOpener$Requester
    public void openPicker(Activity activity0, EventFlow eventFlow0) {
        A.checkNotNullParameter(activity0, "activity");
        if(activity0 instanceof m) {
            v v0 = new v(this.a, 2, activity0, this.b);
            m.requestAttachableCount$default(((m)activity0), KeditorUploadableType.VIDEO, null, null, v0, 6, null);
        }
    }
}

