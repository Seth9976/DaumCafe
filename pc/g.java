package pc;

import net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO;

public final class g implements j {
    public final Tenth2UploadResultDTO a;
    public final h b;

    public g(Tenth2UploadResultDTO tenth2UploadResultDTO0, h h0) {
        super();
        this.a = tenth2UploadResultDTO0;
        this.b = h0;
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
        return this.a.getHttps().getImage();
    }
}

