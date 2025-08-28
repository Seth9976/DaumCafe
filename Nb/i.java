package Nb;

import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.kphotopicker.PhotoEditor;
import kotlin.jvm.internal.A;

public abstract class i {
    public static final void setKeditorImageGridConfigs(ImageGridPluginSpec imageGridPluginSpec0, net.daum.android.cafe.external.editor.i i0, PhotoEditor photoEditor0) {
        A.checkNotNullParameter(imageGridPluginSpec0, "<this>");
        A.checkNotNullParameter(i0, "photoPicker");
        A.checkNotNullParameter(photoEditor0, "photoEditor");
        imageGridPluginSpec0.setCellPickerOpener(new e(imageGridPluginSpec0, i0));
        imageGridPluginSpec0.setCellEditorOpener(new g(photoEditor0, imageGridPluginSpec0));
        imageGridPluginSpec0.setCellEditorResultHandler(new h(photoEditor0, imageGridPluginSpec0));
    }
}

