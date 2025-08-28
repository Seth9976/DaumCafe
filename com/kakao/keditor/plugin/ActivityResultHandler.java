package com.kakao.keditor.plugin;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import j.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u00022\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001A\u00020\u00072\u0006\u0010\u000B\u001A\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\'\u0010\u000F\u001A\u0004\u0018\u00010\u0007*\u00020\u000E2\u0006\u0010\u0004\u001A\u00020\u00022\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000F\u0010\u0010J+\u0010\u0012\u001A\u0004\u0018\u00010\u0007*\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010\u0004\u001A\u00020\u00022\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/plugin/ActivityResultHandler;", "", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "Lkotlin/L;", "onActivityResult", "(IILandroid/content/Intent;)V", "Ll/w;", "activity", "registerForActivityResult", "(Ll/w;)V", "Lcom/kakao/keditor/plugin/PickerSupporter;", "onPickerActivityResult", "(Lcom/kakao/keditor/plugin/PickerSupporter;ILandroid/content/Intent;)Lkotlin/L;", "Lcom/kakao/keditor/plugin/EditorSupporter;", "onEditorActivityResult", "(Lcom/kakao/keditor/plugin/EditorSupporter;ILandroid/content/Intent;)Lkotlin/L;", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ActivityResultHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onActivityResult(ActivityResultHandler activityResultHandler0, int v, int v1, Intent intent0) {
            if(activityResultHandler0 instanceof PickerSupporter && ((PickerSupporter)activityResultHandler0).getPickerOpener() instanceof Requester && v == ((PickerSupporter)activityResultHandler0).getPickerRequestCode()) {
                activityResultHandler0.onPickerActivityResult(((PickerSupporter)activityResultHandler0), v1, intent0);
            }
            if(activityResultHandler0 instanceof EditorSupporter && ((EditorSupporter)activityResultHandler0).getEditorOpener() instanceof com.kakao.keditor.plugin.EditorOpener.Requester && v == ((EditorSupporter)activityResultHandler0).getEditorRequestCode()) {
                activityResultHandler0.onEditorActivityResult(((EditorSupporter)activityResultHandler0), v1, intent0);
            }
        }

        public static L onEditorActivityResult(ActivityResultHandler activityResultHandler0, EditorSupporter editorSupporter0, int v, Intent intent0) {
            A.checkNotNullParameter(editorSupporter0, "$receiver");
            EditorResultHandler editorResultHandler0 = editorSupporter0.getEditorResultHandler();
            if(editorResultHandler0 != null) {
                editorResultHandler0.onEditorResult(v, intent0);
                return L.INSTANCE;
            }
            return null;
        }

        public static L onPickerActivityResult(ActivityResultHandler activityResultHandler0, PickerSupporter pickerSupporter0, int v, Intent intent0) {
            A.checkNotNullParameter(pickerSupporter0, "$receiver");
            PickerResultHandler pickerResultHandler0 = pickerSupporter0.getPickerResultHandler();
            if(pickerResultHandler0 != null) {
                pickerResultHandler0.onPickerResult(v, intent0);
                return L.INSTANCE;
            }
            return null;
        }

        public static void registerForActivityResult(ActivityResultHandler activityResultHandler0, w w0) {
            A.checkNotNullParameter(w0, "activity");
            IntentLauncher editorOpener$IntentLauncher0 = null;
            if(activityResultHandler0 instanceof PickerSupporter) {
                PickerOpener pickerOpener0 = ((PickerSupporter)activityResultHandler0).getPickerOpener();
                com.kakao.keditor.plugin.PickerOpener.IntentLauncher pickerOpener$IntentLauncher0 = pickerOpener0 instanceof com.kakao.keditor.plugin.PickerOpener.IntentLauncher ? ((com.kakao.keditor.plugin.PickerOpener.IntentLauncher)pickerOpener0) : null;
                if(pickerOpener$IntentLauncher0 != null) {
                    pickerOpener$IntentLauncher0.setPickerResultLauncher(w0.registerForActivityResult(new p(), new a(activityResultHandler0, 0)));
                }
            }
            if(activityResultHandler0 instanceof EditorSupporter) {
                EditorOpener editorOpener0 = ((EditorSupporter)activityResultHandler0).getEditorOpener();
                if(editorOpener0 instanceof IntentLauncher) {
                    editorOpener$IntentLauncher0 = (IntentLauncher)editorOpener0;
                }
                if(editorOpener$IntentLauncher0 != null) {
                    editorOpener$IntentLauncher0.setEditorResultLauncher(w0.registerForActivityResult(new p(), new a(activityResultHandler0, 1)));
                }
            }
        }

        private static void registerForActivityResult$lambda$0(ActivityResultHandler activityResultHandler0, ActivityResult activityResult0) {
            A.checkNotNullParameter(activityResultHandler0, "this$0");
            activityResultHandler0.onPickerActivityResult(((PickerSupporter)activityResultHandler0), activityResult0.getResultCode(), activityResult0.getData());
        }

        private static void registerForActivityResult$lambda$1(ActivityResultHandler activityResultHandler0, ActivityResult activityResult0) {
            A.checkNotNullParameter(activityResultHandler0, "this$0");
            activityResultHandler0.onEditorActivityResult(((EditorSupporter)activityResultHandler0), activityResult0.getResultCode(), activityResult0.getData());
        }
    }

    void onActivityResult(int arg1, int arg2, Intent arg3);

    L onEditorActivityResult(EditorSupporter arg1, int arg2, Intent arg3);

    L onPickerActivityResult(PickerSupporter arg1, int arg2, Intent arg3);

    void registerForActivityResult(w arg1);
}

