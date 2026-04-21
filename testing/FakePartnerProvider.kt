package com.google.android.setupcompat.testing

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri
import android.os.Bundle

/**
 * A [ContentProvider] for instrumentation tests to mock partner customizations. Use
 * [setMethodResponse] to define what a [ContentResolver.call] should return.
 */
class FakePartnerProvider : ContentProvider() {

  companion object {
    private val methodResponses = mutableMapOf<String, Bundle>()

    /** Sets the [Bundle] to be returned for a specific [method] name. */
    @JvmStatic
    fun setMethodResponse(method: String, response: Bundle) {
      methodResponses[method] = response
    }

    /** Clears all configured responses. */
    @JvmStatic fun clear() = methodResponses.clear()
  }

  override fun onCreate() = true

  override fun call(method: String, arg: String?, extras: Bundle?): Bundle {
    return methodResponses[method] ?: Bundle()
  }

  // Standard boilerplate
  override fun query(
    u: Uri,
    p: Array<String>?,
    s: String?,
    sa: Array<String>?,
    o: String?,
  ): Cursor? = null

  override fun getType(u: Uri): String? = null

  override fun insert(u: Uri, v: ContentValues?): Uri? = null

  override fun delete(u: Uri, s: String?, sa: Array<String>?) = 0

  override fun update(u: Uri, v: ContentValues?, s: String?, sa: Array<String>?) = 0
}
