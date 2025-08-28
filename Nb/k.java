package Nb;

import android.app.Activity;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.delegate.ImageLoader;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.EditorOpener.Requester;
import com.kakao.keditor.plugin.pluginspec.image.ImageItem;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.kphotopicker.PhotoEditor;
import java.io.File;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class k extends Requester {
    public final PhotoEditor a;
    public final ImagePluginSpec b;

    public k(PhotoEditor photoEditor0, ImagePluginSpec imagePluginSpec0) {
        this.a = photoEditor0;
        this.b = imagePluginSpec0;
        super();
    }

    @Override  // com.kakao.keditor.plugin.EditorOpener$Requester
    public void openEditor(Activity activity0, EventFlow eventFlow0, KeditorItem keditorItem0) {
        this.openEditor(activity0, eventFlow0, ((ImageItem)keditorItem0));
    }

    public void openEditor(Activity activity0, EventFlow eventFlow0, ImageItem imageItem0) {
        String s;
        A.checkNotNullParameter(activity0, "activity");
        if(imageItem0 == null) {
            return;
        }
        boolean z = N.startsWith$default(imageItem0.getSrc(), "http", false, 2, null);
        ImagePluginSpec imagePluginSpec0 = this.b;
        PhotoEditor photoEditor0 = this.a;
        if(z) {
            ImageLoader imageLoader0 = Keditor.INSTANCE.getImageLoader();
            if(imageLoader0 != null) {
                imageLoader0.downloadImage(imageItem0.getSrc(), activity0, new f(photoEditor0, 1, activity0, imagePluginSpec0));
            }
        }
        else {
            List list0 = f0.listOf(imageItem0.getSrc());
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
            activity0.startActivityForResult(photoEditor0.newIntent(activity0, list0, s), imagePluginSpec0.getEditorRequestCode());
        }
    }
}

