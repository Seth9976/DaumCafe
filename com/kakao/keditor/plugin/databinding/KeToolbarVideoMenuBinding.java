package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.menulistener.MediaMenuClickListener;
import com.kakao.keditor.plugin.itemspec.video.VideoItem;
import java.util.List;

public abstract class KeToolbarVideoMenuBinding extends W {
    public final ImageView keBtnAlign;
    public final ImageView keBtnDelete;
    public final ImageView keBtnVideoFitContent;
    public final ImageView keBtnVideoMatchParent;
    public final LinearLayout keMenuVideoEditLayout;
    protected boolean mDisplayMenu;
    protected MediaMenuClickListener mMediaMenuListener;
    protected VideoItem mVideoItem;
    protected List mVideoStyles;

    public KeToolbarVideoMenuBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout0) {
        super(object0, view0, v);
        this.keBtnAlign = imageView0;
        this.keBtnDelete = imageView1;
        this.keBtnVideoFitContent = imageView2;
        this.keBtnVideoMatchParent = imageView3;
        this.keMenuVideoEditLayout = linearLayout0;
    }

    public static KeToolbarVideoMenuBinding bind(View view0) {
        return KeToolbarVideoMenuBinding.bind(view0, null);
    }

    @Deprecated
    public static KeToolbarVideoMenuBinding bind(View view0, Object object0) {
        return (KeToolbarVideoMenuBinding)W.bind(object0, view0, layout.ke_toolbar_video_menu);
    }

    public boolean getDisplayMenu() {
        return this.mDisplayMenu;
    }

    public MediaMenuClickListener getMediaMenuListener() {
        return this.mMediaMenuListener;
    }

    public VideoItem getVideoItem() {
        return this.mVideoItem;
    }

    public List getVideoStyles() {
        return this.mVideoStyles;
    }

    public static KeToolbarVideoMenuBinding inflate(LayoutInflater layoutInflater0) {
        return KeToolbarVideoMenuBinding.inflate(layoutInflater0, null);
    }

    public static KeToolbarVideoMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeToolbarVideoMenuBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeToolbarVideoMenuBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeToolbarVideoMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_video_menu, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeToolbarVideoMenuBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeToolbarVideoMenuBinding)W.inflateInternal(layoutInflater0, layout.ke_toolbar_video_menu, null, false, object0);
    }

    public abstract void setDisplayMenu(boolean arg1);

    public abstract void setMediaMenuListener(MediaMenuClickListener arg1);

    public abstract void setVideoItem(VideoItem arg1);

    public abstract void setVideoStyles(List arg1);
}

