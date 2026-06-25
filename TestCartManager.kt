package com.example.letsshopyme.viewmodel

import com.example.letsshopyme.cart.CartManager

/**
 * STEP 1: CartManager has a no-arg @Inject constructor, so in plain
 * unit tests (outside Hilt) we can simply instantiate it directly —
 * no need for a separate fake. This helper just makes test setup
 * read clearly at the call site.
 */
fun newTestCartManager(): CartManager = CartManager()
