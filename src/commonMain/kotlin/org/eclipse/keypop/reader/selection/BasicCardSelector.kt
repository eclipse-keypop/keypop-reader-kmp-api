/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.reader.selection

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.definitions.CardType

/**
 * [Normative definition -- Terminal Reader API 3.0, Basic Card
 * Selector](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_BasicCardSelector)
 *
 * @since 3.0.0
 */
public data class BasicCardSelector
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Reader API 3.0, Basic Card Selector, row
     * `cardType`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_BasicCardSelector)
     *
     * @since 3.0.0
     */
    val cardType: CardType? = null,
    /**
     * [Normative definition -- Terminal Reader API 3.0, Basic Card Selector, row
     * `powerOnDataRegex`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_BasicCardSelector)
     *
     * @since 3.0.0
     */
    val powerOnDataRegex: String? = null
) : CardSelector
