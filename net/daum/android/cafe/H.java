package net.daum.android.cafe;

import Dc.k;
import Lc.a;
import Lc.b;
import Lc.c;
import net.daum.android.cafe.activity.photo.di.OcafePickerPhotoUploader;
import net.daum.android.cafe.activity.photo.di.d;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase;

public final class h implements d {
    public final j a;

    public h(j j0) {
        super();
        this.a = j0;
    }

    @Override  // net.daum.android.cafe.activity.photo.di.d
    public OcafePickerPhotoUploader create(OcafeUploadUrlTypeModel ocafeUploadUrlTypeModel0) {
        this.a.b.getClass();
        c c0 = new c(((k)this.a.b.b.A.get()), new OtableTenthUploadUseCase(((k)this.a.b.b.A.get())));
        this.a.b.getClass();
        a a0 = new a(((k)this.a.b.b.A.get()), new OtableTenthUploadUseCase(((k)this.a.b.b.A.get())));
        this.a.b.getClass();
        return new OcafePickerPhotoUploader(ocafeUploadUrlTypeModel0, c0, a0, new b(((k)this.a.b.b.A.get()), new OtableTenthUploadUseCase(((k)this.a.b.b.A.get()))));
    }
}

