package Nb;

import com.kakao.keditor.plugin.EditorOpener.IntentLauncher;
import com.kakao.keditor.plugin.EditorOpener;
import com.kakao.keditor.plugin.pluginspec.poll.PollPluginSpec;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.i;

public abstract class p {
    public static final void setKeditorPollConfigs(PollPluginSpec pollPluginSpec0, i i0) {
        A.checkNotNullParameter(pollPluginSpec0, "<this>");
        A.checkNotNullParameter(i0, "photoPicker");
        EditorOpener editorOpener0 = pollPluginSpec0.getEditorOpener();
        pollPluginSpec0.setEditorOpener(new n((editorOpener0 instanceof IntentLauncher ? ((IntentLauncher)editorOpener0) : null)));
        pollPluginSpec0.setPollImagePickerOpener(new o(pollPluginSpec0, i0));
    }
}

