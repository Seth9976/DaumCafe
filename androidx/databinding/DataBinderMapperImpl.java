package androidx.databinding;

public class DataBinderMapperImpl extends MergedDataBinderMapper {
    public DataBinderMapperImpl() {
        super();
        this.addMapper(new net.daum.android.cafe.DataBinderMapperImpl());
    }
}

