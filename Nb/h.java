package Nb;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorResultHandler;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridAdapter;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpecKt;
import com.kakao.kphotopicker.PhotoEditor;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class h implements CellEditorResultHandler {
    public final PhotoEditor a;
    public final ImageGridPluginSpec b;

    public h(PhotoEditor photoEditor0, ImageGridPluginSpec imageGridPluginSpec0) {
        super();
        this.a = photoEditor0;
        this.b = imageGridPluginSpec0;
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorResultHandler
    public void onCellEditorResult(Activity activity0, ImageGridAdapter imageGridAdapter0, int v, Intent intent0, Integer integer0) {
        A.checkNotNullParameter(activity0, "imageGridEditorActivity");
        A.checkNotNullParameter(imageGridAdapter0, "imageGridAdapter");
        Map map0 = this.a.onActivityResult(v, intent0);
        if(map0 != null) {
            Collection collection0 = map0.values();
            if(collection0 != null) {
                String s = (String)s0.firstOrNull(collection0);
                if(s != null) {
                    Uri uri0 = Uri.parse(s);
                    A.checkNotNullExpressionValue(uri0, "parse(...)");
                    ImageGridCellItem imageGridCellItem0 = ImageGridPluginSpecKt.pathToItem(uri0, activity0);
                    this.b.updateImageCellItem(imageGridAdapter0, integer0, imageGridCellItem0);
                }
            }
        }
    }
}

