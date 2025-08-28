package Nb;

import com.kakao.keditor.plugin.pluginspec.file.FilePluginSpec;
import kotlin.jvm.internal.A;

public abstract class c {
    public static final void setKeditorFileConfigs(FilePluginSpec filePluginSpec0) {
        A.checkNotNullParameter(filePluginSpec0, "<this>");
        filePluginSpec0.setPickerOpener(new a());  // 初始化器: Lcom/kakao/keditor/plugin/PickerOpener$IntentLauncher;-><init>()V
        filePluginSpec0.setPickerResultHandler(new b(filePluginSpec0));
    }
}

