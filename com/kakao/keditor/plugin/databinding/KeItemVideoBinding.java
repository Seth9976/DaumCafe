package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.databinding.W;
import com.kakao.common.widget.SquareRelativeLayout;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.video.KeditorVideoImageView;
import com.kakao.keditor.plugin.itemspec.video.VideoItem;

public abstract class KeItemVideoBinding extends W {
    public final KeditorVideoImageView keItemVideo;
    public final EditText keItemVideoCaptionEditText;
    public final FrameLayout keItemVideoLayout;
    public final RelativeLayout keItemVideoLayoutWrapper;
    public final SquareRelativeLayout keItemVideoLoadFailedLayout;
    public final View keItemVideoLoadingLayout;
    public final ImageView keItemVideoPlayBtn;
    public final FrameLayout keItemVideoRelativeLayout;
    public final View keItemVideoUploadFailedWrap;
    protected boolean mHasFocus;
    protected VideoItem mVideoItem;
    public final View videoItemBorder;

    public KeItemVideoBinding(Object object0, View view0, int v, KeditorVideoImageView keditorVideoImageView0, EditText editText0, FrameLayout frameLayout0, RelativeLayout relativeLayout0, SquareRelativeLayout squareRelativeLayout0, View view1, ImageView imageView0, FrameLayout frameLayout1, View view2, View view3) {
        super(object0, view0, v);
        this.keItemVideo = keditorVideoImageView0;
        this.keItemVideoCaptionEditText = editText0;
        this.keItemVideoLayout = frameLayout0;
        this.keItemVideoLayoutWrapper = relativeLayout0;
        this.keItemVideoLoadFailedLayout = squareRelativeLayout0;
        this.keItemVideoLoadingLayout = view1;
        this.keItemVideoPlayBtn = imageView0;
        this.keItemVideoRelativeLayout = frameLayout1;
        this.keItemVideoUploadFailedWrap = view2;
        this.videoItemBorder = view3;
    }

    public static KeItemVideoBinding bind(View view0) {
        return KeItemVideoBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemVideoBinding bind(View view0, Object object0) {
        return (KeItemVideoBinding)W.bind(object0, view0, layout.ke_item_video);
    }

    public boolean getHasFocus() {
        return this.mHasFocus;
    }

    public VideoItem getVideoItem() {
        return this.mVideoItem;
    }

    public static KeItemVideoBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemVideoBinding.inflate(layoutInflater0, null);
    }

    public static KeItemVideoBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemVideoBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemVideoBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemVideoBinding)W.inflateInternal(layoutInflater0, layout.ke_item_video, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemVideoBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemVideoBinding)W.inflateInternal(layoutInflater0, layout.ke_item_video, null, false, object0);
    }

    public abstract void setHasFocus(boolean arg1);

    public abstract void setVideoItem(VideoItem arg1);
}

