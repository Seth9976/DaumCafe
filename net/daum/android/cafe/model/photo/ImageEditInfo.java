package net.daum.android.cafe.model.photo;

import android.graphics.Bitmap;
import android.graphics.RectF;
import net.daum.android.cafe.model.DevicePhoto;

public class ImageEditInfo {
    private int bitmapHeight;
    private int bitmapWidth;
    private DevicePhoto devicePhoto;
    private int height;
    private float imgBottom;
    private float imgLeft;
    private float imgRight;
    private float imgTop;
    private Bitmap originalBitmap;
    private float ratio;
    private int width;
    private int x;
    private int y;

    public ImageEditInfo(DevicePhoto devicePhoto0, int v, int v1, RectF rectF0, float f) {
        this(devicePhoto0, rectF0, f);
        this.bitmapWidth = v;
        this.bitmapHeight = v1;
    }

    public ImageEditInfo(DevicePhoto devicePhoto0, Bitmap bitmap0, RectF rectF0, float f) {
        this(devicePhoto0, rectF0, f);
        this.originalBitmap = bitmap0;
    }

    private ImageEditInfo(DevicePhoto devicePhoto0, RectF rectF0, float f) {
        super();
        this.ratio = 0.0f;
        this.devicePhoto = devicePhoto0;
        this.imgLeft = rectF0.left;
        this.imgTop = rectF0.top;
        this.imgRight = rectF0.right;
        this.imgBottom = rectF0.bottom;
        this.ratio = f;
    }

    public int getBitmapHeight() {
        return this.originalBitmap == null ? this.bitmapHeight : this.originalBitmap.getHeight();
    }

    public int getBitmapWidth() {
        return this.originalBitmap == null ? this.bitmapWidth : this.originalBitmap.getWidth();
    }

    public int getDegrees() {
        return this.devicePhoto == null ? 0 : this.devicePhoto.getDegrees();
    }

    public DevicePhoto getDevicePhoto() {
        return this.devicePhoto;
    }

    public int getHeight() {
        return this.height;
    }

    public float getImgBottom() {
        return this.imgBottom;
    }

    public float getImgLeft() {
        return this.imgLeft;
    }

    public float getImgRight() {
        return this.imgRight;
    }

    public float getImgTop() {
        return this.imgTop;
    }

    public Bitmap getOriginalBitmap() {
        return this.originalBitmap;
    }

    public float getRatio() {
        return this.ratio;
    }

    public int getWidth() {
        return this.width;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public void setCropRange(int v, int v1, int v2, int v3) {
        this.x = v;
        this.y = v1;
        this.width = v2;
        this.height = v3;
    }
}

