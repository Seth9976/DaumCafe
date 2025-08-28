package Nb;

import android.content.Intent;
import android.net.Uri;
import com.kakao.keditor.plugin.EditorResultHandler;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.PluginSpecRequest.UpdateFocusedImageUri;
import com.kakao.kphotopicker.PhotoEditor;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class l implements EditorResultHandler {
    public final PhotoEditor a;

    public l(PhotoEditor photoEditor0) {
        super();
        this.a = photoEditor0;
    }

    @Override  // com.kakao.keditor.plugin.EditorResultHandler
    public void onEditorResult(int v, Intent intent0) {
        Map map0 = this.a.onActivityResult(v, intent0);
        if(map0 != null) {
            Collection collection0 = map0.values();
            if(collection0 != null) {
                String s = (String)s0.firstOrNull(collection0);
                if(s != null) {
                    Uri uri0 = Uri.parse(s);
                    A.checkNotNullExpressionValue(uri0, "parse(...)");
                    UpdateFocusedImageUri pluginSpecRequest$UpdateFocusedImageUri0 = new UpdateFocusedImageUri(uri0);
                    KeEvent.INSTANCE.postInScope(pluginSpecRequest$UpdateFocusedImageUri0);
                }
            }
        }
    }
}

