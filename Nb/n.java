package Nb;

import Ob.b;
import android.content.Intent;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.EditorOpener.IntentLauncher;
import com.kakao.keditor.plugin.itemspec.poll.PollItem;
import kotlin.jvm.internal.A;
import l.w;

public final class n extends IntentLauncher {
    public final IntentLauncher a;

    public n(IntentLauncher editorOpener$IntentLauncher0) {
        this.a = editorOpener$IntentLauncher0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.EditorOpener$IntentLauncher
    public Intent getEditorIntent(w w0, KeditorItem keditorItem0) {
        return this.getEditorIntent(w0, ((PollItem)keditorItem0));
    }

    public Intent getEditorIntent(w w0, PollItem pollItem0) {
        A.checkNotNullParameter(w0, "activity");
        if(pollItem0 != null || w0 instanceof b && ((b)w0).checkNewPollAttachAvailable()) {
            return this.a == null ? null : this.a.getEditorIntent(w0, pollItem0);
        }
        return null;
    }
}

