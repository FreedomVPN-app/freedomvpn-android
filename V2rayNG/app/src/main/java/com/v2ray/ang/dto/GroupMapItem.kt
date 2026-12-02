package com.v2ray.ang.dto

import com.v2ray.ang.dto.entities.SubscriptionUsageInfo

data class GroupMapItem(
    var id: String,
    var remarks: String,
    val usageInfo: SubscriptionUsageInfo? = null,
    /** The subscription imported from the signed-in Freedom VPN account (not another service). */
    val isFreedomAccount: Boolean = false,
)