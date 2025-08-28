package com.kakao.tv.player.network.async;

import com.kakao.tv.player.network.request.base.Response;

public interface AsyncResponseAction {
    void onResponse(Response arg1);
}

