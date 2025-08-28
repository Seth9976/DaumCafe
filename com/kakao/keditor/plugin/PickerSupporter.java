package com.kakao.keditor.plugin;

import android.app.Activity;
import android.content.Intent;
import androidx.activity.result.f;
import com.kakao.keditor.event.EventFlow;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.w;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0003\u001A\u00020\u00022\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001C\u0010\u000E\u001A\u00020\t8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001E\u0010\u0014\u001A\u0004\u0018\u00010\u000F8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001E\u0010\u001A\u001A\u0004\u0018\u00010\u00158&@&X¦\u000E¢\u0006\f\u001A\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/keditor/plugin/PickerSupporter;", "", "Landroid/app/Activity;", "activity", "Lcom/kakao/keditor/event/EventFlow;", "flow", "Lkotlin/L;", "openPicker", "(Landroid/app/Activity;Lcom/kakao/keditor/event/EventFlow;)V", "", "getPickerRequestCode", "()I", "setPickerRequestCode", "(I)V", "pickerRequestCode", "Lcom/kakao/keditor/plugin/PickerOpener;", "getPickerOpener", "()Lcom/kakao/keditor/plugin/PickerOpener;", "setPickerOpener", "(Lcom/kakao/keditor/plugin/PickerOpener;)V", "pickerOpener", "Lcom/kakao/keditor/plugin/PickerResultHandler;", "getPickerResultHandler", "()Lcom/kakao/keditor/plugin/PickerResultHandler;", "setPickerResultHandler", "(Lcom/kakao/keditor/plugin/PickerResultHandler;)V", "pickerResultHandler", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface PickerSupporter {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void openPicker(PickerSupporter pickerSupporter0, Activity activity0, EventFlow eventFlow0) {
            A.checkNotNullParameter(activity0, "activity");
            PickerOpener pickerOpener0 = pickerSupporter0.getPickerOpener();
            if(pickerOpener0 instanceof Requester) {
                ((Requester)pickerOpener0).openPicker(activity0, eventFlow0);
                return;
            }
            if(activity0 instanceof w && pickerOpener0 instanceof IntentLauncher) {
                Intent intent0 = ((IntentLauncher)pickerOpener0).getPickerIntent(((w)activity0));
                if(intent0 != null) {
                    f f0 = ((IntentLauncher)pickerOpener0).getPickerResultLauncher();
                    if(f0 != null) {
                        f0.launch(intent0);
                    }
                }
            }
        }

        public static void openPicker$default(PickerSupporter pickerSupporter0, Activity activity0, EventFlow eventFlow0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openPicker");
            }
            if((v & 2) != 0) {
                eventFlow0 = null;
            }
            pickerSupporter0.openPicker(activity0, eventFlow0);
        }
    }

    PickerOpener getPickerOpener();

    int getPickerRequestCode();

    PickerResultHandler getPickerResultHandler();

    void openPicker(Activity arg1, EventFlow arg2);

    void setPickerOpener(PickerOpener arg1);

    void setPickerRequestCode(int arg1);

    void setPickerResultHandler(PickerResultHandler arg1);
}

