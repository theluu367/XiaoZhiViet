package vn.xiaozhi.viet;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;

public class MainActivity extends Activity {
    private static final String HOME = "https://xiaozhi.me/";
    private static final String AGENTS = "https://xiaozhi.me/console/agents";
    private WebView web;
    private boolean movedToAgents = false;

    // Dịch trang sang tiếng Việt bằng Google Dịch
    private static final String TRANSLATE_JS =
        "(function(){if(window.__vi)return;window.__vi=1;" +
        "var r=Node.prototype.removeChild;Node.prototype.removeChild=function(c){" +
        "return c.parentNode!==this?c:r.apply(this,arguments)};" +
        "var i=Node.prototype.insertBefore;Node.prototype.insertBefore=function(n,f){" +
        "return f&&f.parentNode!==this?n:i.apply(this,arguments)};" +
        "document.cookie='googtrans=/auto/vi;path=/';" +
        "var d=document.createElement('div');d.id='gt';d.style.display='none';document.body.appendChild(d);" +
        "window.gtInit=function(){new google.translate.TranslateElement(" +
        "{pageLanguage:'auto',includedLanguages:'vi'},'gt')};" +
        "var s=document.createElement('script');" +
        "s.src='https://translate.google.com/translate_a/element.js?cb=gtInit';" +
        "document.body.appendChild(s);})();";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        web = new WebView(this);
        web.setFitsSystemWindows(true);
        setContentView(web);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(web, true);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                view.evaluateJavascript(TRANSLATE_JS, null);
                // Xem trang chủ 5 giây rồi tự chuyển sang trang Agents (một lần)
                if (!movedToAgents && url.equals(HOME)) {
                    movedToAgents = true;
                    view.postDelayed(() -> view.loadUrl(AGENTS), 5000);
                }
            }
        });
        web.loadUrl(HOME);
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
