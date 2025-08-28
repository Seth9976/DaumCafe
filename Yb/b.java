package yb;

import Cb.h;
import android.content.Context;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.activity.write.memo.widget.WriteEditorContentLayout;
import net.daum.android.cafe.model.Addfiles.Addfile;
import net.daum.android.cafe.model.Addfiles.Mapdata;
import net.daum.android.cafe.model.Addfiles.Moviedata;
import net.daum.android.cafe.model.Addfiles;
import net.daum.android.cafe.model.map.AttachMapModel;
import net.daum.android.cafe.model.write.AttachableData;
import net.daum.android.cafe.model.write.AttachableFile;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.AttachableVideo;
import net.daum.android.cafe.model.write.ImageInfo;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WritableLink;
import net.daum.android.cafe.model.write.WritableSticker;
import net.daum.android.cafe.model.write.WriteOriginContent;

public abstract class b {
    public static ImageInfo a(String s) {
        try {
            return (ImageInfo)new d().fromJson(s, ImageInfo.class);
        }
        catch(JsonSyntaxException unused_ex) {
            return new ImageInfo(s);
        }
    }

    public static WritableData createWritableData(String s, WriteContentType writeContentType0) {
        switch(a.a[writeContentType0.ordinal()]) {
            case 1: {
                return (WritableData)new d().fromJson(s, WritableContent.class);
            }
            case 2: {
                return (WritableData)new d().fromJson(s, AttachableImage.class);
            }
            case 3: {
                return (WritableData)new d().fromJson(s, AttachableVideo.class);
            }
            case 4: {
                return (WritableData)new d().fromJson(s, AttachMapModel.class);
            }
            case 5: {
                return (WritableData)new d().fromJson(s, WritableLink.class);
            }
            case 6: {
                return (WritableData)new d().fromJson(s, WritableSticker.class);
            }
            case 7: {
                return (WritableData)new d().fromJson(s, AttachableFile.class);
            }
            default: {
                return null;
            }
        }
    }

    public static WritableData createWritableData(WriteOriginContent writeOriginContent0, Addfiles addfiles0) {
        String s = writeOriginContent0.getContent();
        WritableData writableData0 = null;
        switch(a.a[WriteContentType.getWriteContentType(writeOriginContent0.getType()).ordinal()]) {
            case 1: {
                String s1 = s.replaceAll("<P>&nbsp;</P>", "").replaceAll("<p><br /></p>", "");
                return s1.length() > 0 ? new WritableContent(s1) : null;
            }
            case 2: {
                ImageInfo imageInfo0 = b.a(s);
                if(addfiles0 != null || imageInfo0 != null) {
                    for(Object object0: addfiles0.getAddfile()) {
                        Addfile addfiles$Addfile0 = (Addfile)object0;
                        if(!addfiles$Addfile0.isQuotaYN() && imageInfo0.getImageUrl().equals(addfiles$Addfile0.getDownurl())) {
                            writableData0 = new AttachableImage(imageInfo0, addfiles$Addfile0.getFilesize(), addfiles$Addfile0.getMimetype());
                            ((AttachableData)writableData0).setUploadedName(addfiles$Addfile0.getName());
                            ((AttachableData)writableData0).setUploadedSize(((long)addfiles$Addfile0.getFilesize()));
                            return writableData0;
                        }
                        if(false) {
                            break;
                        }
                    }
                    return new AttachableImage(imageInfo0, true);
                }
                return null;
            }
            case 3: {
                if(addfiles0 != null) {
                    for(Object object1: addfiles0.getMoviedata()) {
                        Moviedata addfiles$Moviedata0 = (Moviedata)object1;
                        if(s.contains(addfiles$Moviedata0.getMoviekey())) {
                            return new AttachableVideo(addfiles$Moviedata0);
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                return null;
            }
            case 4: {
                if(addfiles0 != null) {
                    List list0 = addfiles0.getMapdata();
                    if(!list0.isEmpty()) {
                        Mapdata addfiles$Mapdata0 = (Mapdata)list0.get(0);
                        writableData0 = new AttachMapModel();
                        ((AttachMapModel)writableData0).setLabel(addfiles$Mapdata0.getTitle());
                        ((AttachMapModel)writableData0).setAddr(addfiles$Mapdata0.getAddress());
                        ((AttachMapModel)writableData0).setPositionX(addfiles$Mapdata0.getMapx());
                        ((AttachMapModel)writableData0).setPositionY(addfiles$Mapdata0.getMapy());
                        ((AttachMapModel)writableData0).setPlaceId(addfiles$Mapdata0.getPlaceid());
                        ((AttachMapModel)writableData0).setRcode(addfiles$Mapdata0.getRcode());
                    }
                }
                return writableData0;
            }
            case 5: {
                return new WritableLink(s);
            }
            case 6: {
                return new WritableSticker(s);
            }
            default: {
                return null;
            }
        }
    }

    public static WritableData createWritableDataWithoutAddfiles(WriteOriginContent writeOriginContent0) {
        String s = writeOriginContent0.getContent();
        switch(a.a[WriteContentType.getWriteContentType(writeOriginContent0.getType()).ordinal()]) {
            case 1: {
                String s1 = s.replaceAll("<P>&nbsp;</P>", "").replaceAll("<p><br /></p>", "");
                return s1.length() > 0 ? new WritableContent(s1) : null;
            }
            case 2: {
                return new AttachableImage(b.a(s), true);
            }
            case 5: {
                return new WritableLink(s);
            }
            case 6: {
                return new WritableSticker(s);
            }
            default: {
                return null;
            }
        }
    }

    public static Cb.b createWritableLayout(WriteContentType writeContentType0, Context context0) {
        switch(a.a[writeContentType0.ordinal()]) {
            case 1: {
                return new WriteEditorContentLayout(context0);
            }
            case 2: {
                return new h(context0);
            }
            default: {
                return null;
            }
        }
    }

    public static List getAttachableFileList(Addfiles addfiles0) {
        if(addfiles0 != null && addfiles0.getAddfile() != null && addfiles0.isHasFile()) {
            List list0 = new ArrayList();
            for(Object object0: addfiles0.getAddfile()) {
                Addfile addfiles$Addfile0 = (Addfile)object0;
                if(addfiles$Addfile0.isQuotaYN()) {
                    ((ArrayList)list0).add(new AttachableFile(addfiles$Addfile0));
                }
            }
            return list0;
        }
        return null;
    }

    public static AttachableImage getAttachableImage(Addfiles addfiles0) {
        if(addfiles0 != null && addfiles0.getAddfile() != null && addfiles0.isHasImage()) {
            for(Object object0: addfiles0.getAddfile()) {
                Addfile addfiles$Addfile0 = (Addfile)object0;
                if(!addfiles$Addfile0.isQuotaYN()) {
                    return new AttachableImage(addfiles$Addfile0.getDownurl(), ((long)addfiles$Addfile0.getFilesize()), addfiles$Addfile0.getMimetype());
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }
}

