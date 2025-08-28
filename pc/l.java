package pc;

import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;

public final class l implements j {
    public final Tenth2UploadResultDTO a;
    public final n b;

    public l(n n0, Tenth2UploadResultDTO tenth2UploadResultDTO0) {
        super();
        this.b = n0;
        this.a = tenth2UploadResultDTO0;
    }

    @Override  // pc.j
    public String fileName() {
        return this.a.getProperty().getFilename();
    }

    @Override  // pc.j
    public long fileSize() {
        return this.b.f.length();
    }

    @Override  // pc.j
    public String mimeType() {
        return this.a.getProperty().getContentType();
    }

    @Override  // pc.j
    public String url() {
        return this.a.getUrl().getOriginal().replace("?original", "");
    }
}

