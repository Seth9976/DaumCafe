package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.g1;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.image.l;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.widget.PhotoGalleryImageView;

public final class p extends FrameLayout {
    public static final int $stable;
    public static final n Companion;
    public final PhotoGalleryImageView b;
    public final PhotoGalleryImageView c;
    public final PhotoGalleryImageView d;
    public final b e;
    public final l f;
    public final l g;
    public final l h;
    public static final l i;
    public static final l j;
    public static final l k;

    static {
        p.Companion = new n(null);
        p.$stable = 8;
        p.i = new g(150, 150).stillImage();
        p.j = new g(220, 220).stillImage();
        p.k = new g(400, 400).stillImage();
    }

    public p(Context context0, PhotoGalleryAdapter.ItemType photoGalleryAdapter$ItemType0, b b0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(b0, "galleryClick");
        super(context0);
        l l0 = p.k;
        this.f = l0;
        l l1 = p.j;
        this.g = l1;
        this.h = l1;
        int v = V0.item_photo_gallery_one;
        int v1 = photoGalleryAdapter$ItemType0 == null ? -1 : o.$EnumSwitchMapping$0[photoGalleryAdapter$ItemType0.ordinal()];
        if(v1 == 1) {
            v = V0.item_photo_gallery_two;
            this.f = l1;
            this.g = l1;
            this.h = l1;
        }
        else {
            l l2 = p.i;
            switch(v1) {
                case 2: {
                    v = V0.item_photo_gallery_three;
                    this.f = l2;
                    this.g = l2;
                    this.h = l2;
                    break;
                }
                case 3: {
                    v = V0.item_photo_gallery_two_one;
                    this.f = l2;
                    this.g = l2;
                    this.h = l0;
                }
            }
        }
        LayoutInflater.from(context0).inflate(v, this);
        this.setLayoutParams(new g1(-1, -2));
        this.e = b0;
        this.b = (PhotoGalleryImageView)this.findViewById(T0.item_photo_gallery_image_1);
        this.c = (PhotoGalleryImageView)this.findViewById(T0.item_photo_gallery_image_2);
        this.d = (PhotoGalleryImageView)this.findViewById(T0.item_photo_gallery_image_3);
    }

    public final void bind(List list0, int v) {
        if(list0 == null) {
            return;
        }
        int v1 = list0.size();
        if(v1 > 0) {
            PhotoGalleryImageView photoGalleryImageView0 = this.b;
            if(photoGalleryImageView0 != null) {
                if(((Article)list0.get(0)).isBlocked()) {
                    photoGalleryImageView0.setClickable(false);
                    photoGalleryImageView0.clear();
                }
                else {
                    photoGalleryImageView0.setOnClickListener(new m(this, v, 0));
                    photoGalleryImageView0.update(((Article)list0.get(0)).getAddFileAt(0), this.f);
                }
            }
        }
        if(v1 > 1) {
            PhotoGalleryImageView photoGalleryImageView1 = this.c;
            if(photoGalleryImageView1 != null) {
                if(((Article)list0.get(1)).isBlocked()) {
                    photoGalleryImageView1.setClickable(false);
                    photoGalleryImageView1.clear();
                }
                else {
                    photoGalleryImageView1.setOnClickListener(new m(this, v, 1));
                    photoGalleryImageView1.update(((Article)list0.get(1)).getAddFileAt(0), this.g);
                }
            }
        }
        if(v1 > 2) {
            PhotoGalleryImageView photoGalleryImageView2 = this.d;
            if(photoGalleryImageView2 != null) {
                if(!((Article)list0.get(2)).isBlocked()) {
                    photoGalleryImageView2.setOnClickListener(new m(this, v, 2));
                    photoGalleryImageView2.update(((Article)list0.get(2)).getAddFileAt(0), this.h);
                    return;
                }
                photoGalleryImageView2.setClickable(false);
                photoGalleryImageView2.clear();
            }
        }
    }
}

