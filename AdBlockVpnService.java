package com.stopads.app;

import android.net.VpnService;

/**
 * Reserved service entry point for the future filtering engine.
 * This class deliberately does not establish a VPN or alter network traffic.
 * A production implementation must safely forward non-blocked traffic and
 * handle DNS, IPv4/IPv6, reconnects, and Android VPN consent.
 */
public class AdBlockVpnService extends VpnService {
    @Override public void onCreate() {
        super.onCreate();
    }
}
