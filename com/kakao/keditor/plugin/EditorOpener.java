package com.kakao.keditor.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.event.EventFlow;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l.w;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/EditorOpener;", "T", "Lcom/kakao/keditor/KeditorItem;", "", "()V", "IntentLauncher", "Requester", "Lcom/kakao/keditor/plugin/EditorOpener$IntentLauncher;", "Lcom/kakao/keditor/plugin/EditorOpener$Requester;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class EditorOpener {
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001A\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001A\u00020\u00062\b\u0010\b\u001A\u0004\u0018\u00018\u0001H&¢\u0006\u0004\b\n\u0010\u000BR*\u0010\r\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\f8\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\r\u0010\u000E\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/keditor/plugin/EditorOpener$IntentLauncher;", "Lcom/kakao/keditor/KeditorItem;", "T", "Lcom/kakao/keditor/plugin/EditorOpener;", "<init>", "()V", "Ll/w;", "activity", "item", "Landroid/content/Intent;", "getEditorIntent", "(Ll/w;Lcom/kakao/keditor/KeditorItem;)Landroid/content/Intent;", "Landroidx/activity/result/f;", "editorResultLauncher", "Landroidx/activity/result/f;", "getEditorResultLauncher", "()Landroidx/activity/result/f;", "setEditorResultLauncher", "(Landroidx/activity/result/f;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class IntentLauncher extends EditorOpener {
        private f editorResultLauncher;

        public IntentLauncher() {
            super(null);
        }

        public abstract Intent getEditorIntent(w arg1, KeditorItem arg2);

        public f getEditorResultLauncher() {
            return this.editorResultLauncher;
        }

        public void setEditorResultLauncher(f f0) {
            this.editorResultLauncher = f0;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\n\u001A\u0004\u0018\u00018\u0001H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/keditor/plugin/EditorOpener$Requester;", "Lcom/kakao/keditor/KeditorItem;", "T", "Lcom/kakao/keditor/plugin/EditorOpener;", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/event/EventFlow;", "flow", "item", "Lkotlin/L;", "openEditor", "(Landroid/app/Activity;Lcom/kakao/keditor/event/EventFlow;Lcom/kakao/keditor/KeditorItem;)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static abstract class Requester extends EditorOpener {
        public Requester() {
            super(null);
        }

        public abstract void openEditor(Activity arg1, EventFlow arg2, KeditorItem arg3);

        public static void openEditor$default(Requester editorOpener$Requester0, Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openEditor");
            }
            if((v & 2) != 0) {
                eventFlow0 = null;
            }
            editorOpener$Requester0.openEditor(activity0, eventFlow0, keditorItem0);
        }
    }

    private EditorOpener() {
        super();
    }

    public EditorOpener(s s0) {
        this();
    }
}

