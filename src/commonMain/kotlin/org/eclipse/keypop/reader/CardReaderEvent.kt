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
package org.eclipse.keypop.reader

import org.eclipse.keypop.reader.selection.ScheduledCardSelectionsResponse

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Reader
 * Event](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEvent)
 *
 * @since 3.0.0
 */
public data class CardReaderEvent(
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Reader Event, row
     * `readerName`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEvent)
     *
     * @since 3.0.0
     */
    val readerName: String,
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Reader Event, row
     * `type`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEvent)
     *
     * @since 3.0.0
     */
    val type: CardReaderEventType,
    /**
     * [Normative definition -- Terminal Reader API 3.0, Card Reader Event, row
     * `scheduledCardSelectionsResponse`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEvent)
     *
     * @since 3.0.0
     */
    val scheduledCardSelectionsResponse: ScheduledCardSelectionsResponse?
)
