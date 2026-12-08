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

import org.eclipse.keypop.reader.definitions.CardType
import org.eclipse.keypop.reader.selection.spi.SmartCard

/**
 * [Normative definition -- Terminal Reader API 3.0, Multichannel Card Selection
 * Result](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_MultichannelCardSelectionResult)
 *
 * @since 3.0.0
 */
public data class MultichannelCardSelectionResult(
    /**
     * [Normative definition -- Terminal Reader API 3.0, Multichannel Card Selection Result, row
     * `cardType`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_MultichannelCardSelectionResult)
     *
     * @since 3.0.0
     */
    val cardType: CardType,
    /**
     * [Normative definition -- Terminal Reader API 3.0, Multichannel Card Selection Result, row
     * `smartCards`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_MultichannelCardSelectionResult)
     *
     * @since 3.0.0
     */
    val smartCards: Map<Int, SmartCard>
)
