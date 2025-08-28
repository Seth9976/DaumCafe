package Hb;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.external.retrofit.g;
import net.daum.android.cafe.model.write.AttachableData;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.AttachableVideo;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.util.z;
import okhttp3.B0;
import retrofit2.s;

public final class p implements s {
    public p() {
        super();
    }

    @Override  // retrofit2.s
    public Object convert(Object object0) {
        return this.convert(((WriteArticleEntity)object0));
    }

    public B0 convert(WriteArticleEntity writeArticleEntity0) {
        g g0 = new g();
        n n0 = new n(0);
        g g1 = g0.setConverter(Boolean.class, n0);
        int v = writeArticleEntity0.getDataid();
        if(v != 0) {
            g1.add("dataid", v);
        }
        g g2 = g1.add("grpcode", writeArticleEntity0.getGrpcode()).add("fldid", writeArticleEntity0.getFldid()).add("boardtype", writeArticleEntity0.getBoardtype()).add("subject", writeArticleEntity0.getEncodedSubject()).add("content", (writeArticleEntity0.isMemoBoard() ? writeArticleEntity0.getArticleContentForMemo() : writeArticleEntity0.getArticleContent())).add("suffix", writeArticleEntity0.getSuffix());
        String s = "";
        String s1 = writeArticleEntity0.getParid() == 0 ? "" : writeArticleEntity0.getParid();
        g g3 = g2.add("parid", s1).add("parbbsdepth", writeArticleEntity0.getParbbsdepth()).add("hiddenyn", Boolean.valueOf(writeArticleEntity0.isHiddenyn()));
        if(writeArticleEntity0.isNotitype()) {
            s = "H";
        }
        g3.add("notitype", s).add("noticeyn", Boolean.valueOf(writeArticleEntity0.isNotice())).add("mustreadnoti", Boolean.valueOf(writeArticleEntity0.isMustreadnoti())).add("scrappermyn", Boolean.valueOf(writeArticleEntity0.isScrappermyn())).add("dragpermyn", Boolean.valueOf(writeArticleEntity0.isDragpermyn())).add("searchopenyn", Boolean.valueOf(writeArticleEntity0.isSearchOpen())).add("guestopenyn", Boolean.valueOf(writeArticleEntity0.isGuestOpen())).add("sort", writeArticleEntity0.getEncodedHeadCont()).add("mapkeys", writeArticleEntity0.getMapkeys());
        List list0 = writeArticleEntity0.getAttachableDataList();
        if(list0 != null && !list0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: list0) {
                AttachableData attachableData0 = (AttachableData)object0;
                if(attachableData0.isFile()) {
                    String s2 = attachableData0.getUploadedUri();
                    if(z.isNotEmpty(s2)) {
                        arrayList0.add(s2);
                    }
                }
            }
            if(!arrayList0.isEmpty()) {
                g1.add("files", TextUtils.join("|", arrayList0));
            }
        }
        List list1 = writeArticleEntity0.getAttachableDataList();
        if(list1 != null && !list1.isEmpty()) {
            ArrayList arrayList1 = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            boolean z = true;
            for(Object object1: list1) {
                AttachableData attachableData1 = (AttachableData)object1;
                if(attachableData1.isImage() && attachableData1 instanceof AttachableImage && !((AttachableImage)attachableData1).isArticleTemplateImage()) {
                    String s3 = attachableData1.getUploadedUri();
                    if(z.isNotEmpty(s3) && !"noimage".equals(s3)) {
                        arrayList1.add(s3);
                        if(z) {
                            String s4 = attachableData1.getUploadedName();
                            long v1 = attachableData1.getUploadedSize();
                            if(z.isNotEmpty(s4) && v1 > 0L) {
                                arrayList2.add(s4);
                                arrayList3.add(v1);
                            }
                            else {
                                z = false;
                            }
                        }
                    }
                }
            }
            if(!arrayList1.isEmpty()) {
                if(z) {
                    int v2 = arrayList1.size();
                    for(int v3 = 0; v3 < v2; ++v3) {
                        g1.add("imageUrl", ((String)arrayList1.get(v3))).add("imageFileName", ((String)arrayList2.get(v3))).add("imageSize", ((Long)arrayList3.get(v3)));
                    }
                }
                else {
                    g1.add("images", TextUtils.join("|", arrayList1));
                }
            }
        }
        List list2 = writeArticleEntity0.getWritableDataInfoList();
        if(list2 != null && !list2.isEmpty()) {
            AttachableVideo attachableVideo0 = null;
            for(Object object2: list2) {
                WritableDataInfo writableDataInfo0 = (WritableDataInfo)object2;
                if(writableDataInfo0.isVideo()) {
                    attachableVideo0 = (AttachableVideo)writableDataInfo0.getWritableData();
                }
            }
            if(attachableVideo0 != null) {
                g1.add("moviekey", attachableVideo0.getVid()).add("playtime", attachableVideo0.getDuration()).add("imgurl", attachableVideo0.getUploadedOrgThumbPath()).add("moviecateid", 0).add("uploader_host", attachableVideo0.getUploadHost()).add("issharingvideo", Boolean.valueOf(writeArticleEntity0.isSearchOpen()));
            }
        }
        return g1.build();
    }
}

