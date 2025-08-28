package net.daum.android.cafe.model;

import Pb.d;
import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.S0;

public class Addfiles implements Serializable {
    public static class Addfile implements Serializable {
        protected String downurl;
        protected int fileid;
        protected String filekey;
        protected int filesize;
        protected String filetype;
        protected String mimetype;
        protected String movieType;
        protected String name;
        protected String quotayn;
        private static final long serialVersionUID = 0x8728E1014EAAF45FL;
        protected boolean sticker;
        protected String thumnail;

        public Addfile() {
            super();
            this.name = "";
            this.mimetype = "";
            this.downurl = "";
            this.thumnail = "";
            this.filekey = "";
            this.movieType = "";
            this.filetype = "";
            this.quotayn = "";
        }

        public String getDownurl() {
            return this.downurl;
        }

        private int getDrawableResourceByName(Context context0, String s) {
            return this.getResourceByName(context0, "drawable", s);
        }

        public String getFilekey() {
            return this.filekey;
        }

        public int getFilesize() {
            return this.filesize;
        }

        public String getFiletype() {
            return this.filetype;
        }

        public String getMimetype() {
            return this.mimetype;
        }

        public String getMovieType() {
            return this.movieType;
        }

        public String getName() {
            return this.name;
        }

        private int getResourceByName(Context context0, String s, String s1) {
            return context0.getResources().getIdentifier(s1, s, context0.getPackageName());
        }

        public int getThumbnailImageRes(Context context0) {
            int v = this.getDrawableResourceByName(context0, "board_ico_file_" + this.filetype);
            return v == 0 ? S0.board_ico_file_etc : v;
        }

        public boolean isEmoticon() {
            return this.filekey != null && d.isEmoticonUrl(this.filekey);
        }

        public boolean isGifImage() {
            return this.mimetype != null && this.mimetype.equals("image/gif");
        }

        public boolean isImage() {
            return this.mimetype != null && this.mimetype.startsWith("image");
        }

        public boolean isQuotaYN() {
            return "Y".equals(this.quotayn);
        }

        public boolean isSticker() {
            return this.sticker;
        }

        public void setDownurl(String s) {
            this.downurl = s;
        }

        public void setFilesize(int v) {
            this.filesize = v;
        }

        public void setMimetype(String s) {
            this.mimetype = s;
        }

        public void setName(String s) {
            this.name = s;
        }

        public void setSticker(boolean z) {
            this.sticker = z;
        }
    }

    public static class Mapdata implements Serializable {
        protected String address;
        protected int confirmid;
        protected String location;
        protected String mapx;
        protected String mapy;
        protected String placeid;
        protected String rcode;
        private static final long serialVersionUID = 0x5320EA5B6B1F9FCFL;
        protected String title;

        public Mapdata() {
            super();
        }

        public String getAddress() {
            return this.address;
        }

        public String getLocation() {
            return this.location;
        }

        public String getMapx() {
            return this.mapx;
        }

        public String getMapy() {
            return this.mapy;
        }

        public String getPlaceid() {
            return this.placeid;
        }

        public String getRcode() {
            return this.rcode;
        }

        public String getTitle() {
            return this.title;
        }

        public void setAddress(String s) {
            this.address = s;
        }

        public void setLocation(String s) {
            this.location = s;
        }

        public void setTitle(String s) {
            this.title = s;
        }
    }

    public static class Moviedata implements Serializable {
        protected int fileid;
        protected String filetype;
        protected String imgurl;
        protected String moviekey;
        protected String playtime;
        protected String quotayn;
        protected String searchyn;
        private static final long serialVersionUID = 0x88BA83C845884E19L;

        public Moviedata() {
            super();
        }

        public String getImgurl() {
            return this.imgurl;
        }

        public String getMoviekey() {
            return this.moviekey;
        }

        public String getPlaytime() {
            return this.playtime;
        }

        public boolean isSearchyn() {
            return "Y".equals(this.searchyn);
        }

        public void setImgurl(String s) {
            this.imgurl = s;
        }
    }

    protected List addfile;
    protected boolean hasFile;
    protected boolean hasImage;
    protected boolean hasMovie;
    protected boolean hasPoll;
    protected List mapdata;
    protected List moviedata;
    private static final long serialVersionUID = 0x8D942F705058D1C7L;

    public Addfiles() {
        super();
        this.addfile = new ArrayList();
        this.mapdata = new ArrayList();
        this.moviedata = new ArrayList();
    }

    public List getAddfile() {
        return this.addfile;
    }

    public List getMapdata() {
        return this.mapdata;
    }

    public List getMoviedata() {
        return this.moviedata;
    }

    public boolean isHasFile() {
        return this.hasFile;
    }

    public boolean isHasImage() {
        return this.hasImage;
    }

    public boolean isHasMovie() {
        return this.hasMovie;
    }

    public boolean isHasPoll() {
        return this.hasPoll;
    }

    public void setHasImage(boolean z) {
        this.hasImage = z;
    }
}

