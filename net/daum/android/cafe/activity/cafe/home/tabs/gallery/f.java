package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.g1;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.photogallery.PhotoGallery;

public final class f extends Q0 {
    public static final int $stable;
    public static final a Companion;
    public final y9.a b;
    public final ArrayList c;
    public CafeInfo d;
    public final e e;

    static {
        f.Companion = new a(null);
        f.$stable = 8;
    }

    public f(y9.a a0) {
        A.checkNotNullParameter(a0, "clickListener");
        super();
        this.b = a0;
        this.c = new ArrayList();
        this.e = new e(this);
    }

    public static final CafeInfo access$getCafeInfo$p(f f0) {
        return f0.d;
    }

    public static final y9.a access$getClickListener$p(f f0) {
        return f0.b;
    }

    public static final List access$getData$p(f f0) {
        return f0.c;
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.c.size();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemViewType(int v) {
        ArrayList arrayList0 = this.c;
        int v1 = arrayList0.size() - arrayList0.size() % 4 - 1;
        if(v >= v1 && (v != v1 || ((List)arrayList0.get(v)).size() != 3)) {
            switch(((List)arrayList0.get(v)).size()) {
                case 1: {
                    return PhotoGalleryAdapter.ItemType.ItemOne.ordinal();
                }
                case 2: {
                    return PhotoGalleryAdapter.ItemType.ItemTwo.ordinal();
                }
                case 3: {
                    switch(v % 4) {
                        case 1: {
                            return PhotoGalleryAdapter.ItemType.ItemTwoOne.ordinal();
                        }
                        case 3: {
                            return PhotoGalleryAdapter.ItemType.ItemThree.ordinal();
                        }
                        default: {
                            return PhotoGalleryAdapter.ItemType.ItemOne.ordinal();
                        }
                    }
                }
                default: {
                    return PhotoGalleryAdapter.ItemType.ItemOne.ordinal();
                }
            }
        }
        switch(v % 4) {
            case 1: {
                return PhotoGalleryAdapter.ItemType.ItemTwoOne.ordinal();
            }
            case 0: 
            case 2: {
                return PhotoGalleryAdapter.ItemType.ItemTwo.ordinal();
            }
            case 3: {
                return PhotoGalleryAdapter.ItemType.ItemThree.ordinal();
            }
            default: {
                return PhotoGalleryAdapter.ItemType.ItemOne.ordinal();
            }
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public void onBindViewHolder(z1 z10, int v) {
        A.checkNotNullParameter(z10, "holder");
        if(z10 instanceof c) {
            ((c)z10).bind(v, ((List)this.c.get(v)));
        }
    }

    @Override  // androidx.recyclerview.widget.Q0
    public z1 onCreateViewHolder(ViewGroup viewGroup0, int v) {
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        p p0 = new p(context0, PhotoGalleryAdapter.ItemType.Companion.getType(v), this.e);
        p0.setLayoutParams(new g1(-1, -2));
        return new c(p0);
    }

    public final void setData(PhotoGallery photoGallery0) {
        A.checkNotNullParameter(photoGallery0, "gallery");
        this.c.clear();
        List list0 = photoGallery0.getGallery();
        A.checkNotNullExpressionValue(list0, "getGallery(...)");
        this.c.addAll(list0);
        this.d = photoGallery0.getCafeInfo();
        this.notifyDataSetChanged();
    }

    public final void updateItem(Article article0, Article article1) {
        A.checkNotNullParameter(article1, "newArticle");
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        int v1 = 0;
    alab1:
        while(true) {
            if(v1 >= v) {
                v1 = -1;
                v3 = -1;
                break;
            }
            int v2 = ((List)arrayList0.get(v1)).size();
            int v3;
            for(v3 = 0; v3 < v2; ++v3) {
                if(net.daum.android.cafe.util.f.equals(((Article)((List)arrayList0.get(v1)).get(v3)), article0)) {
                    break alab1;
                }
            }
            ++v1;
        }
        if(v1 != -1 && v3 != -1) {
            ((List)arrayList0.get(v1)).set(v3, article1);
            this.notifyItemChanged(v1);
        }
    }
}

