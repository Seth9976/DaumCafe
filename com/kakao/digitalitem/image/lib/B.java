package com.kakao.digitalitem.image.lib;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

public interface b {
    a getAnimatedImage();

    int getAnimatedViewHeight();

    int getAnimatedViewWidth();

    Object getAsyncTaskTagObject();

    default boolean isSetImageNeedToRunOnMainThread() {
        return true;
    }

    void playSoundIfSoundEmoticon();

    void setAnimatedImage(a arg1);

    void setAsyncTaskTagObject(Object arg1);

    void setBackgroundResource(int arg1);

    void setImageBitmap(Bitmap arg1);

    void setImageDrawable(Drawable arg1);

    void setOnPreparedListener(C arg1);

    void setPlayMethod(D arg1);

    void setSoundPath(String arg1);

    void startAnimation();

    void stopAnimation();
}

