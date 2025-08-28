package com.kakao.keditor.plugin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.W;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;

public abstract class KeItemContentSearchMusicBinding extends W {
    public final TextView keItemContentSearchAlbum;
    public final TextView keItemContentSearchAlbumDesc;
    public final TextView keItemContentSearchArtist;
    public final TextView keItemContentSearchArtistDesc;
    public final ImageView keItemContentSearchImage;
    public final ImageView keItemContentSearchImagePlaceholder;
    public final ConstraintLayout keItemContentSearchLayout;
    public final Barrier keItemContentSearchTextBarrier;
    public final TextView keItemContentSearchTitle;
    protected ContentItem mItem;

    public KeItemContentSearchMusicBinding(Object object0, View view0, int v, TextView textView0, TextView textView1, TextView textView2, TextView textView3, ImageView imageView0, ImageView imageView1, ConstraintLayout constraintLayout0, Barrier barrier0, TextView textView4) {
        super(object0, view0, v);
        this.keItemContentSearchAlbum = textView0;
        this.keItemContentSearchAlbumDesc = textView1;
        this.keItemContentSearchArtist = textView2;
        this.keItemContentSearchArtistDesc = textView3;
        this.keItemContentSearchImage = imageView0;
        this.keItemContentSearchImagePlaceholder = imageView1;
        this.keItemContentSearchLayout = constraintLayout0;
        this.keItemContentSearchTextBarrier = barrier0;
        this.keItemContentSearchTitle = textView4;
    }

    public static KeItemContentSearchMusicBinding bind(View view0) {
        return KeItemContentSearchMusicBinding.bind(view0, null);
    }

    @Deprecated
    public static KeItemContentSearchMusicBinding bind(View view0, Object object0) {
        return (KeItemContentSearchMusicBinding)W.bind(object0, view0, layout.ke_item_content_search_music);
    }

    public ContentItem getItem() {
        return this.mItem;
    }

    public static KeItemContentSearchMusicBinding inflate(LayoutInflater layoutInflater0) {
        return KeItemContentSearchMusicBinding.inflate(layoutInflater0, null);
    }

    public static KeItemContentSearchMusicBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        return KeItemContentSearchMusicBinding.inflate(layoutInflater0, viewGroup0, z, null);
    }

    @Deprecated
    public static KeItemContentSearchMusicBinding inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z, Object object0) {
        return (KeItemContentSearchMusicBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_music, viewGroup0, z, object0);
    }

    @Deprecated
    public static KeItemContentSearchMusicBinding inflate(LayoutInflater layoutInflater0, Object object0) {
        return (KeItemContentSearchMusicBinding)W.inflateInternal(layoutInflater0, layout.ke_item_content_search_music, null, false, object0);
    }

    public abstract void setItem(ContentItem arg1);
}

