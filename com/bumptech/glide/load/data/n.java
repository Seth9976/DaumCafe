package com.bumptech.glide.load.data;

import java.net.HttpURLConnection;
import java.net.URL;

public final class n implements o {
    @Override  // com.bumptech.glide.load.data.o
    public HttpURLConnection build(URL uRL0) {
        return (HttpURLConnection)uRL0.openConnection();
    }
}

