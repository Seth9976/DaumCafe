package net.daum.android.cafe.model;

import B.e;
import java.io.Serializable;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.z;

public class DevicePhoto implements Serializable {
    private String croppedPath;
    private int degrees;
    private long fileSize;
    private String filterId;
    private String filteredPath;
    private long id;
    private int index;
    private String mimeType;
    private String path;
    private boolean selected;
    private String thumbnail;

    public DevicePhoto() {
        super();
        this.path = "";
        this.mimeType = "";
        this.selected = false;
        this.fileSize = 0L;
        this.filterId = "";
        this.degrees = 0;
        this.croppedPath = "";
        this.filteredPath = "";
    }

    // 去混淆评级： 低(20)
    public String getCurrentPath() {
        return this.isCropped() ? this.croppedPath : this.path;
    }

    public int getDegrees() {
        return this.degrees;
    }

    public String getFileName() {
        return V.getFileName(this.filteredPath);
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public String getFilterId() {
        return this.filterId;
    }

    public long getId() {
        return this.id;
    }

    public int getIndex() {
        return this.index;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getPath() {
        return this.path;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void initEditInfo() {
        this.degrees = 0;
        this.croppedPath = "";
        this.filteredPath = "";
        this.filterId = "";
    }

    private boolean isCropped() {
        return z.isNotEmpty(this.croppedPath);
    }

    // 去混淆评级： 低(20)
    private boolean isFiltered(String s) {
        return z.isNotEmpty(s) && !this.isOriginalImage(s);
    }

    public boolean isFiltered() {
        return this.isFiltered(this.filterId);
    }

    public boolean isGif() {
        return this.mimeType != null && this.mimeType.contains("gif");
    }

    public boolean isOriginalImage(String s) {
        return "ORIGINAL".equals(s);
    }

    public boolean isRotated() {
        return this.degrees != 0;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setCroppedPath(String s) {
        this.croppedPath = s;
    }

    public void setDegrees(int v) {
        this.degrees = v;
    }

    public void setFileSize(long v) {
        this.fileSize = v;
    }

    public void setFilterId(String s) {
        this.filterId = s;
    }

    public void setId(long v) {
        this.id = v;
    }

    public void setIndex(int v) {
        this.index = v;
    }

    public void setMimeType(String s) {
        this.mimeType = s;
    }

    public void setPath(String s) {
        this.path = s;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setThumbnail(String s) {
        this.thumbnail = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("DevicePhoto{path=\'");
        stringBuilder0.append(this.path);
        stringBuilder0.append("\', selected=");
        return e.s(stringBuilder0, this.selected, '}');
    }
}

