package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.W;
import com.kakao.keditor.event.EventFlow;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.imagegrid.ImageGridItem;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.DragState;
import com.kakao.keditor.plugin.pluginspec.imagegrid.editor.ImageGridViewModel;
import com.kakao.keditor.plugin.pluginspec.imagegrid.layout.KeditorImageGridLayout;

public abstract class KeActivityImageGridEditorBinding extends W {
    public final ImageView keAddButton;
    public final ImageView keClose;
    public final ImageView keDeleteButton;
    public final LinearLayout keImageGridEditorToolbar;
    public final LinearLayout keImageGridEditorTop;
    public final KeditorImageGridLayout keImageGridLayout;
    public final ScrollView keImageGridScrollView;
    public final TextView keOkButton;
    public final ImageView keUpdateButton;
    protected DragState mDragState;
    protected EventFlow mFlow;
    protected int mImageCount;
    protected ImageGridItem mImageGridItem;
    protected ImageGridViewModel mVm;

    public KeActivityImageGridEditorBinding(Object object0, View view0, int v, ImageView imageView0, ImageView imageView1, ImageView imageView2, LinearLayout linearLayout0, LinearLayout linearLayout1, KeditorImageGridLayout keditorImageGridLayout0, ScrollView scrollView0, TextView textView0, ImageView imageView3) {
        super(object0, view0, v);
        this.keAddButton = imageView0;
        this.keClose = imageView1;
        this.keDeleteButton = imageView2;
        this.keImageGridEditorToolbar = linearLayout0;
        this.keImageGridEditorTop = linearLayout1;
        this.keImageGridLayout = keditorImageGridLayout0;
        this.keImageGridScrollView = scrollView0;
        this.keOkButton = textView0;
        this.keUpdateButton = imageView3;
    }

    public static KeActivityImageGridEditorBinding bind(View view0) {
        return KeActivityImageGridEditorBinding.bind(view0, null);
    }

    @Deprecated
    public static KeActivityImageGridEditorBinding bind(View view0, Object object0) {
        return (KeActivityImageGridEditorBinding)W.bind(object0, view0, layout.ke_activity_image_grid_editor);
    }

    public DragState getDragState() {
        return this.mDragState;
    }

    public EventFlow getFlow() {
        return this.mFlow;
    }

    public int getImageCount() {
        return this.mImageCount;
    }

    public ImageGridItem getImageGridItem() {
        return this.mImageGridItem;
    }

    public ImageGridViewModel getVm() {
        return this.mVm;
    }

    public static KeActivityImageGridEditorBinding inflate(LayoutInflater layoutInflater0) {
        return KeActivityImageGridEditorBinding.inflate(layoutInflater0, null);
    }

    public static KeActivityImageGridEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeActivityImageGridEditorBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeActivityImageGridEditorBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeActivityImageGridEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_image_grid_editor, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeActivityImageGridEditorBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeActivityImageGridEditorBinding)W.inflateInternal(layoutInflater0, layout.ke_activity_image_grid_editor, null, false, object0);
    }

    public abstract void setDragState(DragState arg1);

    public abstract void setFlow(EventFlow arg1);

    public abstract void setImageCount(int arg1);

    public abstract void setImageGridItem(ImageGridItem arg1);

    public abstract void setVm(ImageGridViewModel arg1);
}

