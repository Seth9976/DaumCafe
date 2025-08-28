package Nb;

import U7.l;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.pluginspec.image.ImagePluginSpec;
import com.kakao.keditor.plugin.pluginspec.imagegrid.ImageGridPluginSpec;
import com.kakao.keditor.plugin.pluginspec.video.VideoPluginSpec;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.kakao.kphotopicker.FileSizeToastType;
import com.kakao.kphotopicker.PhotoPickerConfig;
import com.kakao.kphotopicker.loader.GalleryType;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class d implements l {
    public final int b;
    public final long c;
    public final Object d;

    public d(int v, long v1, Object object0) {
        this.b = v;
        this.c = v1;
        this.d = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s1;
        String s5;
        String s3;
        PhotoPickerConfig photoPickerConfig0 = (PhotoPickerConfig)object0;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(photoPickerConfig0, "$this$newIntent");
                photoPickerConfig0.setPickerType(GalleryType.ImageOnly);
                photoPickerConfig0.setEnableImageGrid(false);
                photoPickerConfig0.setOpeningThisKPhotoPickerToAddMoreImagesInImageGrid(true);
                photoPickerConfig0.setLimitPhotoFileSize(this.c);
                Keditor keditor1 = Keditor.INSTANCE;
                Integer integer1 = ((ImageGridPluginSpec)this.d).getEditorId();
                String s2 = null;
                if(KeditorStandardKt.getOr(keditor1.getLocalConfigs(), integer1, null) == null || !((Map)z.h(keditor1, integer1)).containsKey("service_domain")) {
                    Object object4 = keditor1.getConfig().get("service_domain");
                    if(!(object4 instanceof String)) {
                        object4 = null;
                    }
                    s3 = (String)object4;
                }
                else {
                    Object object3 = ((Map)z.h(keditor1, integer1)).get("service_domain");
                    if(!(object3 instanceof String)) {
                        object3 = null;
                    }
                    s3 = (String)object3;
                }
                if(s3 != null) {
                    s2 = s3;
                }
                PhotoPickerConfig.editorTracker$default(photoPickerConfig0, null, (s2 == null ? "" : s2), null, null, false, 29, null);
                photoPickerConfig0.setDebugMode(false);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(photoPickerConfig0, "$this$newIntent");
                photoPickerConfig0.setPickerType(GalleryType.ImageOnly);
                photoPickerConfig0.setEnableImageGrid(true);
                photoPickerConfig0.setOpeningThisKPhotoPickerToAddMoreImagesInImageGrid(false);
                photoPickerConfig0.setLimitPhotoFileSize(this.c);
                Keditor keditor2 = Keditor.INSTANCE;
                Integer integer2 = ((ImagePluginSpec)this.d).getEditorId();
                String s4 = null;
                if(KeditorStandardKt.getOr(keditor2.getLocalConfigs(), integer2, null) == null || !((Map)z.h(keditor2, integer2)).containsKey("service_domain")) {
                    Object object6 = keditor2.getConfig().get("service_domain");
                    if(!(object6 instanceof String)) {
                        object6 = null;
                    }
                    s5 = (String)object6;
                }
                else {
                    Object object5 = ((Map)z.h(keditor2, integer2)).get("service_domain");
                    if(!(object5 instanceof String)) {
                        object5 = null;
                    }
                    s5 = (String)object5;
                }
                if(s5 != null) {
                    s4 = s5;
                }
                PhotoPickerConfig.editorTracker$default(photoPickerConfig0, null, (s4 == null ? "" : s4), null, null, false, 29, null);
                photoPickerConfig0.setDebugMode(false);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(photoPickerConfig0, "$this$newIntent");
                photoPickerConfig0.setPickerType(GalleryType.VideoOnly);
                photoPickerConfig0.setLimitVideoFileSize(this.c);
                photoPickerConfig0.setVideoFileSizeToastType(FileSizeToastType.GB);
                Keditor keditor0 = Keditor.INSTANCE;
                Integer integer0 = ((VideoPluginSpec)this.d).getEditorId();
                String s = null;
                if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) == null || !((Map)z.h(keditor0, integer0)).containsKey("service_domain")) {
                    Object object2 = keditor0.getConfig().get("service_domain");
                    if(!(object2 instanceof String)) {
                        object2 = null;
                    }
                    s1 = (String)object2;
                }
                else {
                    Object object1 = ((Map)z.h(keditor0, integer0)).get("service_domain");
                    if(!(object1 instanceof String)) {
                        object1 = null;
                    }
                    s1 = (String)object1;
                }
                if(s1 != null) {
                    s = s1;
                }
                if(s == null) {
                    s = "";
                }
                PhotoPickerConfig.editorTracker$default(photoPickerConfig0, null, s, null, null, false, 29, null);
                photoPickerConfig0.setDebugMode(false);
                return L.INSTANCE;
            }
        }
    }
}

