package com.kakao.keditor.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.event.EventFlow;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J-\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\b\u001A\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000BR\u001C\u0010\u0011\u001A\u00020\f8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R$\u0010\u0017\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00128&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u001D\u001A\u0004\u0018\u00010\u00188&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001C¨\u0006\u001E"}, d2 = {"Lcom/kakao/keditor/plugin/EditorSupporter;", "Lcom/kakao/keditor/KeditorItem;", "T", "", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/event/EventFlow;", "flow", "item", "Lkotlin/L;", "openEditor", "(Landroid/app/Activity;Lcom/kakao/keditor/event/EventFlow;Lcom/kakao/keditor/KeditorItem;)V", "", "getEditorRequestCode", "()I", "setEditorRequestCode", "(I)V", "editorRequestCode", "Lcom/kakao/keditor/plugin/EditorOpener;", "getEditorOpener", "()Lcom/kakao/keditor/plugin/EditorOpener;", "setEditorOpener", "(Lcom/kakao/keditor/plugin/EditorOpener;)V", "editorOpener", "Lcom/kakao/keditor/plugin/EditorResultHandler;", "getEditorResultHandler", "()Lcom/kakao/keditor/plugin/EditorResultHandler;", "setEditorResultHandler", "(Lcom/kakao/keditor/plugin/EditorResultHandler;)V", "editorResultHandler", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface EditorSupporter {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void openEditor(EditorSupporter editorSupporter0, Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
            A.checkNotNullParameter(activity0, "activity");
            if(editorSupporter0.getEditorOpener() instanceof Requester) {
                EditorOpener editorOpener0 = editorSupporter0.getEditorOpener();
                A.checkNotNull(editorOpener0, "null cannot be cast to non-null type com.kakao.keditor.plugin.EditorOpener.Requester<T of com.kakao.keditor.plugin.EditorSupporter>");
                ((Requester)editorOpener0).openEditor(activity0, eventFlow0, keditorItem0);
                return;
            }
            if(activity0 instanceof w) {
                EditorOpener editorOpener1 = editorSupporter0.getEditorOpener();
                A.checkNotNull(editorOpener1, "null cannot be cast to non-null type com.kakao.keditor.plugin.EditorOpener.IntentLauncher<T of com.kakao.keditor.plugin.EditorSupporter>");
                Intent intent0 = ((IntentLauncher)editorOpener1).getEditorIntent(((w)activity0), keditorItem0);
                if(intent0 != null) {
                    f f0 = ((IntentLauncher)editorOpener1).getEditorResultLauncher();
                    if(f0 != null) {
                        f0.launch(intent0);
                    }
                }
            }
        }

        public static void openEditor$default(EditorSupporter editorSupporter0, Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openEditor");
            }
            if((v & 2) != 0) {
                eventFlow0 = null;
            }
            editorSupporter0.openEditor(activity0, eventFlow0, keditorItem0);
        }
    }

    EditorOpener getEditorOpener();

    int getEditorRequestCode();

    EditorResultHandler getEditorResultHandler();

    void openEditor(Activity arg1, EventFlow arg2, KeditorItem arg3);

    void setEditorOpener(EditorOpener arg1);

    void setEditorRequestCode(int arg1);

    void setEditorResultHandler(EditorResultHandler arg1);
}

