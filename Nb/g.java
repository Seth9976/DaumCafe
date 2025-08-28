package Nb;

import android.app.Activity;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridCellItem;
import com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener.Requester;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.kphotopicker.PhotoEditor;
import java.io.File;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class g extends Requester {
    public final PhotoEditor a;
    public final ImageGridPluginSpec b;

    public g(PhotoEditor photoEditor0, ImageGridPluginSpec imageGridPluginSpec0) {
        this.a = photoEditor0;
        this.b = imageGridPluginSpec0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.pluginspec.imagegrid.CellEditorOpener$Requester
    public void openCellEditor(Activity activity0, ImageGridCellItem imageGridCellItem0) {
        String s;
        A.checkNotNullParameter(activity0, "imageGridEditorActivity");
        if(imageGridCellItem0 == null) {
            return;
        }
        boolean z = N.startsWith$default(imageGridCellItem0.getSrc(), "http", false, 2, null);
        ImageGridPluginSpec imageGridPluginSpec0 = this.b;
        PhotoEditor photoEditor0 = this.a;
        if(z) {
            ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
            if(imageLoader0 != null) {
                imageLoader0.downloadImage(imageGridCellItem0.getSrc(), activity0, new f(photoEditor0, 0, activity0, imageGridPluginSpec0));
            }
        }
        else {
            List list0 = f0.listOf(imageGridCellItem0.getSrc());
            File file0 = activity0.getCacheDir();
            if(file0 == null) {
                s = "";
            }
            else {
                s = file0.getAbsolutePath();
                if(s == null) {
                    s = "";
                }
            }
            activity0.startActivityForResult(photoEditor0.newIntent(activity0, list0, s), imageGridPluginSpec0.getCellEditorRequestCode());
        }
    }
}

