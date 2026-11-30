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

/**
 * [Normative definition -- Terminal Reader API 3.0, Card Reader Event
 * Type](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_CardReaderEventType)
 *
 * @since 3.0.0
 */
public enum class CardReaderEventType {
  /** @since 3.0.0 */
  CARD_INSERTED,
  /** @since 3.0.0 */
  CARD_MATCHED,
  /** @since 3.0.0 */
  CARD_REMOVED,
  /** @since 3.0.0 */
  READER_UNREGISTERED
}
