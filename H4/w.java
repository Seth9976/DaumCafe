package h4;

public interface w extends h {
    @Deprecated
    void clearAllDefaultRequestProperties();

    @Deprecated
    void clearDefaultRequestProperty(String arg1);

    @Override  // h4.h
    default i createDataSource() {
        return ((v)this).createDataSource();
    }

    y createDataSource();

    x getDefaultRequestProperties();

    @Deprecated
    void setDefaultRequestProperty(String arg1, String arg2);
}

