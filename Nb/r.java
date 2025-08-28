package Nb;

import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.i;

public abstract class r {
    public static final void setKeditorVideoConfigs(VideoPluginSpec videoPluginSpec0, i i0) {
        A.checkNotNullParameter(videoPluginSpec0, "<this>");
        A.checkNotNullParameter(i0, "photoPicker");
        videoPluginSpec0.setPickerOpener(new q(videoPluginSpec0, i0));
    }
}

