package vb;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.write.AttachableFile;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.AttachableVideo;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableLink;
import net.daum.android.cafe.model.write.WritableSticker;
import retrofit2.s;

public final class a implements s {
    public static final int $stable;

    public a() {
        super();
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((List)object0));
    }

    public String convert(List list0) {
        String s;
        A.checkNotNullParameter(list0, "contents");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            WritableData writableData0 = (WritableData)object0;
            MainApplication mainApplication0 = MainApplication.Companion.getInstance();
            if(writableData0 instanceof WritableContent) {
                s = mainApplication0.getString(Z0.cdm_text_format, new Object[]{((WritableContent)writableData0).getContent()});
            }
            else if(writableData0 instanceof AttachableImage) {
                s = mainApplication0.getString(Z0.cdm_image_format, new Object[]{((AttachableImage)writableData0).getOriginalUri(), ((AttachableImage)writableData0).getScaledWidth(), ((AttachableImage)writableData0).getScaledHeight()});
            }
            else if(writableData0 instanceof AttachableVideo) {
                s = mainApplication0.getString(Z0.cdm_video_format, new Object[]{0, 0, ((AttachableVideo)writableData0).getUploadHost(), "alignCenter", androidx.compose.ui.contentcapture.a.D("file://", ((AttachableVideo)writableData0).getOriginalUri()), ((AttachableVideo)writableData0).getOriginalUri()});
            }
            else if(writableData0 instanceof WritableLink) {
                s = mainApplication0.getString(Z0.cdm_link_format, new Object[]{((WritableLink)writableData0).getDescription(), new URL(((WritableLink)writableData0).getUrl()).getHost(), ((WritableLink)writableData0).getThumbUrl(), ((WritableLink)writableData0).getTitle(), ((WritableLink)writableData0).getUrl(), ((WritableLink)writableData0).getUrl(), "alignCenter"});
            }
            else if(writableData0 instanceof AttachableFile) {
                s = mainApplication0.getString(Z0.cdm_file_json, new Object[]{((AttachableFile)writableData0).getOriginalUri(), ((AttachableFile)writableData0).getFileName(), ((AttachableFile)writableData0).getFileSize(), ((AttachableFile)writableData0).getMimeType()});
            }
            else {
                s = writableData0 instanceof WritableSticker ? mainApplication0.getString(Z0.cdm_image_format, new Object[]{((WritableSticker)writableData0).getStickerUri(), 0x80, 0x80}) : null;
            }
            if(s != null) {
                arrayList0.add(s);
            }
        }
        String s1 = MainApplication.Companion.getInstance().getString(Z0.cdm_wrapper_ver_1_0, new Object[]{s0.joinToString$default(arrayList0, ",", null, null, 0, null, null, 62, null)});
        A.checkNotNullExpressionValue(s1, "getString(...)");
        return s1;
    }
}

