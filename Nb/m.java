package Nb;

import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.kphotopicker.PhotoEditor;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.i;

public abstract class m {
    public static final void setKeditorImageConfigs(ImagePluginSpec imagePluginSpec0, i i0, PhotoEditor photoEditor0) {
        A.checkNotNullParameter(imagePluginSpec0, "<this>");
        A.checkNotNullParameter(i0, "photoPicker");
        A.checkNotNullParameter(photoEditor0, "photoEditor");
        imagePluginSpec0.setPickerOpener(new j(i0, imagePluginSpec0));
        imagePluginSpec0.setEditorOpener(new k(photoEditor0, imagePluginSpec0));
        imagePluginSpec0.setEditorResultHandler(new l(photoEditor0));
    }
}

