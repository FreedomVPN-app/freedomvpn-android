package com.v2ray.ang.freedom

import com.v2ray.ang.handler.AngConfigManager
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SubscriptionNameTest {

    @Test
    fun accountLinkIsRecognisedByItsFragment() {
        assertTrue(FreedomImporter.isAccountLink("https://sub.example.com/abc#Freedom VPN"))
        assertTrue(FreedomImporter.isAccountLink("https://sub.example.com/abc#Freedom%20VPN"))
    }

    @Test
    fun otherServiceLinkIsNotAccount() {
        assertFalse(FreedomImporter.isAccountLink("https://other.example.org/sub/xyz"))
        assertFalse(FreedomImporter.isAccountLink("https://other.example.org/sub/xyz#YourVPN"))
    }

    @Test
    fun wronglyNamedForeignSubscriptionTakesItsProfileTitle() {
        val name = AngConfigManager.autoSubscriptionName(
            remarks = "Freedom VPN",
            url = "https://other.example.org/sub/xyz",
            title = "YourVPN",
            isAccount = false,
        )
        assertEquals("YourVPN", name)
    }

    @Test
    fun foreignSubscriptionWithoutTitleFallsBackToHost() {
        val name = AngConfigManager.autoSubscriptionName(
            remarks = "Freedom VPN",
            url = "https://other.example.org/sub/xyz",
            title = null,
            isAccount = false,
        )
        assertEquals("other.example.org", name)
    }

    @Test
    fun hostNameIsReplacedByTitle() {
        val name = AngConfigManager.autoSubscriptionName(
            remarks = "other.example.org",
            url = "https://other.example.org/sub/xyz",
            title = "YourVPN",
            isAccount = false,
        )
        assertEquals("YourVPN", name)
    }

    @Test
    fun userNameAndAccountNameAreKept() {
        assertNull(
            AngConfigManager.autoSubscriptionName(
                remarks = "Работа",
                url = "https://other.example.org/sub/xyz",
                title = "YourVPN",
                isAccount = false,
            )
        )
        assertNull(
            AngConfigManager.autoSubscriptionName(
                remarks = "Freedom VPN",
                url = "https://sub.example.com/abc#Freedom VPN",
                title = "Topfreedom",
                isAccount = true,
            )
        )
    }
}
