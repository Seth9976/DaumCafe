package Nb;

import Fa.I;
import Ob.m;
import android.app.Activity;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener.Requester;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.i;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorUploadableType;

public final class e extends Requester {
    public final ImageGridPluginSpec a;
    public final i b;

    public e(ImageGridPluginSpec imageGridPluginSpec0, i i0) {
        this.a = imageGridPluginSpec0;
        this.b = i0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellPickerOpener$Requester
    public void openCellPicker(Activity activity0, int v, List list0, List list1) {
        A.checkNotNullParameter(activity0, "imageGridEditorActivity");
        A.checkNotNullParameter(list1, "currentCells");
        Activity activity1 = this.a.findActivity();
        if(activity1 instanceof m) {
            I i0 = new I(this.b, activity0, v, list1, this.a);
            ((m)activity1).requestAttachableCount(KeditorUploadableType.IMAGE, list0, list1, i0);
        }
    }
}

