package com.davemorrissey.labs.subscaleview;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

public final class ImageSource {
    static final String ASSET_SCHEME = "file:///android_asset/";
    static final String FILE_SCHEME = "file:///";
    private final Bitmap bitmap;
    private boolean cached;
    private final Integer resource;
    private int sHeight;
    private Rect sRegion;
    private int sWidth;
    private boolean tile;
    private final Uri uri;

    private ImageSource(int v) {
        super();
        this.bitmap = null;
        this.uri = null;
        this.resource = v;
        this.tile = true;
    }

    private ImageSource(Bitmap bitmap0, boolean z) {
        super();
        this.bitmap = bitmap0;
        this.uri = null;
        this.resource = null;
        this.tile = false;
        this.sWidth = bitmap0.getWidth();
        this.sHeight = bitmap0.getHeight();
        this.cached = z;
    }

    private ImageSource(Uri uri0) {
        super();
        String s = uri0.toString();
        if(s.startsWith("file:///") && !new File(s.substring(7)).exists()) {
            try {
                uri0 = Uri.parse(URLDecoder.decode(s, "UTF-8"));
            }
            catch(UnsupportedEncodingException unused_ex) {
            }
        }
        this.bitmap = null;
        this.uri = uri0;
        this.resource = null;
        this.tile = true;
    }

    public static ImageSource asset(String s) {
        if(s == null) {
            throw new NullPointerException("Asset name must not be null");
        }
        return ImageSource.uri(("file:///android_asset/" + s));
    }

    public static ImageSource bitmap(Bitmap bitmap0) {
        if(bitmap0 == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        return new ImageSource(bitmap0, false);
    }

    public static ImageSource cachedBitmap(Bitmap bitmap0) {
        if(bitmap0 == null) {
            throw new NullPointerException("Bitmap must not be null");
        }
        return new ImageSource(bitmap0, true);
    }

    public ImageSource dimensions(int v, int v1) {
        if(this.bitmap == null) {
            this.sWidth = v;
            this.sHeight = v1;
        }
        this.setInvariants();
        return this;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Integer getResource() {
        return this.resource;
    }

    public final int getSHeight() {
        return this.sHeight;
    }

    public final Rect getSRegion() {
        return this.sRegion;
    }

    public final int getSWidth() {
        return this.sWidth;
    }

    public final boolean getTile() {
        return this.tile;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final boolean isCached() {
        return this.cached;
    }

    public ImageSource region(Rect rect0) {
        this.sRegion = rect0;
        this.setInvariants();
        return this;
    }

    public static ImageSource resource(int v) {
        return new ImageSource(v);
    }

    private void setInvariants() {
        Rect rect0 = this.sRegion;
        if(rect0 != null) {
            this.tile = true;
            this.sWidth = rect0.width();
            this.sHeight = this.sRegion.height();
        }
    }

    public ImageSource tiling(boolean z) {
        this.tile = z;
        return this;
    }

    public ImageSource tilingDisabled() {
        return this.tiling(false);
    }

    public ImageSource tilingEnabled() {
        return this.tiling(true);
    }

    public static ImageSource uri(Uri uri0) {
        if(uri0 == null) {
            throw new NullPointerException("Uri must not be null");
        }
        return new ImageSource(uri0);
    }

    public static ImageSource uri(String s) {
        if(s == null) {
            throw new NullPointerException("Uri must not be null");
        }
        if(!s.contains("://")) {
            if(s.startsWith("/")) {
                s = s.substring(1);
            }
            s = "file:///" + s;
        }
        return new ImageSource(Uri.parse(s));
    }
}

