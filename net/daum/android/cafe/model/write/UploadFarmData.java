package net.daum.android.cafe.model.write;

public class UploadFarmData {
    private int actuahheight;
    private int actualwidth;
    private String attachurl;
    private String filemime;
    private String filename;
    private long filesize;
    private String imageurl;

    public UploadFarmData() {
        super();
        this.filename = "";
        this.attachurl = "";
        this.imageurl = "";
        this.filemime = "";
    }

    public int getActuahheight() {
        return this.actuahheight;
    }

    public int getActualwidth() {
        return this.actualwidth;
    }

    public String getAttachurl() {
        return this.attachurl;
    }

    public String getFilemime() {
        return this.filemime;
    }

    public String getFilename() {
        return this.filename;
    }

    public long getFilesize() {
        return this.filesize;
    }

    public String getImageurl() {
        return this.imageurl;
    }

    public void setActuahheight(int v) {
        this.actuahheight = v;
    }

    public void setActualwidth(int v) {
        this.actualwidth = v;
    }

    public void setAttachurl(String s) {
        this.attachurl = s;
    }

    public void setFilemime(String s) {
        this.filemime = s;
    }

    public void setFilename(String s) {
        this.filename = s;
    }

    public void setFilesize(long v) {
        this.filesize = v;
    }

    public void setImageurl(String s) {
        this.imageurl = s;
    }
}

