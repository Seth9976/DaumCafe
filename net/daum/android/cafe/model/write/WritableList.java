package net.daum.android.cafe.model.write;

import Ab.w;
import Cb.b;
import Cb.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;

public class WritableList implements IWritableList {
    private ArrayList attachableFileList;
    private List writableList;

    public WritableList() {
        super();
        this.writableList = new ArrayList();
    }

    public void addWritable(int v, b b0) {
        this.writableList.add(v, b0);
    }

    public void addWritable(b b0) {
        this.writableList.add(b0);
    }

    public void clear() {
        this.writableList.clear();
        this.resetAttachableFileList();
    }

    public void deleteWritable(b b0) {
        this.writableList.remove(b0);
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public ArrayList getAttachableFileList() {
        return this.attachableFileList;
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public int getContentCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.TEXT);
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public int getFileCount() {
        return this.attachableFileList == null ? 0 : this.attachableFileList.size();
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public int getImageCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.IMAGE);
    }

    private int getLinkCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.LINK);
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public int getMapCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.MAP);
    }

    public int getStickerCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.STICKER);
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public int getVideoCount() {
        return w.getAttachCount(this.getWritableDataList(), WriteContentType.MOVIE);
    }

    public ArrayList getWritableContentsDataInfoList() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.writableList) {
            arrayList0.add(WritableDataInfo.createWritableData(((b)object0).getWritableData()));
        }
        return arrayList0;
    }

    public List getWritableDataInfoList() {
        List list0 = new ArrayList();
        for(Object object0: this.writableList) {
            ((ArrayList)list0).add(WritableDataInfo.createWritableData(((b)object0).getWritableData()));
        }
        ArrayList arrayList0 = this.attachableFileList;
        if(arrayList0 != null) {
            for(Object object1: arrayList0) {
                ((ArrayList)list0).add(WritableDataInfo.createWritableData(((AttachableFile)object1)));
            }
        }
        return list0;
    }

    private List getWritableDataList() {
        List list0 = new ArrayList();
        for(Object object0: this.writableList) {
            ((ArrayList)list0).add(((b)object0).getWritableData());
        }
        return list0;
    }

    public List getWritableList() {
        return this.writableList;
    }

    private boolean hasImageLinkAttached(List list0) {
        for(Object object0: list0) {
            if(((b)object0) instanceof h && ((h)(((b)object0))).hasAttachableImageLink()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public boolean hasNoMediaContent() {
        return this.getImageCount() == 0 && this.getVideoCount() == 0 && this.getFileCount() == 0 && this.getMapCount() == 0 && this.getLinkCount() == 0 && this.getStickerCount() == 0;
    }

    // 去混淆评级： 低(20)
    public boolean isEmptyContents() {
        return this.hasNoMediaContent() && w.isEmptyContent(this.getWritableContentsDataInfoList());
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public boolean isOverContentsForAlbum() {
        return this.getVideoCount() > 0 || this.getFileCount() > 0 || this.getMapCount() > 0 || this.getLinkCount() > 0;
    }

    @Override  // net.daum.android.cafe.model.write.IWritableList
    public boolean isOverContentsForMemo() {
        return this.getContentCount() > 1 || this.getImageCount() > 1 || this.getVideoCount() > 0 || this.getFileCount() > 0 || this.getMapCount() > 0 || this.getLinkCount() > 0 || this.getStickerCount() > 0;
    }

    private boolean resetAttachableFileList() {
        ArrayList arrayList0 = this.attachableFileList;
        if(arrayList0 != null) {
            arrayList0.clear();
            this.attachableFileList = null;
            return true;
        }
        return false;
    }

    public void setAttachableFileList(ArrayList arrayList0) {
        this.attachableFileList = arrayList0;
    }

    public int size() {
        int v = this.writableList.size();
        return this.attachableFileList == null ? v : v + this.attachableFileList.size();
    }

    public void swapWritable(int v, int v1) {
        Collections.swap(this.writableList, v, v1);
    }

    private boolean trimWritableForAlbum() {
        int v = this.writableList.size() - 1;
        boolean z = false;
        while(v >= 0) {
            WriteContentType writeContentType0 = ((b)this.writableList.get(v)).getWritableData().getType();
            if(writeContentType0 != WriteContentType.TEXT && writeContentType0 != WriteContentType.IMAGE && writeContentType0 != WriteContentType.STICKER) {
                this.writableList.remove(v);
                z = true;
            }
            --v;
        }
        return this.resetAttachableFileList() ? true : z;
    }

    public boolean trimWritableForMemo() {
        int v = w.getAttachCount(this.getWritableDataList(), WriteContentType.TEXT);
        int v1 = w.getAttachCount(this.getWritableDataList(), WriteContentType.IMAGE);
        int v2 = this.writableList.size() - 1;
        boolean z = false;
        while(v2 >= 0) {
            WriteContentType writeContentType0 = ((b)this.writableList.get(v2)).getWritableData().getType();
            WriteContentType writeContentType1 = WriteContentType.TEXT;
            if(writeContentType0 != writeContentType1 || v <= 1) {
                WriteContentType writeContentType2 = WriteContentType.IMAGE;
                if(writeContentType0 == writeContentType2 && v1 > 1) {
                    this.writableList.remove(v2);
                    --v1;
                    z = true;
                }
                else if(writeContentType0 != writeContentType1 && writeContentType0 != writeContentType2) {
                    this.writableList.remove(v2);
                    z = true;
                }
            }
            else {
                this.writableList.remove(v2);
                --v;
                z = true;
            }
            --v2;
        }
        return this.resetAttachableFileList() ? true : z;
    }
}

