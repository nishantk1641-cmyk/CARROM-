package com.carromstar;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;

/** Rewarded-only Unity Ads bridge. JS: Capacitor.Plugins.AdsBridge.showRewarded() -> {completed:boolean}. */
@CapacitorPlugin(name = "AdsBridge")
public class AdsBridgePlugin extends Plugin {
    // From your STEP 0 block. Set TEST_MODE=false before publishing.
    static final String GAME_ID = "800452634";
    static final String PLACEMENT = "BP_Rewarded_Android";
    static final boolean TEST_MODE = true;
    private boolean loaded = false;

    @Override public void load() {
        UnityAds.initialize(getContext().getApplicationContext(), GAME_ID, TEST_MODE, new IUnityAdsInitializationListener() {
            @Override public void onInitializationComplete() { preload(); }
            @Override public void onInitializationFailed(UnityAds.UnityAdsInitializationError e, String m) { }
        });
    }

    private void preload() {
        loaded = false;
        UnityAds.load(PLACEMENT, new IUnityAdsLoadListener() {
            @Override public void onUnityAdsAdLoaded(String id) { loaded = true; }
            @Override public void onUnityAdsFailedToLoad(String id, UnityAds.UnityAdsLoadError e, String m) { loaded = false; }
        });
    }

    @PluginMethod
    public void showRewarded(final PluginCall call) {
        if (!loaded) { preload(); JSObject r = new JSObject(); r.put("completed", false); call.resolve(r); return; }
        UnityAds.show(getActivity(), PLACEMENT, new IUnityAdsShowListener() {
            @Override public void onUnityAdsShowFailure(String id, UnityAds.UnityAdsShowError e, String m) { preload(); JSObject r = new JSObject(); r.put("completed", false); call.resolve(r); }
            @Override public void onUnityAdsShowStart(String id) { }
            @Override public void onUnityAdsShowClick(String id) { }
            @Override public void onUnityAdsShowComplete(String id, UnityAds.UnityAdsShowCompletionState s) {
                JSObject r = new JSObject();
                r.put("completed", s == UnityAds.UnityAdsShowCompletionState.COMPLETED); // reward ONLY on COMPLETED
                preload();
                call.resolve(r);
            }
        });
    }
}
