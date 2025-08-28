package net.daum.android.cafe.model.photogallery;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.CafeInfo;

public class PhotoGallery {
    private CafeInfo cafeInfo;
    private List gallery;

    public PhotoGallery(CafeInfo cafeInfo0, List list0) {
        super();
        new ArrayList();
        this.cafeInfo = cafeInfo0;
        this.gallery = list0;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public List getGallery() {
        return this.gallery;
    }

    public boolean hasMore() {
        return this.gallery.size() > 0;
    }

    public boolean isEmpty() {
        return this.gallery.isEmpty();
    }

    public void setGallery(List list0) {
        this.gallery = list0;
    }
}

