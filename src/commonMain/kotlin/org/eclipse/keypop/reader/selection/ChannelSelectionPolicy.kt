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

/**
 * [Normative definition -- Terminal Reader API 3.0, Channel Selection
 * Policy](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_ChannelSelectionPolicy)
 *
 * @since 3.0.0
 */
public enum class ChannelSelectionPolicy {
  /**
   * [Normative definition -- Terminal Reader API 3.0, Channel Selection Policy, row
   * `ALLOW_BASIC_CHANNEL`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_ChannelSelectionPolicy)
   *
   * @since 3.0.0
   */
  ALLOW_BASIC_CHANNEL,
  /**
   * [Normative definition -- Terminal Reader API 3.0, Channel Selection Policy, row
   * `LOGICAL_CHANNEL_ONLY`](https://docs.terminal-api.calypsonet.org/reader/latest-3.0/#type_ChannelSelectionPolicy)
   *
   * @since 3.0.0
   */
  LOGICAL_CHANNEL_ONLY
}
