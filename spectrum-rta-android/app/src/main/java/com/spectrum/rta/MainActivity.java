package com.spectrum.rta;

import android.Manifest;
import android.app.Activity;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.*;

public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle state) {
    super.onCreate(state);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    WebView web = new WebView(this);
    web.getSettings().setJavaScriptEnabled(true);
    web.getSettings().setDomStorageEnabled(true);
    web.setWebViewClient(new WebViewClient() {
      @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
        if (!"app.local".equals(r.getUrl().getHost())) return null;
        try {
          return new WebResourceResponse("text/html", "utf-8", getAssets().open("index.html"));
        } catch (java.io.IOException e) { return null; }
      }
    });
    web.setWebChromeClient(new WebChromeClient() {
      @Override public void onPermissionRequest(PermissionRequest request) {
        request.grant(request.getResources());
      }
    });
    setContentView(web);
    requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, 1);
    web.loadUrl("https://app.local/index.html");
  }
}
